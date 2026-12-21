package uclm.esi.alarcos.greenteam.pipeline.generator.bitbucket

import org.yaml.snakeyaml.Yaml
import org.yaml.snakeyaml.DumperOptions
import uclm.esi.alarcos.greenteam.pipeline.pipelineDSL.*
import java.util.ArrayList
import java.util.LinkedHashMap
import org.eclipse.emf.common.util.EList
import java.util.Map
import java.util.List

class BitbucketPipeline2Yaml {

	def String generateYaml(Pipeline pipeline) {
	    val map = new LinkedHashMap<String,Object>()
	
	    // Crear pipelines -> branches -> steps
	    val pipelinesMap = new LinkedHashMap<String,Object>()
	    val branchesMap = new LinkedHashMap<String,Object>()
	
	    for(evt : pipeline.triggers) {
	        if(evt.name?.toString.trim == "bitbucket:") {
	            for(b : evt.includedBranches) {
	                // Cada rama apunta a la lista de steps
	                val stepList = new ArrayList<Map<String,Object>>()
	                for(job : pipeline.jobs) {
	                    stepList.add(jobToStep(job))
	                }
	                branchesMap.put(escapeString(b.name.toString), stepList)
	            }
	        }
	    }
	
	    pipelinesMap.put("branches", branchesMap)
	    map.put("pipelines", pipelinesMap)
	
	    val options = new org.yaml.snakeyaml.DumperOptions
	    options.setDefaultFlowStyle(org.yaml.snakeyaml.DumperOptions.FlowStyle.BLOCK)
	    options.setPrettyFlow(false)
	    val yaml = new org.yaml.snakeyaml.Yaml(options)
	    return yaml.dump(cleanMap(map))
	}


    protected def Map<String,Object> cleanMap(Map<String,Object> input) {
        val result = new LinkedHashMap<String,Object>()
        for(entry : input.entrySet) {
            val key = entry.key
            val value = entry.value
            if(value instanceof String) {
                result.put(key, escapeString(value))
            } else if(value instanceof Map<?,?>) {
                result.put(key, cleanMap(value as Map<String,Object>))
            } else if(value instanceof List<?>) {
                val newList = new ArrayList<Object>()
                for(item : value) {
                    if(item instanceof Map<?,?>) {
                        newList.add(cleanMap(item as Map<String,Object>))
                    } else if(item instanceof String) {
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

    protected def String escapeString(String s) {
        if(s === null) return null
        var trimmed = s.trim
        if((trimmed.startsWith('"') && trimmed.endsWith('"')) ||
           (trimmed.startsWith("'") && trimmed.endsWith("'"))) {
            trimmed = trimmed.substring(1, trimmed.length - 1)
        }
        trimmed = trimmed.replace("\\\"", "\"")
        trimmed = trimmed.replace("\\'", "'")
        return trimmed
    }

	protected def Map<String,Object> branches(EList<Event> triggers) {
	    val branchMap = new LinkedHashMap<String,Object>()
	    for(evt : triggers) {
	        if(evt.name?.toString.trim == "bitbucket:") {
	            for(b : evt.includedBranches) {
	                // Cada rama apunta a una lista vacía de steps por ahora
	                branchMap.put(escapeString(b.name.toString), new ArrayList<Object>())
	            }
	        }
	    }
	    return branchMap
	}

	protected def Map<String,Object> jobToStep(Job job) {
    val stepWrapper = new LinkedHashMap<String,Object>()
    val stepMap = new LinkedHashMap<String,Object>()

    // Nombre del step
    stepMap.put("name", job.name.toString)

    // Procesar jobParameterValues dinámicamente
    if(job.jobParameterValues !== null && !job.jobParameterValues.isEmpty) {
        for(p : job.jobParameterValues) {
            val key = p.name?.toString?.trim?.replace(":", "")
            val valueRaw = p.value?.toString?.trim
            if(key !== null && valueRaw !== null) {
    if(key == "deployment") {
        stepMap.put("deployment", escapeString(valueRaw))
    } else if(key == "services" || key == "caches") {
        val list = new ArrayList<String>()
        for(v : valueRaw.split("-")) {
            val trimmed = v.trim
            if(!trimmed.isEmpty) list.add(trimmed)
        }
        stepMap.put(key, list)
    } else {
        stepMap.put(key, escapeString(valueRaw))
    }
}

        }
    }

    // Script del step
    val stepsList = new ArrayList<String>()
    if(job.steps !== null && !job.steps.isEmpty) {
        for(step : job.steps) {
            if(step instanceof Script) {
                val script = step as Script
                stepsList.add(escapeString(script.command?.toString))
            }
        }
    }
    if(!stepsList.isEmpty) stepMap.put("script", stepsList)

    // Anidamos bajo "step"
    stepWrapper.put("step", stepMap)
    return stepWrapper
}



}
