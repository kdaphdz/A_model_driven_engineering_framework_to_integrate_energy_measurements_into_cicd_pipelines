package uclm.esi.alarcos.greenteam.pipeline.generator.gitlab;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.eclipse.emf.common.util.EList;
import org.eclipse.xtext.xbase.lib.CollectionLiterals;
import org.eclipse.xtext.xbase.lib.Functions.Function1;
import org.eclipse.xtext.xbase.lib.ListExtensions;
import org.eclipse.xtext.xbase.lib.Pair;
import org.yaml.snakeyaml.DumperOptions;
import org.yaml.snakeyaml.Yaml;
import uclm.esi.alarcos.greenteam.pipeline.pipelineDSL.Action;
import uclm.esi.alarcos.greenteam.pipeline.pipelineDSL.Configuration;
import uclm.esi.alarcos.greenteam.pipeline.pipelineDSL.Job;
import uclm.esi.alarcos.greenteam.pipeline.pipelineDSL.ParameterValue;
import uclm.esi.alarcos.greenteam.pipeline.pipelineDSL.Pipeline;
import uclm.esi.alarcos.greenteam.pipeline.pipelineDSL.PipelineKeyword;
import uclm.esi.alarcos.greenteam.pipeline.pipelineDSL.Script;
import uclm.esi.alarcos.greenteam.pipeline.pipelineDSL.Stage;
import uclm.esi.alarcos.greenteam.pipeline.pipelineDSL.Step;
import uclm.esi.alarcos.greenteam.pipeline.pipelineDSL.Variable;

@SuppressWarnings("all")
public class GitLabPipeline2Yaml {
  public String generateYaml(final Pipeline pipeline) {
    final LinkedHashMap<String, Object> map = new LinkedHashMap<String, Object>();
    Configuration _pipelineConfiguration = pipeline.getPipelineConfiguration();
    boolean _tripleNotEquals = (_pipelineConfiguration != null);
    if (_tripleNotEquals) {
      final Map<String, Object> configMap = this.configuration(pipeline.getPipelineConfiguration());
      map.putAll(configMap);
    }
    if (((pipeline.getJobOrStageVar() != null) && pipeline.getJobOrStageVar().trim().equals("stages:"))) {
      map.put("stages", this.stages(pipeline.getStages()));
      map.putAll(this.jobs(pipeline.getStages()));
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

  protected boolean isValidString(final String s) {
    return (((s != null) && (!s.trim().isEmpty())) && (s.trim() != "null"));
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
    map.putAll(this.variablesMap(config));
    map.putAll(this.extendedParametersMap(config));
    return map;
  }

  protected Map<String, Object> variablesMap(final Configuration config) {
    final LinkedHashMap<String, Object> map = new LinkedHashMap<String, Object>();
    if (((config.getPplVariables() == null) || config.getPplVariables().isEmpty())) {
      return map;
    }
    final LinkedHashMap<String, String> vars = new LinkedHashMap<String, String>();
    EList<Variable> _pplVariables = config.getPplVariables();
    for (final Variable v : _pplVariables) {
      vars.put(v.getVariableKey().toString(), this.escapeString(v.getVariableValue().toString()));
    }
    map.put("variables", vars);
    return map;
  }

  protected Map<String, Object> extendedParametersMap(final Configuration config) {
    final LinkedHashMap<String, Object> map = new LinkedHashMap<String, Object>();
    if ((((config.getExtendedParameters() == null) || config.getExtendedParameters().isEmpty()) || (config.getExtendOrInclude() == null))) {
      return map;
    }
    final ArrayList<Map<String, String>> includeList = new ArrayList<Map<String, String>>();
    EList<ParameterValue> _extendedParameters = config.getExtendedParameters();
    for (final ParameterValue f : _extendedParameters) {
      {
        Object _xifexpression = null;
        boolean _isValidString = this.isValidString(f.getName().toString());
        if (_isValidString) {
          _xifexpression = f.getName();
        } else {
          _xifexpression = f.getOtherName();
        }
        final Object key = ((Object)_xifexpression);
        if ((this.isValidString(key.toString()) && this.isValidString(f.getValue()))) {
          final LinkedHashMap<String, String> incl = new LinkedHashMap<String, String>();
          incl.put(key.toString(), this.escapeString(f.getValue().toString()));
          includeList.add(incl);
        }
      }
    }
    map.put("include", includeList);
    return map;
  }

  protected List<String> stages(final EList<Stage> stages) {
    if (((stages == null) || stages.isEmpty())) {
      return new ArrayList<String>();
    }
    final Function1<Stage, String> _function = (Stage it) -> {
      return it.getName().toString();
    };
    return ListExtensions.<Stage, String>map(stages, _function);
  }

  protected Map<String, Object> jobs(final EList<Stage> stages) {
    final LinkedHashMap<String, Object> jobsMap = new LinkedHashMap<String, Object>();
    if ((stages == null)) {
      return jobsMap;
    }
    for (final Stage stage : stages) {
      EList<Job> _jobs = stage.getJobs();
      boolean _tripleNotEquals = (_jobs != null);
      if (_tripleNotEquals) {
        EList<Job> _jobs_1 = stage.getJobs();
        for (final Job job : _jobs_1) {
          jobsMap.put(job.getName().toString(), this.buildJobMap(stage, job));
        }
      }
    }
    return jobsMap;
  }

  protected LinkedHashMap<String, Object> buildJobMap(final Stage stage, final Job job) {
    final LinkedHashMap<String, Object> jobMap = new LinkedHashMap<String, Object>();
    jobMap.put("stage", stage.getName().toString());
    if (((job.getSteps() != null) && (!job.getSteps().isEmpty()))) {
      final Function1<Step, String> _function = (Step it) -> {
        return this.escapeString(this.serializeStep(it));
      };
      final List<String> scripts = ListExtensions.<Step, String>map(job.getSteps(), _function);
      jobMap.put("script", scripts);
    }
    if (((job.getJobParameterValues() != null) && (!job.getJobParameterValues().isEmpty()))) {
      EList<ParameterValue> _jobParameterValues = job.getJobParameterValues();
      for (final ParameterValue pv : _jobParameterValues) {
        {
          this.handleRules(jobMap, pv);
          this.handleOnly(jobMap, pv);
        }
      }
    }
    return jobMap;
  }

  protected void handleRules(final LinkedHashMap<String, Object> jobMap, final ParameterValue pv) {
    PipelineKeyword _name = pv.getName();
    String _string = null;
    if (_name!=null) {
      _string=_name.toString();
    }
    String _trim = null;
    if (_string!=null) {
      _trim=_string.trim();
    }
    boolean _equals = "rules:".equals(_trim);
    if (_equals) {
      final ArrayList<LinkedHashMap<String, String>> rulesList = new ArrayList<LinkedHashMap<String, String>>();
      EList<ParameterValue> _subParameters = pv.getSubParameters();
      for (final ParameterValue sub : _subParameters) {
        PipelineKeyword _name_1 = sub.getName();
        String _string_1 = null;
        if (_name_1!=null) {
          _string_1=_name_1.toString();
        }
        String _trim_1 = null;
        if (_string_1!=null) {
          _trim_1=_string_1.trim();
        }
        boolean _equals_1 = "if:".equals(_trim_1);
        if (_equals_1) {
          final LinkedHashMap<String, String> rule = new LinkedHashMap<String, String>();
          String _elvis = null;
          String _value = sub.getValue();
          String _string_2 = null;
          if (_value!=null) {
            _string_2=_value.toString();
          }
          if (_string_2 != null) {
            _elvis = _string_2;
          } else {
            _elvis = "";
          }
          rule.put("if", this.escapeString(_elvis));
          rulesList.add(rule);
        }
      }
      boolean _isEmpty = rulesList.isEmpty();
      boolean _not = (!_isEmpty);
      if (_not) {
        jobMap.put("rules", rulesList);
      }
    }
  }

  protected void handleOnly(final LinkedHashMap<String, Object> jobMap, final ParameterValue pv) {
    PipelineKeyword _name = pv.getName();
    String _string = null;
    if (_name!=null) {
      _string=_name.toString();
    }
    String _trim = null;
    if (_string!=null) {
      _trim=_string.trim();
    }
    boolean _equals = "only:".equals(_trim);
    if (_equals) {
      final ArrayList<String> refs = new ArrayList<String>();
      EList<ParameterValue> _subParameters = pv.getSubParameters();
      for (final ParameterValue sub : _subParameters) {
        boolean _equals_1 = "refs".equals(sub.getOtherName());
        if (_equals_1) {
          refs.add(sub.getValue().toString().trim().replace("\"", ""));
        }
      }
      boolean _isEmpty = refs.isEmpty();
      boolean _not = (!_isEmpty);
      if (_not) {
        Pair<String, ArrayList<String>> _mappedTo = Pair.<String, ArrayList<String>>of("refs", refs);
        jobMap.put("only", Collections.<String, ArrayList<String>>unmodifiableMap(CollectionLiterals.<String, ArrayList<String>>newHashMap(_mappedTo)));
      }
    }
  }

  protected String serializeStep(final Step step) {
    if ((step instanceof Script)) {
      String _elvis = null;
      String _command = ((Script) step).getCommand();
      String _string = null;
      if (_command!=null) {
        _string=_command.toString();
      }
      if (_string != null) {
        _elvis = _string;
      } else {
        _elvis = "";
      }
      return _elvis;
    }
    if ((step instanceof Action)) {
      String _elvis_1 = null;
      String _actionValue = ((Action) step).getActionValue();
      String _string_1 = null;
      if (_actionValue!=null) {
        _string_1=_actionValue.toString();
      }
      if (_string_1 != null) {
        _elvis_1 = _string_1;
      } else {
        _elvis_1 = "";
      }
      return _elvis_1;
    }
    return "";
  }
}
