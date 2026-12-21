package uclm.esi.alarcos.greenteam.pipeline.generator.azure;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import org.eclipse.emf.common.util.EList;
import org.eclipse.xtext.xbase.lib.CollectionLiterals;
import org.yaml.snakeyaml.DumperOptions;
import org.yaml.snakeyaml.Yaml;
import uclm.esi.alarcos.greenteam.pipeline.pipelineDSL.Action;
import uclm.esi.alarcos.greenteam.pipeline.pipelineDSL.Branch;
import uclm.esi.alarcos.greenteam.pipeline.pipelineDSL.Configuration;
import uclm.esi.alarcos.greenteam.pipeline.pipelineDSL.Event;
import uclm.esi.alarcos.greenteam.pipeline.pipelineDSL.Job;
import uclm.esi.alarcos.greenteam.pipeline.pipelineDSL.ParameterValue;
import uclm.esi.alarcos.greenteam.pipeline.pipelineDSL.Pipeline;
import uclm.esi.alarcos.greenteam.pipeline.pipelineDSL.PipelineEventKeyword;
import uclm.esi.alarcos.greenteam.pipeline.pipelineDSL.PipelineKeyword;
import uclm.esi.alarcos.greenteam.pipeline.pipelineDSL.Resource;
import uclm.esi.alarcos.greenteam.pipeline.pipelineDSL.Script;
import uclm.esi.alarcos.greenteam.pipeline.pipelineDSL.Stage;
import uclm.esi.alarcos.greenteam.pipeline.pipelineDSL.Step;
import uclm.esi.alarcos.greenteam.pipeline.pipelineDSL.Variable;

@SuppressWarnings("all")
public class AzurePipeline2Yaml {
  public String generateYaml(final Pipeline pipeline) {
    final LinkedHashMap<String, Object> map = new LinkedHashMap<String, Object>();
    Configuration _pipelineConfiguration = pipeline.getPipelineConfiguration();
    boolean _tripleNotEquals = (_pipelineConfiguration != null);
    if (_tripleNotEquals) {
      final Map<String, Object> configMap = this.configuration(pipeline.getPipelineConfiguration());
      map.putAll(configMap);
    }
    if (((pipeline.getTriggers() != null) && (!pipeline.getTriggers().isEmpty()))) {
      map.putAll(this.events(pipeline.getTriggers()));
    }
    if (((pipeline.getJobOrStageVar() != null) && pipeline.getJobOrStageVar().trim().equals("stages:"))) {
      map.put("stages", this.stages(pipeline.getStages()));
    }
    final Map<String, Object> cleaned = this.cleanMap(map);
    final DumperOptions options = new DumperOptions();
    options.setDefaultFlowStyle(DumperOptions.FlowStyle.BLOCK);
    options.setPrettyFlow(false);
    final Yaml yaml = new Yaml(options);
    return yaml.dump(cleaned);
  }

  protected String escapeString(final String s) {
    if ((s == null)) {
      return null;
    }
    String str = s.trim();
    str = str.replace("&quot;", "\"");
    str = str.replace("&apos;", "\'");
    if (((str.startsWith("\"") && str.endsWith("\"")) || (str.startsWith("\'") && str.endsWith("\'")))) {
      int _length = str.length();
      int _minus = (_length - 1);
      str = str.substring(1, _minus);
    }
    str = str.replace("\\\"", "\"");
    str = str.replace("\\\'", "\'");
    str = str.replaceAll("\\\\", "");
    return str;
  }

  protected Map<String, Object> cleanMap(final Map<String, Object> input) {
    final LinkedHashMap<String, Object> result = new LinkedHashMap<String, Object>();
    Set<Map.Entry<String, Object>> _entrySet = input.entrySet();
    for (final Map.Entry<String, Object> entry : _entrySet) {
      {
        final String key = entry.getKey();
        final Object value = entry.getValue();
        if ((value instanceof String)) {
          result.put(key, this.escapeString(((String)value)));
        } else {
          if ((value instanceof Map<?, ?>)) {
            result.put(key, this.cleanMap(((Map<String, Object>) value)));
          } else {
            if ((value instanceof List<?>)) {
              final ArrayList<Object> newList = new ArrayList<Object>();
              for (final Object item : ((List<?>)value)) {
                if ((item instanceof Map<?, ?>)) {
                  newList.add(this.cleanMap(((Map<String, Object>) item)));
                } else {
                  if ((item instanceof String)) {
                    newList.add(this.escapeString(((String)item)));
                  } else {
                    newList.add(item);
                  }
                }
              }
              result.put(key, newList);
            } else {
              result.put(key, value);
            }
          }
        }
      }
    }
    return result;
  }

  protected boolean isValidString(final String s) {
    return (((s != null) && (!s.trim().isEmpty())) && (s.trim() != "null"));
  }

  protected String getValidParameterKey(final ParameterValue p) {
    boolean _isValidString = this.isValidString(p.getName().toString());
    if (_isValidString) {
      return p.getName().toString().trim().replace(":", "");
    } else {
      boolean _isValidString_1 = this.isValidString(p.getOtherName());
      if (_isValidString_1) {
        return p.getOtherName().toString().trim().replace(":", "");
      }
    }
    return null;
  }

  protected Map<String, Object> configuration(final Configuration config) {
    final LinkedHashMap<String, Object> map = new LinkedHashMap<String, Object>();
    String _name = config.getName();
    boolean _tripleNotEquals = (_name != null);
    if (_tripleNotEquals) {
      map.put("name", config.getName().toString());
    }
    map.putAll(this.poolMap(config));
    map.putAll(this.resourcesMap(config));
    map.putAll(this.variablesMap(config));
    map.putAll(this.parametersMap(config));
    map.putAll(this.extendedParametersMap(config));
    return map;
  }

  protected Map<String, Object> poolMap(final Configuration config) {
    final LinkedHashMap<String, Object> map = new LinkedHashMap<String, Object>();
    if ((((config.getVmName() != null) || (config.getVmImage() != null)) || (config.getVmDemands() != null))) {
      final LinkedHashMap<String, Object> poolMap = new LinkedHashMap<String, Object>();
      String _vmName = config.getVmName();
      boolean _tripleNotEquals = (_vmName != null);
      if (_tripleNotEquals) {
        poolMap.put("name", config.getVmName().toString());
      }
      String _vmImage = config.getVmImage();
      boolean _tripleNotEquals_1 = (_vmImage != null);
      if (_tripleNotEquals_1) {
        poolMap.put("vmImage", config.getVmImage().toString());
      }
      String _vmDemands = config.getVmDemands();
      boolean _tripleNotEquals_2 = (_vmDemands != null);
      if (_tripleNotEquals_2) {
        poolMap.put("demands", config.getVmDemands().toString());
      }
      map.put("pool", poolMap);
    }
    return map;
  }

  protected Map<String, Object> resourcesMap(final Configuration config) {
    final LinkedHashMap<String, Object> map = new LinkedHashMap<String, Object>();
    if (((config.getResources() == null) || config.getResources().isEmpty())) {
      return map;
    }
    final LinkedHashMap<String, Object> resMap = new LinkedHashMap<String, Object>();
    EList<Resource> _resources = config.getResources();
    for (final Resource r : _resources) {
      if (((r.getResourceValues() != null) && (!r.getResourceValues().isEmpty()))) {
        final ArrayList<LinkedHashMap<String, Object>> vals = new ArrayList<LinkedHashMap<String, Object>>();
        EList<ParameterValue> _resourceValues = r.getResourceValues();
        for (final ParameterValue v : _resourceValues) {
          {
            final LinkedHashMap<String, Object> single = new LinkedHashMap<String, Object>();
            if (((v.getName() != null) && (v.getValue() != null))) {
              single.put(v.getName().toString().replace(":", ""), v.getValue().toString());
            }
            if (((v.getSubParameters() != null) && (!v.getSubParameters().isEmpty()))) {
              EList<ParameterValue> _subParameters = v.getSubParameters();
              for (final ParameterValue sp : _subParameters) {
                {
                  final String key = this.getValidParameterKey(sp);
                  if ((key != null)) {
                    String _value = sp.getValue();
                    String _string = null;
                    if (_value!=null) {
                      _string=_value.toString();
                    }
                    single.put(key, _string);
                  }
                }
              }
            }
            vals.add(single);
          }
        }
        resMap.put(r.getResourceName().replace(":", ""), vals);
      } else {
        String _replace = r.getResourceName().replace(":", "");
        ArrayList<String> _arrayList = new ArrayList<String>();
        resMap.put(_replace, _arrayList);
      }
    }
    map.put("resources", resMap);
    return map;
  }

  protected Map<String, Object> variablesMap(final Configuration config) {
    final LinkedHashMap<String, Object> map = new LinkedHashMap<String, Object>();
    if (((config.getPplVariables() == null) || config.getPplVariables().isEmpty())) {
      return map;
    }
    final ArrayList<Map<String, Object>> vars = new ArrayList<Map<String, Object>>();
    EList<Variable> _pplVariables = config.getPplVariables();
    for (final Variable v : _pplVariables) {
      {
        final LinkedHashMap<String, Object> varMap = new LinkedHashMap<String, Object>();
        if (((v.getVariableKey() != null) && (v.getVariableValue() != null))) {
          varMap.put("name", v.getVariableKey().toString());
          varMap.put("value", v.getVariableValue().toString());
        } else {
          String _name = v.getName();
          boolean _tripleNotEquals = (_name != null);
          if (_tripleNotEquals) {
            varMap.put("name", v.getName().toString());
            String _value = v.getValue();
            String _string = null;
            if (_value!=null) {
              _string=_value.toString();
            }
            varMap.put("value", _string);
          }
        }
        vars.add(varMap);
      }
    }
    map.put("variables", vars);
    return map;
  }

  protected Map<String, Object> parametersMap(final Configuration config) {
    final LinkedHashMap<String, Object> map = new LinkedHashMap<String, Object>();
    if (((config.getParameterValues() == null) || config.getParameterValues().isEmpty())) {
      return map;
    }
    final ArrayList<LinkedHashMap<String, Object>> params = new ArrayList<LinkedHashMap<String, Object>>();
    EList<ParameterValue> _parameterValues = config.getParameterValues();
    for (final ParameterValue p : _parameterValues) {
      params.add(this.createParamMap(p));
    }
    map.put("parameters", params);
    return map;
  }

  protected Map<String, Object> extendedParametersMap(final Configuration config) {
    final LinkedHashMap<String, Object> map = new LinkedHashMap<String, Object>();
    if ((((config.getExtendedParameters() == null) || config.getExtendedParameters().isEmpty()) || (config.getExtendOrInclude() == null))) {
      return map;
    }
    final LinkedHashMap<String, Object> extendMap = new LinkedHashMap<String, Object>();
    EList<ParameterValue> _extendedParameters = config.getExtendedParameters();
    for (final ParameterValue e : _extendedParameters) {
      {
        final String key = this.getValidParameterKey(e);
        boolean _equals = Objects.equals(key, "template");
        if (_equals) {
          String _value = e.getValue();
          String _string = null;
          if (_value!=null) {
            _string=_value.toString();
          }
          extendMap.put("template", _string);
        } else {
          boolean _equals_1 = Objects.equals(key, "parameters");
          if (_equals_1) {
            final LinkedHashMap<String, Object> paramMap = new LinkedHashMap<String, Object>();
            EList<ParameterValue> _subParameters = e.getSubParameters();
            for (final ParameterValue p : _subParameters) {
              {
                final String pKey = this.getValidParameterKey(p);
                if ((pKey != null)) {
                  if (((p.getSubParameters() != null) && (!p.getSubParameters().isEmpty()))) {
                    paramMap.put(pKey, this.buildParameterMap(p));
                  } else {
                    String _value_1 = p.getValue();
                    String _string_1 = null;
                    if (_value_1!=null) {
                      _string_1=_value_1.toString();
                    }
                    paramMap.put(pKey, _string_1);
                  }
                }
              }
            }
            extendMap.put("parameters", paramMap);
          }
        }
      }
    }
    map.put("extends", extendMap);
    return map;
  }

  protected LinkedHashMap<String, Object> createParamMap(final ParameterValue p) {
    final LinkedHashMap<String, Object> paramMap = new LinkedHashMap<String, Object>();
    String _xifexpression = null;
    boolean _isValidString = this.isValidString(p.getName().toString());
    if (_isValidString) {
      _xifexpression = p.getName().toString().replace(":", "");
    } else {
      String _xifexpression_1 = null;
      boolean _isValidString_1 = this.isValidString(p.getOtherName());
      if (_isValidString_1) {
        _xifexpression_1 = p.getOtherName().toString().replace(":", "");
      } else {
        _xifexpression_1 = null;
      }
      _xifexpression = _xifexpression_1;
    }
    final String key = _xifexpression;
    if ((key != null)) {
      paramMap.put("name", key);
      if (((p.getSubParameters() != null) && (!p.getSubParameters().isEmpty()))) {
        paramMap.put("type", "object");
        final LinkedHashMap<String, Object> defaultMap = new LinkedHashMap<String, Object>();
        EList<ParameterValue> _subParameters = p.getSubParameters();
        for (final ParameterValue sp : _subParameters) {
          {
            String _xifexpression_2 = null;
            boolean _isValidString_2 = this.isValidString(sp.getName().toString());
            if (_isValidString_2) {
              _xifexpression_2 = sp.getName().toString().replace(":", "");
            } else {
              String _xifexpression_3 = null;
              boolean _isValidString_3 = this.isValidString(sp.getOtherName());
              if (_isValidString_3) {
                _xifexpression_3 = sp.getOtherName().toString().replace(":", "");
              } else {
                _xifexpression_3 = null;
              }
              _xifexpression_2 = _xifexpression_3;
            }
            final String subKey = _xifexpression_2;
            if ((subKey != null)) {
              if (((sp.getSubParameters() != null) && (!sp.getSubParameters().isEmpty()))) {
                defaultMap.put(subKey, this.buildParameterMap(sp));
              } else {
                String _elvis = null;
                String _value = sp.getValue();
                String _string = null;
                if (_value!=null) {
                  _string=_value.toString();
                }
                if (_string != null) {
                  _elvis = _string;
                } else {
                  _elvis = "";
                }
                defaultMap.put(subKey, _elvis);
              }
            }
          }
        }
        paramMap.put("default", defaultMap);
      } else {
        String _value = p.getValue();
        boolean _tripleNotEquals = (_value != null);
        if (_tripleNotEquals) {
          paramMap.put("type", "string");
          paramMap.put("default", p.getValue().toString());
        } else {
          paramMap.put("type", "string");
          paramMap.put("default", "");
        }
      }
    }
    return paramMap;
  }

  protected LinkedHashMap<String, Object> buildParameterMap(final ParameterValue p) {
    final LinkedHashMap<String, Object> nestedMap = new LinkedHashMap<String, Object>();
    EList<ParameterValue> _subParameters = p.getSubParameters();
    for (final ParameterValue sp : _subParameters) {
      {
        String _xifexpression = null;
        boolean _isValidString = this.isValidString(sp.getName().toString());
        if (_isValidString) {
          _xifexpression = sp.getName().toString().replace(":", "");
        } else {
          String _xifexpression_1 = null;
          boolean _isValidString_1 = this.isValidString(sp.getOtherName());
          if (_isValidString_1) {
            _xifexpression_1 = sp.getOtherName().toString().replace(":", "");
          } else {
            _xifexpression_1 = null;
          }
          _xifexpression = _xifexpression_1;
        }
        final String subKey = _xifexpression;
        if ((subKey != null)) {
          if (((sp.getSubParameters() != null) && (!sp.getSubParameters().isEmpty()))) {
            nestedMap.put(subKey, this.buildParameterMap(sp));
          } else {
            String _elvis = null;
            String _value = sp.getValue();
            String _string = null;
            if (_value!=null) {
              _string=_value.toString();
            }
            if (_string != null) {
              _elvis = _string;
            } else {
              _elvis = "";
            }
            nestedMap.put(subKey, _elvis);
          }
        }
      }
    }
    return nestedMap;
  }

  protected LinkedHashMap<String, Object> events(final EList<Event> triggers) {
    final LinkedHashMap<String, Object> result = new LinkedHashMap<String, Object>();
    final ArrayList<String> pushInclude = CollectionLiterals.<String>newArrayList();
    final ArrayList<String> pushExclude = CollectionLiterals.<String>newArrayList();
    final ArrayList<String> prInclude = CollectionLiterals.<String>newArrayList();
    final ArrayList<String> prExclude = CollectionLiterals.<String>newArrayList();
    boolean hasPush = false;
    boolean hasPR = false;
    for (final Event t : triggers) {
      {
        String _elvis = null;
        PipelineEventKeyword _name = t.getName();
        String _string = null;
        if (_name!=null) {
          _string=_name.toString();
        }
        if (_string != null) {
          _elvis = _string;
        } else {
          _elvis = "";
        }
        final String name = this.escapeString(_elvis).replace(":", "").trim().toLowerCase();
        boolean _equals = Objects.equals(name, "push");
        if (_equals) {
          hasPush = true;
        }
        if ((Objects.equals(name, "pr") || Objects.equals(name, "pull_request"))) {
          hasPR = true;
        }
        EList<Branch> _includedBranches = t.getIncludedBranches();
        boolean _tripleNotEquals = (_includedBranches != null);
        if (_tripleNotEquals) {
          EList<Branch> _includedBranches_1 = t.getIncludedBranches();
          for (final Branch b : _includedBranches_1) {
            if ((Objects.equals(name, "pr") || Objects.equals(name, "pull_request"))) {
              prInclude.add(this.escapeString(b.getName()));
            } else {
              pushInclude.add(this.escapeString(b.getName()));
            }
          }
        }
        EList<Branch> _excludedBranches = t.getExcludedBranches();
        boolean _tripleNotEquals_1 = (_excludedBranches != null);
        if (_tripleNotEquals_1) {
          EList<Branch> _excludedBranches_1 = t.getExcludedBranches();
          for (final Branch b_1 : _excludedBranches_1) {
            if ((Objects.equals(name, "pr") || Objects.equals(name, "pull_request"))) {
              prExclude.add(this.escapeString(b_1.getName()));
            } else {
              pushExclude.add(this.escapeString(b_1.getName()));
            }
          }
        }
      }
    }
    if (((!pushInclude.isEmpty()) || (!pushExclude.isEmpty()))) {
      final LinkedHashMap<String, LinkedHashMap<String, ArrayList<String>>> triggerMap = CollectionLiterals.<String, LinkedHashMap<String, ArrayList<String>>>newLinkedHashMap();
      final LinkedHashMap<String, ArrayList<String>> branchesMap = CollectionLiterals.<String, ArrayList<String>>newLinkedHashMap();
      boolean _isEmpty = pushInclude.isEmpty();
      boolean _not = (!_isEmpty);
      if (_not) {
        branchesMap.put("include", pushInclude);
      }
      boolean _isEmpty_1 = pushExclude.isEmpty();
      boolean _not_1 = (!_isEmpty_1);
      if (_not_1) {
        branchesMap.put("exclude", pushExclude);
      }
      triggerMap.put("branches", branchesMap);
      result.put("trigger", triggerMap);
    } else {
      if (hasPush) {
        result.put("trigger", CollectionLiterals.<String>newArrayList("push"));
      }
    }
    if (((!prInclude.isEmpty()) || (!prExclude.isEmpty()))) {
      final LinkedHashMap<String, LinkedHashMap<String, ArrayList<String>>> prMap = CollectionLiterals.<String, LinkedHashMap<String, ArrayList<String>>>newLinkedHashMap();
      final LinkedHashMap<String, ArrayList<String>> branchesMap_1 = CollectionLiterals.<String, ArrayList<String>>newLinkedHashMap();
      boolean _isEmpty_2 = prInclude.isEmpty();
      boolean _not_2 = (!_isEmpty_2);
      if (_not_2) {
        branchesMap_1.put("include", prInclude);
      }
      boolean _isEmpty_3 = prExclude.isEmpty();
      boolean _not_3 = (!_isEmpty_3);
      if (_not_3) {
        branchesMap_1.put("exclude", prExclude);
      }
      prMap.put("branches", branchesMap_1);
      result.put("pr", prMap);
    } else {
      if (hasPR) {
        result.put("pr", CollectionLiterals.<String>newArrayList("pull_request"));
      }
    }
    return result;
  }

  protected List<Map<String, Object>> stages(final EList<Stage> stages) {
    final ArrayList<Map<String, Object>> stageList = new ArrayList<Map<String, Object>>();
    for (final Stage s : stages) {
      {
        final LinkedHashMap<String, Object> stageMap = new LinkedHashMap<String, Object>();
        String _name = s.getName();
        boolean _tripleNotEquals = (_name != null);
        if (_tripleNotEquals) {
          stageMap.put("stage", s.getName().toString());
        }
        String _displayName = s.getDisplayName();
        boolean _tripleNotEquals_1 = (_displayName != null);
        if (_tripleNotEquals_1) {
          stageMap.put("displayName", s.getDisplayName().toString());
        }
        String _conditionValue = s.getConditionValue();
        boolean _tripleNotEquals_2 = (_conditionValue != null);
        if (_tripleNotEquals_2) {
          stageMap.put("condition", s.getConditionValue().toString());
        }
        String _isSkippable = s.getIsSkippable();
        boolean _tripleNotEquals_3 = (_isSkippable != null);
        if (_tripleNotEquals_3) {
          stageMap.put("isSkippable", s.getIsSkippable().toString());
        }
        if (((((s.getPoolValue() != null) || (s.getVmName() != null)) || (s.getVmImage() != null)) || (s.getVmDemands() != null))) {
          final LinkedHashMap<String, Object> poolMap = new LinkedHashMap<String, Object>();
          String _poolValue = s.getPoolValue();
          boolean _tripleNotEquals_4 = (_poolValue != null);
          if (_tripleNotEquals_4) {
            poolMap.put("pool", s.getPoolValue().toString());
          } else {
            final LinkedHashMap<String, Object> innerPool = new LinkedHashMap<String, Object>();
            String _vmName = s.getVmName();
            boolean _tripleNotEquals_5 = (_vmName != null);
            if (_tripleNotEquals_5) {
              innerPool.put("name", s.getVmName().toString());
            }
            String _vmImage = s.getVmImage();
            boolean _tripleNotEquals_6 = (_vmImage != null);
            if (_tripleNotEquals_6) {
              innerPool.put("vmImage", s.getVmImage().toString());
            }
            String _vmDemands = s.getVmDemands();
            boolean _tripleNotEquals_7 = (_vmDemands != null);
            if (_tripleNotEquals_7) {
              innerPool.put("demands", s.getVmDemands().toString());
            }
            poolMap.put("pool", innerPool);
          }
          stageMap.putAll(poolMap);
        }
        if (((s.getStageVariables() != null) && (!s.getStageVariables().isEmpty()))) {
          final ArrayList<Map<String, Object>> vars = new ArrayList<Map<String, Object>>();
          EList<Variable> _stageVariables = s.getStageVariables();
          for (final Variable v : _stageVariables) {
            {
              final LinkedHashMap<String, Object> varMap = new LinkedHashMap<String, Object>();
              varMap.put("name", v.getName().toString());
              String _value = v.getValue();
              String _string = null;
              if (_value!=null) {
                _string=_value.toString();
              }
              varMap.put("value", _string);
              vars.add(varMap);
            }
          }
          stageMap.put("variables", vars);
        }
        if (((s.getJobs() != null) && (!s.getJobs().isEmpty()))) {
          stageMap.put("jobs", this.jobs(s.getJobs()));
        }
        stageList.add(stageMap);
      }
    }
    return stageList;
  }

  protected List<Map<String, Object>> jobs(final EList<Job> jobsList) {
    final ArrayList<Map<String, Object>> result = new ArrayList<Map<String, Object>>();
    for (final Job job : jobsList) {
      {
        final LinkedHashMap<String, Object> jobMap = new LinkedHashMap<String, Object>();
        String _name = job.getName();
        boolean _tripleNotEquals = (_name != null);
        if (_tripleNotEquals) {
          jobMap.put("job", job.getName().toString());
        }
        if (((job.getJobParameterValues() != null) && (!job.getJobParameterValues().isEmpty()))) {
          EList<ParameterValue> _jobParameterValues = job.getJobParameterValues();
          for (final ParameterValue p : _jobParameterValues) {
            boolean _equals = p.getName().toString().trim().equals("pool:");
            if (_equals) {
              if (((p.getSubParameters() != null) && (!p.getSubParameters().isEmpty()))) {
                final LinkedHashMap<String, Object> poolMap = new LinkedHashMap<String, Object>();
                EList<ParameterValue> _subParameters = p.getSubParameters();
                for (final ParameterValue sp : _subParameters) {
                  String _value = sp.getValue();
                  String _string = null;
                  if (_value!=null) {
                    _string=_value.toString();
                  }
                  poolMap.put(sp.getName().toString().replace(":", ""), this.escapeString(_string));
                }
                jobMap.put("pool", poolMap);
              } else {
                String _value_1 = p.getValue();
                boolean _tripleNotEquals_1 = (_value_1 != null);
                if (_tripleNotEquals_1) {
                  String _value_2 = p.getValue();
                  String _string_1 = null;
                  if (_value_2!=null) {
                    _string_1=_value_2.toString();
                  }
                  jobMap.put("pool", this.escapeString(_string_1));
                }
              }
            }
          }
        }
        if (((job.getReferences() != null) && (!job.getReferences().isEmpty()))) {
          final ArrayList<String> depList = new ArrayList<String>();
          EList<Job> _references = job.getReferences();
          for (final Job r : _references) {
            depList.add(r.getName().toString());
          }
          jobMap.put("dependsOn", depList);
        }
        if (((job.getSteps() != null) && (!job.getSteps().isEmpty()))) {
          jobMap.put("steps", this.steps(job.getSteps()));
        }
        result.add(jobMap);
      }
    }
    return result;
  }

  protected List<Map<String, Object>> steps(final EList<Step> stepsList) {
    final ArrayList<Map<String, Object>> result = new ArrayList<Map<String, Object>>();
    for (final Step step : stepsList) {
      {
        final Map<String, Object> map = this.serializeStep(step);
        boolean _isEmpty = map.isEmpty();
        boolean _not = (!_isEmpty);
        if (_not) {
          result.add(map);
        }
      }
    }
    return result;
  }

  protected String extractDisplayNameFromSteps(final EList<Step> subSteps) {
    for (final Step sub : subSteps) {
      if ((sub instanceof Action)) {
        final Action action = ((Action) sub);
        if (((action.getActionKeyword() != null) && Objects.equals(action.getActionKeyword().toString().trim(), "displayName:"))) {
          String _actionValue = action.getActionValue();
          boolean _tripleNotEquals = (_actionValue != null);
          if (_tripleNotEquals) {
            return action.getActionValue().toString().trim().replaceAll("^\"|\"$", "");
          }
        }
      }
    }
    return null;
  }

  protected Map<String, Object> serializeStep(final Step step) {
    final LinkedHashMap<String, Object> stepMap = new LinkedHashMap<String, Object>();
    if ((step instanceof Script)) {
      final Script script = ((Script) step);
      String _xifexpression = null;
      EList<Step> _subSteps = script.getSubSteps();
      boolean _tripleNotEquals = (_subSteps != null);
      if (_tripleNotEquals) {
        _xifexpression = this.extractDisplayNameFromSteps(script.getSubSteps());
      } else {
        _xifexpression = null;
      }
      final String dn = _xifexpression;
      String _elvis = null;
      String _command = script.getCommand();
      String _trim = null;
      if (_command!=null) {
        _trim=_command.trim();
      }
      if (_trim != null) {
        _elvis = _trim;
      } else {
        _elvis = "";
      }
      final String cmd = _elvis;
      String _name = script.getName();
      if (_name != null) {
        switch (_name) {
          case "task:":
            stepMap.put("task", cmd);
            if (((script.getSubSteps() != null) && (!script.getSubSteps().isEmpty()))) {
              final LinkedHashMap<String, Object> inputsMap = new LinkedHashMap<String, Object>();
              EList<Step> _subSteps_1 = script.getSubSteps();
              for (final Step sub : _subSteps_1) {
                if ((sub instanceof Action)) {
                  final Action action = ((Action) sub);
                  if (((action.getActionKeyword() != null) && Objects.equals(action.getActionKeyword().toString().trim(), "inputs:"))) {
                    EList<Step> _subSteps_2 = action.getSubSteps();
                    for (final Step inner : _subSteps_2) {
                      if ((inner instanceof Script)) {
                        String _elvis_1 = null;
                        String _command_1 = ((Script) inner).getCommand();
                        if (_command_1 != null) {
                          _elvis_1 = _command_1;
                        } else {
                          _elvis_1 = "";
                        }
                        String scriptCmd = _elvis_1;
                        scriptCmd = scriptCmd.replace("\\n", "\n");
                        scriptCmd = this.escapeString(scriptCmd);
                        inputsMap.put("script", scriptCmd);
                      }
                    }
                  }
                }
              }
              boolean _isEmpty = inputsMap.isEmpty();
              boolean _not = (!_isEmpty);
              if (_not) {
                stepMap.put("inputs", inputsMap);
              }
            }
            if ((dn != null)) {
              stepMap.put("displayName", dn);
            }
            break;
          case "bash:":
            stepMap.put("bash", cmd);
            if ((dn != null)) {
              stepMap.put("displayName", dn);
            }
            break;
          case "powershell:":
            stepMap.put("powershell", cmd);
            if ((dn != null)) {
              stepMap.put("displayName", dn);
            }
            break;
          case "pwsh:":
            stepMap.put("pwsh", cmd);
            if ((dn != null)) {
              stepMap.put("displayName", dn);
            }
            break;
          case "script:":
            stepMap.put("script", cmd);
            if ((dn != null)) {
              stepMap.put("displayName", dn);
            }
            break;
          case "checkout:":
            stepMap.put("checkout", cmd);
            break;
          case "publish:":
            stepMap.put("publish", cmd);
            if ((dn != null)) {
              stepMap.put("displayName", dn);
            }
            break;
          case "download:":
            stepMap.put("download", cmd);
            if ((dn != null)) {
              stepMap.put("displayName", dn);
            }
            break;
          case "getPackage:":
            stepMap.put("getPackage", cmd);
            if ((dn != null)) {
              stepMap.put("displayName", dn);
            }
            break;
          case "template:":
            stepMap.put("template", cmd);
            if ((dn != null)) {
              stepMap.put("displayName", dn);
            }
            break;
        }
      }
    } else {
      if ((step instanceof Action)) {
        final Action action_1 = ((Action) step);
        String _actionName = action_1.getActionName();
        boolean _tripleNotEquals_1 = (_actionName != null);
        if (_tripleNotEquals_1) {
          stepMap.put("name", action_1.getActionName());
        } else {
          PipelineKeyword _actionKeyword = action_1.getActionKeyword();
          boolean _tripleNotEquals_2 = (_actionKeyword != null);
          if (_tripleNotEquals_2) {
            PipelineKeyword _actionKeyword_1 = action_1.getActionKeyword();
            String _string = null;
            if (_actionKeyword_1!=null) {
              _string=_actionKeyword_1.toString();
            }
            String _actionValue = action_1.getActionValue();
            String _string_1 = null;
            if (_actionValue!=null) {
              _string_1=_actionValue.toString();
            }
            stepMap.put(_string, _string_1);
          } else {
            String _otherKeyword = action_1.getOtherKeyword();
            boolean _tripleNotEquals_3 = (_otherKeyword != null);
            if (_tripleNotEquals_3) {
              String _otherKeyword_1 = action_1.getOtherKeyword();
              String _string_2 = null;
              if (_otherKeyword_1!=null) {
                _string_2=_otherKeyword_1.toString();
              }
              String _actionValue_1 = action_1.getActionValue();
              String _string_3 = null;
              if (_actionValue_1!=null) {
                _string_3=_actionValue_1.toString();
              }
              stepMap.put(_string_2, _string_3);
            }
          }
        }
      }
    }
    return stepMap;
  }
}
