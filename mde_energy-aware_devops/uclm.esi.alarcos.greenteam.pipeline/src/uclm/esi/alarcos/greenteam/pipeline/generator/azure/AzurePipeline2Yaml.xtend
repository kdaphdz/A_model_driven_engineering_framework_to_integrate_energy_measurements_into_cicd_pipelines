package uclm.esi.alarcos.greenteam.pipeline.generator.azure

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
import uclm.esi.alarcos.greenteam.pipeline.pipelineDSL.Event
import java.util.ArrayList
import java.util.LinkedHashMap
import java.util.Map
import java.util.List
import org.eclipse.emf.common.util.EList

class AzurePipeline2Yaml {

	def String generateYaml(Pipeline pipeline) {
	    val map = new LinkedHashMap<String, Object>()
	
	    if (pipeline.pipelineConfiguration !== null) {
	        val configMap = configuration(pipeline.pipelineConfiguration)
	        map.putAll(configMap)
	    }   	
	
	    if (pipeline.triggers !== null && !pipeline.triggers.isEmpty) {
	        map.putAll(events(pipeline.triggers))
	    }
	    
		if (pipeline.jobOrStageVar !== null && pipeline.jobOrStageVar.trim.equals("stages:")) {
			map.put("stages", stages(pipeline.stages))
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
	    var str = s.trim
	
	    str = str.replace("&quot;", "\"")
	    str = str.replace("&apos;", "'")
	
	    if ((str.startsWith("\"") && str.endsWith("\"")) ||
	        (str.startsWith("'") && str.endsWith("'"))) {
	        str = str.substring(1, str.length - 1)
	    }
	
	    str = str.replace("\\\"", "\"")
	    str = str.replace("\\'", "'")
	    str = str.replaceAll("\\\\", "")
	
	    return str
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
    
    protected def boolean isValidString(String s) {
        s !== null && !s.trim.isEmpty && s.trim !== "null"
    }
    
    protected def String getValidParameterKey(ParameterValue p) {
	    if (isValidString(p.name.toString)) {
	        return p.name.toString.trim.replace(":", "")
	    } else if (isValidString(p.otherName)) {
	        return p.otherName.toString.trim.replace(":", "")
	    } 
	    return null
	}
    
	protected def Map<String, Object> configuration(Configuration config) {
	    val map = new LinkedHashMap<String, Object>()
	    
	    if (config.name !== null) map.put("name", config.name.toString)
	    map.putAll(poolMap(config))
	    map.putAll(resourcesMap(config))
	    map.putAll(variablesMap(config))
	    map.putAll(parametersMap(config))
	    map.putAll(extendedParametersMap(config))
	    
	    return map
	}
    
	protected def Map<String, Object> poolMap(Configuration config) {
	    val map = new LinkedHashMap<String,Object>()
	    if (config.vmName !== null || config.vmImage !== null || config.vmDemands !== null) {
	        val poolMap = new LinkedHashMap<String,Object>()
	        if (config.vmName !== null) poolMap.put("name", config.vmName.toString)
	        if (config.vmImage !== null) poolMap.put("vmImage", config.vmImage.toString)
	        if (config.vmDemands !== null) poolMap.put("demands", config.vmDemands.toString)
	        map.put("pool", poolMap)
	    }
	    return map
	}

	protected def Map<String, Object> resourcesMap(Configuration config) {
	    val map = new LinkedHashMap<String,Object>()
	    if (config.resources === null || config.resources.isEmpty) return map
	
	    val resMap = new LinkedHashMap<String,Object>()
	    for (r : config.resources) {
	        if (r.resourceValues !== null && !r.resourceValues.isEmpty) {
	            val vals = new ArrayList<LinkedHashMap<String,Object>>()
	            for (v : r.resourceValues) {
	                val single = new LinkedHashMap<String,Object>()
	                if (v.name !== null && v.value !== null)
	                    single.put(v.name.toString.replace(":", ""), v.value.toString)
	                if (v.subParameters !== null && !v.subParameters.isEmpty) {
	                    for (sp : v.subParameters) {
	                        val key = getValidParameterKey(sp)
	                        if (key !== null) single.put(key, sp.value?.toString)
	                    }
	                }
	                vals.add(single)
	            }
	            resMap.put(r.resourceName.replace(":", ""), vals)
	        } else {
	            resMap.put(r.resourceName.replace(":", ""), new ArrayList<String>())
	        }
	    }
	    map.put("resources", resMap)
	    return map
	}

	protected def Map<String,Object> variablesMap(Configuration config) {
	    val map = new LinkedHashMap<String,Object>()
	    if (config.pplVariables === null || config.pplVariables.isEmpty) return map
	
	    val vars = new ArrayList<Map<String,Object>>()
	    for (v : config.pplVariables) {
	        val varMap = new LinkedHashMap<String,Object>()
	        if (v.variableKey !== null && v.variableValue !== null) {
	            varMap.put("name", v.variableKey.toString)
	            varMap.put("value", v.variableValue.toString)
	        } else if (v.name !== null) {
	            varMap.put("name", v.name.toString)
	            varMap.put("value", v.value?.toString)
	        }
	        vars.add(varMap)
	    }
	    map.put("variables", vars)
	    return map
	}
	
    protected def Map<String,Object> parametersMap(Configuration config) {
	    val map = new LinkedHashMap<String,Object>()
	    if (config.parameterValues === null || config.parameterValues.isEmpty) return map
	
	    val params = new ArrayList<LinkedHashMap<String,Object>>()
	    for (p : config.parameterValues) params.add(createParamMap(p))
	    map.put("parameters", params)
	    return map
	}
	
	protected def Map<String,Object> extendedParametersMap(Configuration config) {
	    val map = new LinkedHashMap<String,Object>()
	    if (config.extendedParameters === null || config.extendedParameters.isEmpty || config.extendOrInclude === null) return map
	
	    val extendMap = new LinkedHashMap<String,Object>()
	    for (e : config.extendedParameters) {
	        val key = getValidParameterKey(e)
	        if (key == "template") {
	            extendMap.put("template", e.value?.toString)
	        } else if (key == "parameters") {
	            val paramMap = new LinkedHashMap<String,Object>()
	            for (p : e.subParameters) {
	                val pKey = getValidParameterKey(p)
	                if (pKey !== null) {
	                    if (p.subParameters !== null && !p.subParameters.isEmpty) {
	                        paramMap.put(pKey, buildParameterMap(p))
	                    } else {
	                        paramMap.put(pKey, p.value?.toString)
	                    }
	                }
	            }
	            extendMap.put("parameters", paramMap)
	        }
	    }
	    map.put("extends", extendMap)
	    return map
	}

	protected def LinkedHashMap<String,Object> createParamMap(ParameterValue p) {
	    val paramMap = new LinkedHashMap<String,Object>()
	    
	    val key = if (isValidString(p.name.toString)) 
	                  p.name.toString.replace(":", "") 
	              else if (isValidString(p.otherName)) 
	                  p.otherName.toString.replace(":", "")
	              else 
	                  null
	
	    if (key !== null) {
	        paramMap.put("name", key)
	        if (p.subParameters !== null && !p.subParameters.isEmpty) {
	            paramMap.put("type", "object")
	            val defaultMap = new LinkedHashMap<String,Object>()
	            for (sp : p.subParameters) {
	                val subKey = if (isValidString(sp.name.toString)) sp.name.toString.replace(":", "")
	                             else if (isValidString(sp.otherName)) sp.otherName.toString.replace(":", "")
	                             else null
	                if (subKey !== null) {
	                    if (sp.subParameters !== null && !sp.subParameters.isEmpty) {
	                        defaultMap.put(subKey, buildParameterMap(sp))
	                    } else {
	                        defaultMap.put(subKey, sp.value?.toString ?: "")
	                    }
	                }
	            }
	            paramMap.put("default", defaultMap)
	        } 
	        else if (p.value !== null) {
	            paramMap.put("type", "string")
	            paramMap.put("default", p.value.toString)
	        } 
	        else {
	            paramMap.put("type", "string")
	            paramMap.put("default", "")
	        }
	    }
	    
	    return paramMap
	}

	protected def LinkedHashMap<String,Object> buildParameterMap(ParameterValue p) {
	    val nestedMap = new LinkedHashMap<String,Object>()
	    for (sp : p.subParameters) {
	        val subKey = if (isValidString(sp.name.toString)) sp.name.toString.replace(":", "")
	                     else if (isValidString(sp.otherName)) sp.otherName.toString.replace(":", "")
	                     else null
	        if (subKey !== null) {
	            if (sp.subParameters !== null && !sp.subParameters.isEmpty) {
	                nestedMap.put(subKey, buildParameterMap(sp))
	            } else {
	                nestedMap.put(subKey, sp.value?.toString ?: "")
	            }
	        }
	    }
	    return nestedMap
	}
	
protected def LinkedHashMap<String, Object> events(EList<Event> triggers) {
    val result = new LinkedHashMap<String, Object>()

    val pushInclude = newArrayList
    val pushExclude = newArrayList
    val prInclude = newArrayList
    val prExclude = newArrayList
    var hasPush = false
    var hasPR = false

    for (t : triggers) {
        val name = escapeString(t.name?.toString ?: "").replace(":", "").trim.toLowerCase
        if (name == "push") hasPush = true
        if (name == "pr" || name == "pull_request") hasPR = true

        if (t.includedBranches !== null) {
            for (b : t.includedBranches) {
                if (name == "pr" || name == "pull_request")
                    prInclude.add(escapeString(b.name))
                else
                    pushInclude.add(escapeString(b.name))
            }
        }

        if (t.excludedBranches !== null) {
            for (b : t.excludedBranches) {
                if (name == "pr" || name == "pull_request")
                    prExclude.add(escapeString(b.name))
                else
                    pushExclude.add(escapeString(b.name))
            }
        }
    }

    // --- Trigger (push) ---
    if (!pushInclude.isEmpty || !pushExclude.isEmpty) {
        val triggerMap = newLinkedHashMap
        val branchesMap = newLinkedHashMap
        if (!pushInclude.isEmpty) branchesMap.put("include", pushInclude)
        if (!pushExclude.isEmpty) branchesMap.put("exclude", pushExclude)
        triggerMap.put("branches", branchesMap)
        result.put("trigger", triggerMap)
    } else if (hasPush) {
        // Si hay trigger "push:" sin ramas definidas
        result.put("trigger", newArrayList("push"))
    }

    // --- PR (pull request) ---
    if (!prInclude.isEmpty || !prExclude.isEmpty) {
        val prMap = newLinkedHashMap
        val branchesMap = newLinkedHashMap
        if (!prInclude.isEmpty) branchesMap.put("include", prInclude)
        if (!prExclude.isEmpty) branchesMap.put("exclude", prExclude)
        prMap.put("branches", branchesMap)
        result.put("pr", prMap)
    } else if (hasPR) {
        result.put("pr", newArrayList("pull_request"))
    }

    return result
}


	protected def List<Map<String,Object>> stages(EList<Stage> stages) {
	    val stageList = new ArrayList<Map<String,Object>>()
	    for (s : stages) {
	        val stageMap = new LinkedHashMap<String,Object>()
	        if (s.name !== null) stageMap.put("stage", s.name.toString)
	        if (s.displayName !== null) stageMap.put("displayName", s.displayName.toString)
	        if (s.conditionValue !== null) stageMap.put("condition", s.conditionValue.toString)
	        if (s.isSkippable !== null) stageMap.put("isSkippable", s.isSkippable.toString)
	
	        if (s.poolValue !== null || s.vmName !== null || s.vmImage !== null || s.vmDemands !== null) {
	            val poolMap = new LinkedHashMap<String,Object>()
	            if (s.poolValue !== null) poolMap.put("pool", s.poolValue.toString)
	            else {
	                val innerPool = new LinkedHashMap<String,Object>()
	                if (s.vmName !== null) innerPool.put("name", s.vmName.toString)
	                if (s.vmImage !== null) innerPool.put("vmImage", s.vmImage.toString)
	                if (s.vmDemands !== null) innerPool.put("demands", s.vmDemands.toString)
	                poolMap.put("pool", innerPool)
	            }
	            stageMap.putAll(poolMap)
	        }
	
	        if (s.stageVariables !== null && !s.stageVariables.isEmpty) {
	            val vars = new ArrayList<Map<String,Object>>()
	            for (v : s.stageVariables) {
	                val varMap = new LinkedHashMap<String,Object>()
	                varMap.put("name", v.name.toString)
	                varMap.put("value", v.value?.toString)
	                vars.add(varMap)
	            }
	            stageMap.put("variables", vars)
	        }
	
	        if (s.jobs !== null && !s.jobs.isEmpty) {
	            stageMap.put("jobs", jobs(s.jobs))
	        }
	
	        stageList.add(stageMap)
	    }
	    return stageList
	}

	protected def List<Map<String,Object>> jobs(EList<Job> jobsList) {
	    val result = new ArrayList<Map<String,Object>>()
	    for(job : jobsList) {
	        val jobMap = new LinkedHashMap<String,Object>()
	        if(job.name !== null) jobMap.put("job", job.name.toString)
	
	        if(job.jobParameterValues !== null && !job.jobParameterValues.empty) {
	            for (p : job.jobParameterValues) {
	                if (p.name.toString.trim.equals("pool:")) {
	                    if (p.subParameters !== null && !p.subParameters.empty) {
	                        val poolMap = new LinkedHashMap<String,Object>()
	                        for (sp : p.subParameters) {
	                            poolMap.put(sp.name.toString.replace(":", ""), escapeString(sp.value?.toString))
	                        }
	                        jobMap.put("pool", poolMap)
	                    } else if (p.value !== null) {
	                        jobMap.put("pool", escapeString(p.value?.toString))
	                    }
	                }
	            }
	        }
	
	        if(job.references !== null && !job.references.isEmpty) {
	            val depList = new ArrayList<String>()
	            for(r : job.references) depList.add(r.name.toString)
	            jobMap.put("dependsOn", depList)
	        }
	
	        if(job.steps !== null && !job.steps.isEmpty) {
	            jobMap.put("steps", steps(job.steps))
	        }
	
	        result.add(jobMap)
	    }
	    return result
	}

    protected def List<Map<String,Object>> steps(EList<Step> stepsList) {
        val result = new ArrayList<Map<String,Object>>()
        for(step : stepsList) {
            val map = serializeStep(step)
            if(!map.isEmpty) result.add(map)
        }
        return result
    }

    protected def String extractDisplayNameFromSteps(EList<Step> subSteps) {
        for(sub : subSteps) {
            if(sub instanceof Action) {
                val action = sub as Action
                if(action.actionKeyword !== null && action.actionKeyword.toString.trim == "displayName:") {
                    if(action.actionValue !== null)
                        return action.actionValue.toString.trim.replaceAll("^\"|\"$", "")
                }
            }
        }
        return null
    }

	// ------------------------------------------
	// ✅ FIXED: PRESERVA SCRIPTS Y COMILLAS
	// ------------------------------------------
	protected def Map<String,Object> serializeStep(Step step) {
	    val stepMap = new LinkedHashMap<String,Object>()
	
	    if(step instanceof Script) {
	        val script = step as Script
	        val dn = if(script.subSteps !== null) extractDisplayNameFromSteps(script.subSteps) else null
	        val cmd = script.command?.trim ?: ""
	
	        switch(script.name) {
case "task:": {
    stepMap.put("task", cmd)  // cmd ya debe estar escapado para comillas

    if(script.subSteps !== null && !script.subSteps.isEmpty) {
        val inputsMap = new LinkedHashMap<String,Object>()
        for(sub : script.subSteps) {
            if(sub instanceof Action) {
                val action = sub as Action
                if(action.actionKeyword !== null && action.actionKeyword.toString.trim == "inputs:") {
                    for(inner : action.subSteps) {
                        if(inner instanceof Script) {
                            // 1️⃣ Obtiene el comando original
                            var scriptCmd = (inner as Script).command ?: ""
                            
                            // 2️⃣ Reemplaza "\n" literales por saltos de línea reales
                            scriptCmd = scriptCmd.replace("\\n", "\n")

                            // 3️⃣ Escapa comillas internas pero no los saltos de línea
                            scriptCmd = escapeString(scriptCmd)

                            // 4️⃣ Asigna al inputsMap
                            inputsMap.put("script", scriptCmd)
                        }
                    }
                }
            }
        }
        if(!inputsMap.isEmpty) stepMap.put("inputs", inputsMap)
    }

    if(dn !== null) stepMap.put("displayName", dn)
}


	            case "bash:": {
	                stepMap.put("bash", cmd)
	                if(dn !== null) stepMap.put("displayName", dn)
	            }
	            case "powershell:": {
	                stepMap.put("powershell", cmd)
	                if(dn !== null) stepMap.put("displayName", dn)
	            }
	            case "pwsh:": {
	                stepMap.put("pwsh", cmd)
	                if(dn !== null) stepMap.put("displayName", dn)
	            }
	            case "script:": {
	                stepMap.put("script", cmd)
	                if(dn !== null) stepMap.put("displayName", dn)
	            }
	            case "checkout:": {
	                stepMap.put("checkout", cmd)
	            }
	            case "publish:": {
	                stepMap.put("publish", cmd)
	                if(dn !== null) stepMap.put("displayName", dn)
	            }
	            case "download:": {
	                stepMap.put("download", cmd)
	                if(dn !== null) stepMap.put("displayName", dn)
	            }
	            case "getPackage:": {
	                stepMap.put("getPackage", cmd)
	                if(dn !== null) stepMap.put("displayName", dn)
	            }
	            case "template:": {
	                stepMap.put("template", cmd)
	                if(dn !== null) stepMap.put("displayName", dn)
	            }
	        }
	
	    } else if(step instanceof Action) {
	        val action = step as Action
	        if(action.actionName !== null) {
	            stepMap.put("name", action.actionName)
	        } else if(action.actionKeyword !== null) {
	            stepMap.put(action.actionKeyword?.toString, action.actionValue?.toString)
	        } else if(action.otherKeyword !== null) {
	            stepMap.put(action.otherKeyword?.toString, action.actionValue?.toString)
	        }
	    }
	
	    return stepMap
	}
}
