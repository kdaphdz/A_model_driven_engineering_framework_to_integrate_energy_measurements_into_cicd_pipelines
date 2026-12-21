package uclm.esi.alarcos.greenteam.pipeline.generator.gitlab

import org.yaml.snakeyaml.Yaml
import org.yaml.snakeyaml.DumperOptions
import uclm.esi.alarcos.greenteam.pipeline.pipelineDSL.Pipeline
import uclm.esi.alarcos.greenteam.pipeline.pipelineDSL.Configuration
import uclm.esi.alarcos.greenteam.pipeline.pipelineDSL.ParameterValue
import uclm.esi.alarcos.greenteam.pipeline.pipelineDSL.Stage
import uclm.esi.alarcos.greenteam.pipeline.pipelineDSL.Job
import uclm.esi.alarcos.greenteam.pipeline.pipelineDSL.Step
import uclm.esi.alarcos.greenteam.pipeline.pipelineDSL.Script
import uclm.esi.alarcos.greenteam.pipeline.pipelineDSL.Action
import java.util.ArrayList
import java.util.LinkedHashMap
import java.util.Map
import java.util.List
import org.eclipse.emf.common.util.EList

class GitLabPipeline2Yaml {

	def String generateYaml(Pipeline pipeline) {
	    val map = new LinkedHashMap<String, Object>()
	
	    if (pipeline.pipelineConfiguration !== null) {
	        val configMap = configuration(pipeline.pipelineConfiguration)
	        map.putAll(configMap)
	    }   	
	    
		if (pipeline.jobOrStageVar !== null && pipeline.jobOrStageVar.trim.equals("stages:")) {
			map.put("stages", stages(pipeline.stages))
			map.putAll(jobs(pipeline.stages))
		}
	
	    val cleaned = cleanMap(map)
	    val options = new DumperOptions
	    options.setDefaultFlowStyle(DumperOptions.FlowStyle.BLOCK)
	    options.setPrettyFlow(false)
	    val yaml = new Yaml(options)
	    return yaml.dump(cleaned)
	}

	protected def String escapeString(String s) {
	    if (s === null) return null
	    var trimmed = s.trim
	    if ((trimmed.startsWith('"') && trimmed.endsWith('"')) || 
	        (trimmed.startsWith("'") && trimmed.endsWith("'"))) {
	        trimmed = trimmed.substring(1, trimmed.length - 1)
	    }
	    trimmed = trimmed.replace("\\\"", "\"")
	    trimmed = trimmed.replace("\\'", "'")
	    return trimmed
	}
	
	protected def boolean isValidString(String s) {
        s !== null && !s.trim.isEmpty && s.trim !== "null"
    }

    protected def Map<String,Object> cleanMap(Map<String,Object> input) {
        val result = new LinkedHashMap<String,Object>()
        for (entry : input.entrySet()) {
            val key = entry.key
            val value = entry.value
            if (value instanceof String) {
                result.put(key, escapeString(value))
            } else if (value instanceof Map<?,?>) {
                result.put(key, cleanMap(value as Map<String,Object>))
            } else if (value instanceof List<?>) {
                val newList = new ArrayList<Object>()
                for (item : value) {
                    if (item instanceof Map<?,?>) {
                        newList.add(cleanMap(item as Map<String,Object>))
                    } else if (item instanceof String) {
                        newList.add(escapeString(item))
                    } else {
                        newList.add(item)
                    }
                }
                result.put(key, newList)
            } else {
                result.put(key, value)
            }
        }
        return result
    }
    
    protected def String getValidParameterKey(ParameterValue p) {
	    if (isValidString(p.name.toString)){
	        return p.name.toString.trim.replace(":", "")
	    } else if (isValidString(p.otherName)) {
	        return p.otherName.toString.trim.replace(":", "")
	    } 
	    return null
	}
    
	protected def Map<String, Object> configuration(Configuration config) {
	    val map = new LinkedHashMap<String, Object>()
	    
	    if (config.name !== null) map.put("name", config.name.toString)
	    map.putAll(variablesMap(config))
	    map.putAll(extendedParametersMap(config))
	    
	    return map
	}

	protected def Map<String,Object> variablesMap(Configuration config) {
	    val map = new LinkedHashMap<String,Object>()
	    if (config.pplVariables === null || config.pplVariables.isEmpty) return map    
	    val vars = new LinkedHashMap<String, String>()
	    for (v : config.pplVariables) {
	         vars.put(v.variableKey.toString, escapeString(v.variableValue.toString))
	    }
	    map.put("variables", vars)
	    return map
	}
	
	protected def Map<String,Object> extendedParametersMap(Configuration config) {
	    val map = new LinkedHashMap<String,Object>()
	    if (config.extendedParameters === null || config.extendedParameters.isEmpty || config.extendOrInclude === null) return map
	    val includeList = new ArrayList<Map<String, String>>()
       	for (f : config.extendedParameters) {
        	val key = if (isValidString(f.name.toString)) f.name else f.otherName
           	if (isValidString(key.toString) && isValidString(f.value)) {
            	val incl = new LinkedHashMap<String, String>()
                incl.put(key.toString, escapeString(f.value.toString))
                includeList.add(incl)
            }
        }
        map.put("include", includeList)
	    return map
	}

	protected def List<String> stages(EList<Stage> stages) {
        if (stages === null || stages.isEmpty) return new ArrayList<String>
        return stages.map[it.name.toString]
	}

	protected def Map<String, Object> jobs(EList<Stage> stages) {
    	val jobsMap = new LinkedHashMap<String, Object>()
        if (stages === null) return jobsMap
        for (stage : stages) {
            if (stage.jobs !== null) {
                for (job : stage.jobs) {
                    jobsMap.put(job.name.toString, buildJobMap(stage, job))
                }
            }
        }
        return jobsMap
	}

    protected def LinkedHashMap<String, Object> buildJobMap(Stage stage, Job job) {
        val jobMap = new LinkedHashMap<String, Object>()
        jobMap.put("stage", stage.name.toString)

        if (job.steps !== null && !job.steps.isEmpty) {
            val scripts = job.steps.map[escapeString(serializeStep(it))]
            jobMap.put("script", scripts)
        }

        if (job.jobParameterValues !== null && !job.jobParameterValues.isEmpty) {
            for (pv : job.jobParameterValues) {
                handleRules(jobMap, pv)
                handleOnly(jobMap, pv)
            }
        }

        return jobMap
    }

    protected def void handleRules(LinkedHashMap<String, Object> jobMap, ParameterValue pv) {
        if ("rules:".equals(pv.name?.toString?.trim)) {
            val rulesList = new ArrayList<LinkedHashMap<String, String>>()
            for (sub : pv.subParameters) {
                if ("if:".equals(sub.name?.toString?.trim)) {
                    val rule = new LinkedHashMap<String, String>()
                    rule.put("if", escapeString(sub.value?.toString ?: ""))
                    rulesList.add(rule)
                }
            }
            if (!rulesList.isEmpty) jobMap.put("rules", rulesList)
        }
    }

    protected def void handleOnly(LinkedHashMap<String, Object> jobMap, ParameterValue pv) {
        if ("only:".equals(pv.name?.toString?.trim)) {
            val refs = new ArrayList<String>()
            for (sub : pv.subParameters) {
                if ("refs".equals(sub.otherName)) {
                    refs.add(sub.value.toString.trim.replace("\"",""))
                }
            }
            if (!refs.isEmpty) jobMap.put("only", #{"refs" -> refs})
        }
    }

	protected def String serializeStep(Step step) {
        if (step instanceof Script) return (step as Script).command?.toString ?: ""
        if (step instanceof Action) return (step as Action).actionValue?.toString ?: ""
        return ""
    }

}
