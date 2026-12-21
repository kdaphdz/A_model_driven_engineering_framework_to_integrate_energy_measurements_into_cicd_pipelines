package uclm.esi.alarcos.greenteam.pipeline.generator.github;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import org.eclipse.emf.common.util.EList;
import org.eclipse.xtext.xbase.lib.CollectionLiterals;
import org.eclipse.xtext.xbase.lib.Pair;
import org.yaml.snakeyaml.DumperOptions;
import org.yaml.snakeyaml.Yaml;
import uclm.esi.alarcos.greenteam.pipeline.pipelineDSL.Action;
import uclm.esi.alarcos.greenteam.pipeline.pipelineDSL.Activity;
import uclm.esi.alarcos.greenteam.pipeline.pipelineDSL.Branch;
import uclm.esi.alarcos.greenteam.pipeline.pipelineDSL.Configuration;
import uclm.esi.alarcos.greenteam.pipeline.pipelineDSL.Event;
import uclm.esi.alarcos.greenteam.pipeline.pipelineDSL.Job;
import uclm.esi.alarcos.greenteam.pipeline.pipelineDSL.ParameterValue;
import uclm.esi.alarcos.greenteam.pipeline.pipelineDSL.Pipeline;
import uclm.esi.alarcos.greenteam.pipeline.pipelineDSL.PipelineEventKeyword;
import uclm.esi.alarcos.greenteam.pipeline.pipelineDSL.PipelineKeyword;
import uclm.esi.alarcos.greenteam.pipeline.pipelineDSL.Script;
import uclm.esi.alarcos.greenteam.pipeline.pipelineDSL.Step;
import uclm.esi.alarcos.greenteam.pipeline.pipelineDSL.TriggerSchedule;
import uclm.esi.alarcos.greenteam.pipeline.pipelineDSL.Variable;

@SuppressWarnings("all")
public class GitHubPipeline2Yaml {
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
    if (((pipeline.getJobOrStageVar() != null) && pipeline.getJobOrStageVar().trim().equals("jobs:"))) {
      map.put("jobs", this.jobs(pipeline.getJobs()));
    }
    final Map<String, Object> cleaned = this.cleanMap(map);
    final DumperOptions options = new DumperOptions();
    options.setDefaultFlowStyle(DumperOptions.FlowStyle.BLOCK);
    options.setPrettyFlow(false);
    options.setDefaultScalarStyle(DumperOptions.ScalarStyle.PLAIN);
    options.setWidth(1000);
    final Yaml yaml = new Yaml(options);
    return yaml.dump(cleaned);
  }

  protected String escapeString(final String s) {
    if ((s == null)) {
      return null;
    }
    String trimmed = s.trim();
    if (((trimmed.startsWith("\"") && trimmed.endsWith("\"")) || (trimmed.startsWith("\'") && trimmed.endsWith("\'")))) {
      int _length = trimmed.length();
      int _minus = (_length - 1);
      trimmed = trimmed.substring(1, _minus);
    }
    trimmed = trimmed.replace("\\\"", "\"");
    trimmed = trimmed.replace("\\\'", "\'");
    return trimmed;
  }

  protected Map<String, Object> cleanMap(final Map<String, Object> input) {
    final LinkedHashMap<String, Object> result = new LinkedHashMap<String, Object>();
    Set<Map.Entry<String, Object>> _entrySet = input.entrySet();
    for (final Map.Entry<String, Object> entry : _entrySet) {
      {
        final String key = entry.getKey();
        final Object value = entry.getValue();
        if ((value instanceof String)) {
          String cleaned = this.escapeString(((String)value));
          cleaned = cleaned.replace("\\r\\n", "\n").replace("\\n", "\n").replace("\\r", "\n");
          result.put(key, cleaned);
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
                    String cleanedItem = this.escapeString(((String)item));
                    cleanedItem = cleanedItem.replace("\\r\\n", "\n").replace("\\n", "\n").replace("\\r", "\n");
                    newList.add(cleanedItem);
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
    if ((((p.getName() != null) && (!Objects.equals(p.getName().toString().trim(), ""))) && (!Objects.equals(p.getName().toString().trim(), "null")))) {
      return p.getName().toString().trim().replace(":", "");
    } else {
      if ((((p.getOtherName() != null) && (!Objects.equals(p.getOtherName().toString().trim(), ""))) && (!Objects.equals(p.getOtherName().toString().trim(), "null")))) {
        return p.getOtherName().toString().trim().replace(":", "");
      }
    }
    return null;
  }

  protected Map<String, Object> configuration(final Configuration config) {
    LinkedHashMap<String, Object> _xblockexpression = null;
    {
      final LinkedHashMap<String, Object> map = new LinkedHashMap<String, Object>();
      map.putAll(this.nameAndRunNameMap(config));
      map.putAll(this.defaultsMap(config));
      map.putAll(this.permissionsMap(config));
      map.putAll(this.concurrencyMap(config));
      map.putAll(this.variablesMap(config));
      map.putAll(this.parametersMap(config));
      map.putAll(this.extendedParametersMap(config));
      _xblockexpression = map;
    }
    return _xblockexpression;
  }

  protected Map<String, Object> nameAndRunNameMap(final Configuration config) {
    LinkedHashMap<String, Object> _xblockexpression = null;
    {
      final LinkedHashMap<String, Object> map = new LinkedHashMap<String, Object>();
      String _name = config.getName();
      boolean _tripleNotEquals = (_name != null);
      if (_tripleNotEquals) {
        map.put("name", config.getName().toString());
      }
      String _runName = config.getRunName();
      boolean _tripleNotEquals_1 = (_runName != null);
      if (_tripleNotEquals_1) {
        map.put("run-name", config.getRunName().toString());
      }
      _xblockexpression = map;
    }
    return _xblockexpression;
  }

  protected Map<String, Object> defaultsMap(final Configuration config) {
    LinkedHashMap<String, Object> _xblockexpression = null;
    {
      final LinkedHashMap<String, Object> map = new LinkedHashMap<String, Object>();
      if (((config.getDefaultShellValue() != null) || (config.getDefaultWDValue() != null))) {
        final LinkedHashMap<String, Object> defaults = new LinkedHashMap<String, Object>();
        String _defaultShellValue = config.getDefaultShellValue();
        boolean _tripleNotEquals = (_defaultShellValue != null);
        if (_tripleNotEquals) {
          defaults.put("shell", config.getDefaultShellValue().toString());
        }
        String _defaultWDValue = config.getDefaultWDValue();
        boolean _tripleNotEquals_1 = (_defaultWDValue != null);
        if (_tripleNotEquals_1) {
          defaults.put("working-directory", config.getDefaultWDValue().toString());
        }
        boolean _isEmpty = defaults.isEmpty();
        boolean _not = (!_isEmpty);
        if (_not) {
          Pair<String, LinkedHashMap<String, Object>> _mappedTo = Pair.<String, LinkedHashMap<String, Object>>of("run", defaults);
          map.put("defaults", Collections.<String, LinkedHashMap<String, Object>>unmodifiableMap(CollectionLiterals.<String, LinkedHashMap<String, Object>>newHashMap(_mappedTo)));
        }
      }
      _xblockexpression = map;
    }
    return _xblockexpression;
  }

  protected Map<String, Object> permissionsMap(final Configuration config) {
    LinkedHashMap<String, Object> _xblockexpression = null;
    {
      final LinkedHashMap<String, Object> map = new LinkedHashMap<String, Object>();
      String _allPermission = config.getAllPermission();
      boolean _tripleNotEquals = (_allPermission != null);
      if (_tripleNotEquals) {
        map.put("permissions", config.getAllPermission().toString());
      } else {
        if (((config.getIndPermissions() != null) && (!config.getIndPermissions().isEmpty()))) {
          final LinkedHashMap<String, Object> permMap = new LinkedHashMap<String, Object>();
          EList<String> _indPermissions = config.getIndPermissions();
          for (final String p : _indPermissions) {
            if (((p != null) && p.contains(":"))) {
              final String[] parts = p.split(":", 2);
              permMap.put((parts[0]).trim(), (parts[1]).trim());
            }
          }
          boolean _isEmpty = permMap.isEmpty();
          boolean _not = (!_isEmpty);
          if (_not) {
            map.put("permissions", permMap);
          }
        }
      }
      _xblockexpression = map;
    }
    return _xblockexpression;
  }

  protected Map<String, Object> concurrencyMap(final Configuration config) {
    LinkedHashMap<String, Object> _xblockexpression = null;
    {
      final LinkedHashMap<String, Object> map = new LinkedHashMap<String, Object>();
      if ((((config.getConcurrency() != null) || (config.getGroup() != null)) || (config.getCancelConcurrence() != null))) {
        String _concurrency = config.getConcurrency();
        boolean _tripleNotEquals = (_concurrency != null);
        if (_tripleNotEquals) {
          map.put("concurrency", config.getConcurrency());
        } else {
          final LinkedHashMap<String, Object> concMap = new LinkedHashMap<String, Object>();
          String _group = config.getGroup();
          boolean _tripleNotEquals_1 = (_group != null);
          if (_tripleNotEquals_1) {
            concMap.put("group", config.getGroup());
          }
          String _cancelConcurrence = config.getCancelConcurrence();
          boolean _tripleNotEquals_2 = (_cancelConcurrence != null);
          if (_tripleNotEquals_2) {
            concMap.put("cancel-in-progress", config.getCancelConcurrence());
          }
          boolean _isEmpty = concMap.isEmpty();
          boolean _not = (!_isEmpty);
          if (_not) {
            map.put("concurrency", concMap);
          }
        }
      }
      _xblockexpression = map;
    }
    return _xblockexpression;
  }

  protected Map<String, Object> variablesMap(final Configuration config) {
    LinkedHashMap<String, Object> _xblockexpression = null;
    {
      final LinkedHashMap<String, Object> map = new LinkedHashMap<String, Object>();
      if (((config.getPplVariables() == null) || config.getPplVariables().isEmpty())) {
        return map;
      }
      final LinkedHashMap<String, Object> envMap = new LinkedHashMap<String, Object>();
      EList<Variable> _pplVariables = config.getPplVariables();
      for (final Variable v : _pplVariables) {
        {
          String _xifexpression = null;
          String _variableKey = v.getVariableKey();
          boolean _tripleNotEquals = (_variableKey != null);
          if (_tripleNotEquals) {
            _xifexpression = v.getVariableKey().toString();
          } else {
            String _xifexpression_1 = null;
            String _name = v.getName();
            boolean _tripleNotEquals_1 = (_name != null);
            if (_tripleNotEquals_1) {
              _xifexpression_1 = v.getName().toString();
            } else {
              _xifexpression_1 = null;
            }
            _xifexpression = _xifexpression_1;
          }
          final String key = _xifexpression;
          if ((key != null)) {
            String _elvis = null;
            String _elvis_1 = null;
            String _value = v.getValue();
            String _string = null;
            if (_value!=null) {
              _string=_value.toString();
            }
            if (_string != null) {
              _elvis_1 = _string;
            } else {
              String _variableValue = v.getVariableValue();
              String _string_1 = null;
              if (_variableValue!=null) {
                _string_1=_variableValue.toString();
              }
              _elvis_1 = _string_1;
            }
            if (_elvis_1 != null) {
              _elvis = _elvis_1;
            } else {
              _elvis = "";
            }
            envMap.put(key, _elvis);
          }
        }
      }
      boolean _isEmpty = envMap.isEmpty();
      boolean _not = (!_isEmpty);
      if (_not) {
        map.put("env", envMap);
      }
      _xblockexpression = map;
    }
    return _xblockexpression;
  }

  protected Map<String, Object> parametersMap(final Configuration config) {
    LinkedHashMap<String, Object> _xblockexpression = null;
    {
      final LinkedHashMap<String, Object> map = new LinkedHashMap<String, Object>();
      if (((config.getParameterValues() == null) || config.getParameterValues().isEmpty())) {
        return map;
      }
      final LinkedHashMap<String, Object> inputsMap = new LinkedHashMap<String, Object>();
      EList<ParameterValue> _parameterValues = config.getParameterValues();
      for (final ParameterValue p : _parameterValues) {
        {
          final String key = this.getValidParameterKey(p);
          if ((key != null)) {
            String _elvis = null;
            String _value = p.getValue();
            String _string = null;
            if (_value!=null) {
              _string=_value.toString();
            }
            if (_string != null) {
              _elvis = _string;
            } else {
              _elvis = "";
            }
            inputsMap.put(key, _elvis);
          }
        }
      }
      boolean _isEmpty = inputsMap.isEmpty();
      boolean _not = (!_isEmpty);
      if (_not) {
        map.put("inputs", inputsMap);
      }
      _xblockexpression = map;
    }
    return _xblockexpression;
  }

  protected Map<String, Object> extendedParametersMap(final Configuration config) {
    LinkedHashMap<String, Object> _xblockexpression = null;
    {
      final LinkedHashMap<String, Object> map = new LinkedHashMap<String, Object>();
      if (((config.getExtendedParameters() == null) || config.getExtendedParameters().isEmpty())) {
        return map;
      }
      EList<ParameterValue> _extendedParameters = config.getExtendedParameters();
      for (final ParameterValue e : _extendedParameters) {
        {
          final String key = this.getValidParameterKey(e);
          if ((Objects.equals(key, "template") && (e.getValue() != null))) {
            map.put("uses", e.getValue().toString());
          } else {
            if (((Objects.equals(key, "parameters") && (e.getSubParameters() != null)) && (!e.getSubParameters().isEmpty()))) {
              final LinkedHashMap<String, Object> inputsMap = new LinkedHashMap<String, Object>();
              EList<ParameterValue> _subParameters = e.getSubParameters();
              for (final ParameterValue p : _subParameters) {
                {
                  final String pKey = this.getValidParameterKey(p);
                  if ((pKey != null)) {
                    String _elvis = null;
                    String _value = p.getValue();
                    String _string = null;
                    if (_value!=null) {
                      _string=_value.toString();
                    }
                    if (_string != null) {
                      _elvis = _string;
                    } else {
                      _elvis = "";
                    }
                    inputsMap.put(pKey, _elvis);
                  }
                }
              }
              boolean _isEmpty = inputsMap.isEmpty();
              boolean _not = (!_isEmpty);
              if (_not) {
                map.put("with", inputsMap);
              }
            }
          }
        }
      }
      _xblockexpression = map;
    }
    return _xblockexpression;
  }

  protected LinkedHashMap<String, Object> events(final EList<Event> triggers) {
    LinkedHashMap<String, Object> _xblockexpression = null;
    {
      final LinkedHashMap<String, Object> result = new LinkedHashMap<String, Object>();
      final LinkedHashMap<String, Object> onMap = new LinkedHashMap<String, Object>();
      for (final Event t : triggers) {
        {
          if (((t.getName() == PipelineEventKeyword.PPL_EVT_PUSH) || (t.getName() == PipelineEventKeyword.PPL_EVT_PULL_REQUEST))) {
            Object _get = onMap.get(t.getName().toString());
            LinkedHashMap<String, Object> eventMap = ((LinkedHashMap<String, Object>) _get);
            if ((eventMap == null)) {
              LinkedHashMap<String, Object> _linkedHashMap = new LinkedHashMap<String, Object>();
              eventMap = _linkedHashMap;
              final String cleanName = t.getName().toString().trim().replace(":", "");
              onMap.put(cleanName, eventMap);
            }
            if (((t.getIncludedBranches() != null) && (!t.getIncludedBranches().isEmpty()))) {
              final ArrayList<String> includeList = new ArrayList<String>();
              EList<Branch> _includedBranches = t.getIncludedBranches();
              for (final Branch b : _includedBranches) {
                includeList.add(b.getName().toString());
              }
              eventMap.put("branches", includeList);
            }
            if (((t.getExcludedBranches() != null) && (!t.getExcludedBranches().isEmpty()))) {
              final ArrayList<String> excludeList = new ArrayList<String>();
              EList<Branch> _excludedBranches = t.getExcludedBranches();
              for (final Branch b_1 : _excludedBranches) {
                excludeList.add(b_1.getName().toString());
              }
              eventMap.put("branches-ignore", excludeList);
            }
            if (((t.getIncludedPaths() != null) && (!t.getIncludedPaths().isEmpty()))) {
              eventMap.put("paths", t.getIncludedPaths());
            }
            if (((t.getExcludedPaths() != null) && (!t.getExcludedPaths().isEmpty()))) {
              eventMap.put("paths-ignore", t.getExcludedPaths());
            }
            if (((t.getIncludedTags() != null) && (!t.getIncludedTags().isEmpty()))) {
              eventMap.put("tags", t.getIncludedTags());
            }
            if (((t.getExcludedTags() != null) && (!t.getExcludedTags().isEmpty()))) {
              eventMap.put("tags-ignore", t.getExcludedTags());
            }
          }
          if (((t.getScheduleNameKW() != null) && (t.getTriggerSchedules() != null))) {
            final ArrayList<LinkedHashMap<String, Object>> schedulesList = new ArrayList<LinkedHashMap<String, Object>>();
            EList<TriggerSchedule> _triggerSchedules = t.getTriggerSchedules();
            for (final TriggerSchedule s : _triggerSchedules) {
              {
                final LinkedHashMap<String, Object> scheduleMap = new LinkedHashMap<String, Object>();
                String _cronValue = s.getCronValue();
                boolean _tripleNotEquals = (_cronValue != null);
                if (_tripleNotEquals) {
                  scheduleMap.put("cron", s.getCronValue().toString());
                }
                schedulesList.add(scheduleMap);
              }
            }
            onMap.put("schedule", schedulesList);
          }
          String _workflowTypeKW = t.getWorkflowTypeKW();
          boolean _tripleNotEquals = (_workflowTypeKW != null);
          if (_tripleNotEquals) {
            final LinkedHashMap<String, Object> wfMap = new LinkedHashMap<String, Object>();
            if (((t.getWorkFlowActivities() != null) && (!t.getWorkFlowActivities().isEmpty()))) {
              EList<Activity> _workFlowActivities = t.getWorkFlowActivities();
              for (final Activity act : _workFlowActivities) {
                if (((act.getName() != null) && (act.getName().toString() == "inputs:"))) {
                  final LinkedHashMap<String, Object> inputsMap = new LinkedHashMap<String, Object>();
                  EList<ParameterValue> _activities = act.getActivities();
                  for (final ParameterValue p : _activities) {
                    {
                      final String key = this.getValidParameterKey(p);
                      if ((key != null)) {
                        String _elvis = null;
                        String _value = p.getValue();
                        String _string = null;
                        if (_value!=null) {
                          _string=_value.toString();
                        }
                        if (_string != null) {
                          _elvis = _string;
                        } else {
                          _elvis = "";
                        }
                        inputsMap.put(key, _elvis);
                      }
                    }
                  }
                  boolean _isEmpty = inputsMap.isEmpty();
                  boolean _not = (!_isEmpty);
                  if (_not) {
                    wfMap.put("inputs", inputsMap);
                  }
                }
              }
            }
            onMap.put(t.getWorkflowTypeKW().toString().replace(":", ""), wfMap);
          }
        }
      }
      boolean _isEmpty = onMap.isEmpty();
      boolean _not = (!_isEmpty);
      if (_not) {
        result.put("on", onMap);
      }
      _xblockexpression = result;
    }
    return _xblockexpression;
  }

  protected Map<String, Object> jobs(final EList<Job> jobsList) {
    final LinkedHashMap<String, Object> jobsMap = new LinkedHashMap<String, Object>();
    for (final Job j : jobsList) {
      {
        final LinkedHashMap<String, Object> jobContent = new LinkedHashMap<String, Object>();
        EList<ParameterValue> _jobParameterValues = j.getJobParameterValues();
        boolean _tripleNotEquals = (_jobParameterValues != null);
        if (_tripleNotEquals) {
          EList<ParameterValue> _jobParameterValues_1 = j.getJobParameterValues();
          for (final ParameterValue pv : _jobParameterValues_1) {
            if ((this.isValidString(pv.getName().toString()) && this.isValidString(pv.getValue()))) {
              jobContent.put(pv.getName().toString().replace(":", ""), pv.getValue());
            }
          }
        }
        if (((this.isValidString(j.getDependKW()) && (j.getReferences() != null)) && (!j.getReferences().isEmpty()))) {
          int _size = j.getReferences().size();
          boolean _tripleEquals = (_size == 1);
          if (_tripleEquals) {
            jobContent.put(j.getDependKW().replace(":", ""), j.getReferences().get(0).getName());
          } else {
            final ArrayList<String> refs = new ArrayList<String>();
            EList<Job> _references = j.getReferences();
            for (final Job ref : _references) {
              refs.add(ref.getName());
            }
            jobContent.put(j.getDependKW().replace(":", ""), refs);
          }
        }
        if (((j.getSteps() != null) && (!j.getSteps().isEmpty()))) {
          final ArrayList<Map<String, Object>> stepsList = new ArrayList<Map<String, Object>>();
          EList<Step> _steps = j.getSteps();
          for (final Step s : _steps) {
            {
              final List<Map<String, Object>> stepMaps = this.serializeStep(s);
              stepsList.addAll(stepMaps);
            }
          }
          boolean _isEmpty = stepsList.isEmpty();
          boolean _not = (!_isEmpty);
          if (_not) {
            jobContent.put("steps", stepsList);
          }
        }
        boolean _isEmpty_1 = jobContent.isEmpty();
        boolean _not_1 = (!_isEmpty_1);
        if (_not_1) {
          jobsMap.put(j.getName(), jobContent);
        }
      }
    }
    return jobsMap;
  }

  protected List<Map<String, Object>> steps(final EList<Step> stepsList) {
    ArrayList<Map<String, Object>> _xblockexpression = null;
    {
      final ArrayList<Map<String, Object>> result = new ArrayList<Map<String, Object>>();
      for (final Step s : stepsList) {
        {
          final List<Map<String, Object>> stepMaps = this.serializeStep(s);
          result.addAll(stepMaps);
        }
      }
      _xblockexpression = result;
    }
    return _xblockexpression;
  }

  protected List<Map<String, Object>> serializeStep(final Step s) {
    ArrayList<Map<String, Object>> _xblockexpression = null;
    {
      final ArrayList<Map<String, Object>> stepsList = new ArrayList<Map<String, Object>>();
      if ((s instanceof Action)) {
        final Map<String, Object> actionStep = this.serializeAction(((Action) s));
        boolean _isEmpty = actionStep.isEmpty();
        boolean _not = (!_isEmpty);
        if (_not) {
          stepsList.add(actionStep);
        }
      } else {
        if ((s instanceof Script)) {
          final Map<String, Object> scriptStep = this.serializeScript(((Script) s));
          boolean _isEmpty_1 = scriptStep.isEmpty();
          boolean _not_1 = (!_isEmpty_1);
          if (_not_1) {
            stepsList.add(scriptStep);
          }
        }
      }
      _xblockexpression = stepsList;
    }
    return _xblockexpression;
  }

  protected Map<String, Object> serializeAction(final Action a) {
    LinkedHashMap<String, Object> _xblockexpression = null;
    {
      final LinkedHashMap<String, Object> stepMap = new LinkedHashMap<String, Object>();
      boolean _isValidString = this.isValidString(a.getActionName());
      if (_isValidString) {
        stepMap.put("name", a.getActionName());
      }
      boolean _and = false;
      PipelineKeyword _actionKeyword = a.getActionKeyword();
      String _string = null;
      if (_actionKeyword!=null) {
        _string=_actionKeyword.toString();
      }
      boolean _isValidString_1 = this.isValidString(_string);
      if (!_isValidString_1) {
        _and = false;
      } else {
        boolean _isValidString_2 = this.isValidString(a.getActionValue());
        _and = _isValidString_2;
      }
      if (_and) {
        final String key = a.getActionKeyword().toString().replace(":", "");
        stepMap.put(key, a.getActionValue());
      }
      if (((a.getSubSteps() != null) && (!a.getSubSteps().isEmpty()))) {
        EList<Step> _subSteps = a.getSubSteps();
        for (final Step sub : _subSteps) {
          if ((sub instanceof Action)) {
            final Action subA = ((Action) sub);
            PipelineKeyword _actionKeyword_1 = subA.getActionKeyword();
            String _string_1 = null;
            if (_actionKeyword_1!=null) {
              _string_1=_actionKeyword_1.toString();
            }
            boolean _isValidString_3 = this.isValidString(_string_1);
            if (_isValidString_3) {
              final String key_1 = subA.getActionKeyword().toString().replace(":", "");
              boolean _notEquals = (!Objects.equals(key_1, "with"));
              if (_notEquals) {
                boolean _containsKey = stepMap.containsKey(key_1);
                boolean _not = (!_containsKey);
                if (_not) {
                  stepMap.put(key_1, subA.getActionValue());
                }
              } else {
                if (((subA.getSubSteps() != null) && (!subA.getSubSteps().isEmpty()))) {
                  final LinkedHashMap<String, Object> withMap = new LinkedHashMap<String, Object>();
                  EList<Step> _subSteps_1 = subA.getSubSteps();
                  for (final Step w : _subSteps_1) {
                    if ((w instanceof Action)) {
                      final Action wa = ((Action) w);
                      if (((wa.getOtherKeyword() != null) && this.isValidString(wa.getActionValue()))) {
                        withMap.put(wa.getOtherKeyword().replace(":", ""), wa.getActionValue());
                      }
                    }
                  }
                  stepMap.put("with", withMap);
                }
              }
            }
          } else {
            if ((sub instanceof Script)) {
              final List<Map<String, Object>> nestedSteps = this.serializeStep(sub);
              for (final Map<String, Object> ns : nestedSteps) {
                Set<Map.Entry<String, Object>> _entrySet = ns.entrySet();
                for (final Map.Entry<String, Object> entry : _entrySet) {
                  boolean _containsKey_1 = stepMap.containsKey(entry.getKey());
                  boolean _not_1 = (!_containsKey_1);
                  if (_not_1) {
                    stepMap.put(entry.getKey(), entry.getValue());
                  }
                }
              }
            }
          }
        }
      }
      _xblockexpression = stepMap;
    }
    return _xblockexpression;
  }

  protected Map<String, Object> serializeScript(final Script sc) {
    LinkedHashMap<String, Object> _xblockexpression = null;
    {
      final LinkedHashMap<String, Object> stepMap = new LinkedHashMap<String, Object>();
      if ((this.isValidString(sc.getName()) && this.isValidString(sc.getCommand()))) {
        final String key = sc.getName().trim().replace(":", "");
        String cleanedCommand = this.escapeString(sc.getCommand());
        boolean _contains = cleanedCommand.contains("\\n");
        if (_contains) {
          cleanedCommand = cleanedCommand.replace("\\n", "\n");
        }
        stepMap.put(key, cleanedCommand);
      }
      if (((sc.getSubSteps() != null) && (!sc.getSubSteps().isEmpty()))) {
        final ArrayList<Map<String, Object>> nestedSteps = new ArrayList<Map<String, Object>>();
        EList<Step> _subSteps = sc.getSubSteps();
        for (final Step sub : _subSteps) {
          nestedSteps.addAll(this.serializeStep(sub));
        }
        boolean _isEmpty = nestedSteps.isEmpty();
        boolean _not = (!_isEmpty);
        if (_not) {
          stepMap.put("steps", nestedSteps);
        }
      }
      _xblockexpression = stepMap;
    }
    return _xblockexpression;
  }
}
