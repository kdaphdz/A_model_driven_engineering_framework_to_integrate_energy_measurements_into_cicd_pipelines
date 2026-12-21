package uclm.esi.alarcos.greenteam.pipeline.generator.github

import org.yaml.snakeyaml.Yaml
import org.yaml.snakeyaml.DumperOptions
import uclm.esi.alarcos.greenteam.pipeline.pipelineDSL.Pipeline
import uclm.esi.alarcos.greenteam.pipeline.pipelineDSL.Configuration
import uclm.esi.alarcos.greenteam.pipeline.pipelineDSL.ParameterValue
import uclm.esi.alarcos.greenteam.pipeline.pipelineDSL.Job
import uclm.esi.alarcos.greenteam.pipeline.pipelineDSL.Step
import uclm.esi.alarcos.greenteam.pipeline.pipelineDSL.Script
import uclm.esi.alarcos.greenteam.pipeline.pipelineDSL.Action
import uclm.esi.alarcos.greenteam.pipeline.pipelineDSL.Event
import uclm.esi.alarcos.greenteam.pipeline.pipelineDSL.PipelineEventKeyword
import java.util.ArrayList
import java.util.LinkedHashMap
import java.util.Map
import java.util.List
import org.eclipse.emf.common.util.EList

class GitHubPipeline2Yaml {

    def String generateYaml(Pipeline pipeline) {
        val map = new LinkedHashMap<String, Object>()

        if (pipeline.pipelineConfiguration !== null) {
            val configMap = configuration(pipeline.pipelineConfiguration)
            map.putAll(configMap)
        }   

        if (pipeline.triggers !== null && !pipeline.triggers.isEmpty) {
            map.putAll(events(pipeline.triggers))
        }

        if (pipeline.jobOrStageVar !== null && pipeline.jobOrStageVar.trim.equals("jobs:")) {
            map.put("jobs", jobs(pipeline.jobs))
        }

        val cleaned = cleanMap(map)
        val options = new DumperOptions
        options.setDefaultFlowStyle(DumperOptions.FlowStyle.BLOCK)
        options.setPrettyFlow(false)
        options.setDefaultScalarStyle(DumperOptions.ScalarStyle.PLAIN)
        options.setWidth(1000) 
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

protected def Map<String,Object> cleanMap(Map<String,Object> input) {
    val result = new LinkedHashMap<String,Object>()
    
    for (entry : input.entrySet()) {
        val key = entry.key
        val value = entry.value

        if (value instanceof String) {
            var cleaned = escapeString(value)
            
            // Normaliza saltos de línea reales
            cleaned = cleaned.replace("\\r\\n", "\n")
                             .replace("\\n", "\n")
                             .replace("\\r", "\n")
            
            // Mantener como cadena con saltos de línea (no lista)
            result.put(key, cleaned)

        } else if (value instanceof Map<?,?>) {
            result.put(key, cleanMap(value as Map<String,Object>))

        } else if (value instanceof List<?>) {
            val newList = new ArrayList<Object>()
            for (item : value) {
                if (item instanceof Map<?,?>) {
                    newList.add(cleanMap(item as Map<String,Object>))
                } else if (item instanceof String) {
                    var cleanedItem = escapeString(item)
                    cleanedItem = cleanedItem.replace("\\r\\n", "\n")
                                             .replace("\\n", "\n")
                                             .replace("\\r", "\n")
                    newList.add(cleanedItem)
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


    
   	protected def boolean isValidString(String s) {
        s !== null && !s.trim.isEmpty && s.trim !== "null"
    }

    protected def String getValidParameterKey(ParameterValue p) {
        if (p.name !== null && p.name.toString.trim != "" && p.name.toString.trim != "null") {
            return p.name.toString.trim.replace(":", "")
        } else if (p.otherName !== null && p.otherName.toString.trim != "" && p.otherName.toString.trim != "null") {
            return p.otherName.toString.trim.replace(":", "")
        } 
        return null
    }

    protected def Map<String, Object> configuration(Configuration config) {
        val map = new LinkedHashMap<String, Object>()    
        map.putAll(nameAndRunNameMap(config))
        map.putAll(defaultsMap(config))
        map.putAll(permissionsMap(config))
        map.putAll(concurrencyMap(config))
        map.putAll(variablesMap(config))
        map.putAll(parametersMap(config))
        map.putAll(extendedParametersMap(config))    
        map
    }

    protected def Map<String,Object> nameAndRunNameMap(Configuration config) {
        val map = new LinkedHashMap<String,Object>()
        if (config.name !== null) map.put("name", config.name.toString)
        if (config.runName !== null) map.put("run-name", config.runName.toString)
        map
    }

    protected def Map<String,Object> defaultsMap(Configuration config) {
        val map = new LinkedHashMap<String,Object>()
        if (config.defaultShellValue !== null || config.defaultWDValue !== null) {
            val defaults = new LinkedHashMap<String,Object>()
            if (config.defaultShellValue !== null) defaults.put("shell", config.defaultShellValue.toString)
            if (config.defaultWDValue !== null) defaults.put("working-directory", config.defaultWDValue.toString)
            if (!defaults.isEmpty) map.put("defaults", #{"run" -> defaults})
        }
        map
    }

    protected def Map<String,Object> permissionsMap(Configuration config) {
        val map = new LinkedHashMap<String,Object>()
        if (config.allPermission !== null) {
            map.put("permissions", config.allPermission.toString)
        } else if (config.indPermissions !== null && !config.indPermissions.isEmpty) {
            val permMap = new LinkedHashMap<String,Object>()
            for (p : config.indPermissions) {
                if (p !== null && p.contains(":")) {
                    val parts = p.split(":", 2)
                    permMap.put(parts.get(0).trim, parts.get(1).trim)
                }
            }
            if (!permMap.isEmpty) map.put("permissions", permMap)
        }
        map
    }

    protected def Map<String,Object> concurrencyMap(Configuration config) {
        val map = new LinkedHashMap<String,Object>()
        if (config.concurrency !== null || config.group !== null || config.cancelConcurrence !== null) {
            if (config.concurrency !== null) map.put("concurrency", config.concurrency)
            else {
                val concMap = new LinkedHashMap<String,Object>()
                if (config.group !== null) concMap.put("group", config.group)
                if (config.cancelConcurrence !== null) concMap.put("cancel-in-progress", config.cancelConcurrence)
                if (!concMap.isEmpty) map.put("concurrency", concMap)
            }
        }
        map
    }

    protected def Map<String,Object> variablesMap(Configuration config) {
        val map = new LinkedHashMap<String,Object>()
        if (config.pplVariables === null || config.pplVariables.isEmpty) return map

        val envMap = new LinkedHashMap<String,Object>()
        for (v : config.pplVariables) {
            val key = if (v.variableKey !== null) v.variableKey.toString
                      else if (v.name !== null) v.name.toString
                      else null
            if (key !== null) envMap.put(key, v.value?.toString ?: v.variableValue?.toString ?: "")
        }
        if (!envMap.isEmpty) map.put("env", envMap)
        map
    }

    protected def Map<String,Object> parametersMap(Configuration config) {
        val map = new LinkedHashMap<String,Object>()
        if (config.parameterValues === null || config.parameterValues.isEmpty) return map

        val inputsMap = new LinkedHashMap<String,Object>()
        for (p : config.parameterValues) {
            val key = getValidParameterKey(p)
            if (key !== null) inputsMap.put(key, p.value?.toString ?: "")
        }
        if (!inputsMap.isEmpty) map.put("inputs", inputsMap)
        map
    }

    protected def Map<String,Object> extendedParametersMap(Configuration config) {
        val map = new LinkedHashMap<String,Object>()
        if (config.extendedParameters === null || config.extendedParameters.isEmpty) return map

        for (e : config.extendedParameters) {
            val key = getValidParameterKey(e)
            if (key == "template" && e.value !== null) {
                map.put("uses", e.value.toString)
            } else if (key == "parameters" && e.subParameters !== null && !e.subParameters.isEmpty) {
                val inputsMap = new LinkedHashMap<String,Object>()
                for (p : e.subParameters) {
                    val pKey = getValidParameterKey(p)
                    if (pKey !== null) inputsMap.put(pKey, p.value?.toString ?: "")
                }
                if (!inputsMap.isEmpty) map.put("with", inputsMap)
            }
        }
        map
    }

    protected def LinkedHashMap<String,Object> events(EList<Event> triggers) {
        val result = new LinkedHashMap<String,Object>()
        val onMap = new LinkedHashMap<String,Object>()

        for (t : triggers) {
            if (t.name === PipelineEventKeyword.PPL_EVT_PUSH || t.name === PipelineEventKeyword.PPL_EVT_PULL_REQUEST) {
                var eventMap = onMap.get(t.name.toString) as LinkedHashMap<String,Object>
                if(eventMap === null) {
                    eventMap = new LinkedHashMap<String,Object>()
                    val cleanName = t.name.toString.trim.replace(":", "")
                    onMap.put(cleanName, eventMap)
                }
                if (t.includedBranches !== null && !t.includedBranches.isEmpty) {
                    val includeList = new ArrayList<String>()
                    for (b : t.includedBranches) includeList.add(b.name.toString)
                    eventMap.put("branches", includeList)
                }
                if (t.excludedBranches !== null && !t.excludedBranches.isEmpty) {
                    val excludeList = new ArrayList<String>()
                    for (b : t.excludedBranches) excludeList.add(b.name.toString)
                    eventMap.put("branches-ignore", excludeList)
                }
                if (t.includedPaths !== null && !t.includedPaths.isEmpty) eventMap.put("paths", t.includedPaths)
                if (t.excludedPaths !== null && !t.excludedPaths.isEmpty) eventMap.put("paths-ignore", t.excludedPaths)
                if (t.includedTags !== null && !t.includedTags.isEmpty) eventMap.put("tags", t.includedTags)
                if (t.excludedTags !== null && !t.excludedTags.isEmpty) eventMap.put("tags-ignore", t.excludedTags)
            }
            if (t.scheduleNameKW !== null && t.triggerSchedules !== null) {
                val schedulesList = new ArrayList<LinkedHashMap<String,Object>>()
                for (s : t.triggerSchedules) {
                    val scheduleMap = new LinkedHashMap<String,Object>()
                    if (s.cronValue !== null) scheduleMap.put("cron", s.cronValue.toString)
                    schedulesList.add(scheduleMap)
                }
                onMap.put("schedule", schedulesList)
            }

            if (t.workflowTypeKW !== null) {
                val wfMap = new LinkedHashMap<String,Object>()
                if (t.workFlowActivities !== null && !t.workFlowActivities.isEmpty) {
                    for (act : t.workFlowActivities) {
                        if (act.name !== null && act.name.toString === "inputs:") {
                            val inputsMap = new LinkedHashMap<String,Object>()
                            for (p : act.activities) {
                                val key = getValidParameterKey(p)
                                if (key !== null) inputsMap.put(key, p.value?.toString ?: "")
                            }
                            if (!inputsMap.isEmpty) wfMap.put("inputs", inputsMap)
                        }
                    }
                }
                onMap.put(t.workflowTypeKW.toString.replace(":", ""), wfMap)
            }
        }

        if (!onMap.isEmpty) {
            result.put("on", onMap)
        }
        result
    }

	protected def Map<String, Object> jobs(EList<Job> jobsList) {
	    val jobsMap = new LinkedHashMap<String, Object>()
	    for (j : jobsList) {
	        val jobContent = new LinkedHashMap<String, Object>()	
	        if (j.jobParameterValues !== null) {
	            for (pv : j.jobParameterValues) {
	                if (isValidString(pv.name.toString) && isValidString(pv.value)) {
	                    jobContent.put(pv.name.toString.replace(":", ""), pv.value)
	                }
	            }
	        }
	        if (isValidString(j.dependKW) && j.references !== null && !j.references.isEmpty) {
	            if (j.references.size === 1) {
	                jobContent.put(j.dependKW.replace(":", ""), j.references.get(0).name)
	            } else {
	                val refs = new ArrayList<String>()
	                for (ref : j.references) refs.add(ref.name)
	                jobContent.put(j.dependKW.replace(":", ""), refs)
	            }
	        }	
	        if (j.steps !== null && !j.steps.isEmpty) {
	            val stepsList = new ArrayList<Map<String, Object>>()
	            for (s : j.steps) {
	                val stepMaps = serializeStep(s)
	                stepsList.addAll(stepMaps)
	            }
	            if (!stepsList.isEmpty) jobContent.put("steps", stepsList)
	        }        
	        if (!jobContent.isEmpty) jobsMap.put(j.name, jobContent)
	    }
	
	    return jobsMap
	}

    protected def List<Map<String,Object>> steps(EList<Step> stepsList) {
        val result = new ArrayList<Map<String,Object>>()
        for (s : stepsList) {
            val stepMaps = serializeStep(s)
            result.addAll(stepMaps)
        }
        result
    }

	protected def List<Map<String, Object>> serializeStep(Step s) {
	    val stepsList = new ArrayList<Map<String, Object>>()
	    if (s instanceof Action) {
	        val actionStep = serializeAction(s as Action)
	        if (!actionStep.isEmpty) stepsList.add(actionStep)
	    } else if (s instanceof Script) {
	        val scriptStep = serializeScript(s as Script)
	        if (!scriptStep.isEmpty) stepsList.add(scriptStep)
	    }
	    stepsList
	}

	protected def Map<String,Object> serializeAction(Action a) {
	    val stepMap = new LinkedHashMap<String,Object>()
	
	    if (isValidString(a.actionName)) {
	        stepMap.put("name", a.actionName)
	    }
	
	    if (isValidString(a.actionKeyword?.toString) && isValidString(a.actionValue)) {
	        val key = a.actionKeyword.toString.replace(":", "")
	        stepMap.put(key, a.actionValue)
	    }
	
	    if (a.subSteps !== null && !a.subSteps.empty) {
	        for (sub : a.subSteps) {
	            if (sub instanceof Action) {
	                val subA = sub as Action
	                if (isValidString(subA.actionKeyword?.toString)) {
	                    val key = subA.actionKeyword.toString.replace(":", "")
	                    if (key != "with") {
	                        if (!stepMap.containsKey(key)) stepMap.put(key, subA.actionValue)
	                    } else {
	                        if (subA.subSteps !== null && !subA.subSteps.empty) {
	                            val withMap = new LinkedHashMap<String,Object>()
	                            for (w : subA.subSteps) {
	                                if (w instanceof Action) {
	                                    val wa = w as Action
	                                    if (wa.otherKeyword !== null && isValidString(wa.actionValue)) {
	                                        withMap.put(wa.otherKeyword.replace(":", ""), wa.actionValue)
	                                    }
	                                }
	                            }
	                            stepMap.put("with", withMap)
	                        }
	                    }
	                }
	            } else if (sub instanceof Script) {
	                val nestedSteps = serializeStep(sub)
	                for (ns : nestedSteps) {
	                    for (entry : ns.entrySet) {
	                        if (!stepMap.containsKey(entry.key)) stepMap.put(entry.key, entry.value)
	                    }
	                }
	            }
	        }
	    }
	    stepMap
	}

	protected def Map<String,Object> serializeScript(Script sc) {
	    val stepMap = new LinkedHashMap<String,Object>()
	    
		if (isValidString(sc.name) && isValidString(sc.command)) {
		    val key = sc.name.trim.replace(":", "")
		    var cleanedCommand = escapeString(sc.command)
		
		    // Si contiene "\n", conviértelo en saltos de línea reales
		    if (cleanedCommand.contains("\\n")) {
		        cleanedCommand = cleanedCommand.replace("\\n", "\n")
		    }
		
		    stepMap.put(key, cleanedCommand)
		}

	
	    if (sc.subSteps !== null && !sc.subSteps.empty) {
	        val nestedSteps = new ArrayList<Map<String,Object>>()
	        for (sub : sc.subSteps) {
	            nestedSteps.addAll(serializeStep(sub))
	        }
	        if (!nestedSteps.isEmpty) stepMap.put("steps", nestedSteps)
	    }
	
	    stepMap
	}

}
