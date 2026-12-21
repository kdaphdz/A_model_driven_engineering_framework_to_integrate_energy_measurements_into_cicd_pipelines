package uclm.esi.alarcos.greenteam.pipeline.generator.bitbucket;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import org.eclipse.emf.common.util.EList;
import org.yaml.snakeyaml.DumperOptions;
import org.yaml.snakeyaml.Yaml;
import uclm.esi.alarcos.greenteam.pipeline.pipelineDSL.Branch;
import uclm.esi.alarcos.greenteam.pipeline.pipelineDSL.Event;
import uclm.esi.alarcos.greenteam.pipeline.pipelineDSL.Job;
import uclm.esi.alarcos.greenteam.pipeline.pipelineDSL.ParameterValue;
import uclm.esi.alarcos.greenteam.pipeline.pipelineDSL.Pipeline;
import uclm.esi.alarcos.greenteam.pipeline.pipelineDSL.PipelineEventKeyword;
import uclm.esi.alarcos.greenteam.pipeline.pipelineDSL.PipelineKeyword;
import uclm.esi.alarcos.greenteam.pipeline.pipelineDSL.Script;
import uclm.esi.alarcos.greenteam.pipeline.pipelineDSL.Step;

@SuppressWarnings("all")
public class BitbucketPipeline2Yaml {
  public String generateYaml(final Pipeline pipeline) {
    final LinkedHashMap<String, Object> map = new LinkedHashMap<String, Object>();
    final LinkedHashMap<String, Object> pipelinesMap = new LinkedHashMap<String, Object>();
    final LinkedHashMap<String, Object> branchesMap = new LinkedHashMap<String, Object>();
    EList<Event> _triggers = pipeline.getTriggers();
    for (final Event evt : _triggers) {
      PipelineEventKeyword _name = evt.getName();
      String _string = null;
      if (_name!=null) {
        _string=_name.toString();
      }
      String _trim = _string.trim();
      boolean _equals = Objects.equals(_trim, "bitbucket:");
      if (_equals) {
        EList<Branch> _includedBranches = evt.getIncludedBranches();
        for (final Branch b : _includedBranches) {
          {
            final ArrayList<Map<String, Object>> stepList = new ArrayList<Map<String, Object>>();
            EList<Job> _jobs = pipeline.getJobs();
            for (final Job job : _jobs) {
              stepList.add(this.jobToStep(job));
            }
            branchesMap.put(this.escapeString(b.getName().toString()), stepList);
          }
        }
      }
    }
    pipelinesMap.put("branches", branchesMap);
    map.put("pipelines", pipelinesMap);
    final DumperOptions options = new DumperOptions();
    options.setDefaultFlowStyle(DumperOptions.FlowStyle.BLOCK);
    options.setPrettyFlow(false);
    final Yaml yaml = new Yaml(options);
    return yaml.dump(this.cleanMap(map));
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

  protected Map<String, Object> branches(final EList<Event> triggers) {
    final LinkedHashMap<String, Object> branchMap = new LinkedHashMap<String, Object>();
    for (final Event evt : triggers) {
      PipelineEventKeyword _name = evt.getName();
      String _string = null;
      if (_name!=null) {
        _string=_name.toString();
      }
      String _trim = _string.trim();
      boolean _equals = Objects.equals(_trim, "bitbucket:");
      if (_equals) {
        EList<Branch> _includedBranches = evt.getIncludedBranches();
        for (final Branch b : _includedBranches) {
          String _escapeString = this.escapeString(b.getName().toString());
          ArrayList<Object> _arrayList = new ArrayList<Object>();
          branchMap.put(_escapeString, _arrayList);
        }
      }
    }
    return branchMap;
  }

  protected Map<String, Object> jobToStep(final Job job) {
    final LinkedHashMap<String, Object> stepWrapper = new LinkedHashMap<String, Object>();
    final LinkedHashMap<String, Object> stepMap = new LinkedHashMap<String, Object>();
    stepMap.put("name", job.getName().toString());
    if (((job.getJobParameterValues() != null) && (!job.getJobParameterValues().isEmpty()))) {
      EList<ParameterValue> _jobParameterValues = job.getJobParameterValues();
      for (final ParameterValue p : _jobParameterValues) {
        {
          PipelineKeyword _name = p.getName();
          String _string = null;
          if (_name!=null) {
            _string=_name.toString();
          }
          String _trim = null;
          if (_string!=null) {
            _trim=_string.trim();
          }
          String _replace = null;
          if (_trim!=null) {
            _replace=_trim.replace(":", "");
          }
          final String key = _replace;
          String _value = p.getValue();
          String _string_1 = null;
          if (_value!=null) {
            _string_1=_value.toString();
          }
          String _trim_1 = null;
          if (_string_1!=null) {
            _trim_1=_string_1.trim();
          }
          final String valueRaw = _trim_1;
          if (((key != null) && (valueRaw != null))) {
            boolean _equals = Objects.equals(key, "deployment");
            if (_equals) {
              stepMap.put("deployment", this.escapeString(valueRaw));
            } else {
              if ((Objects.equals(key, "services") || Objects.equals(key, "caches"))) {
                final ArrayList<String> list = new ArrayList<String>();
                String[] _split = valueRaw.split("-");
                for (final String v : _split) {
                  {
                    final String trimmed = v.trim();
                    boolean _isEmpty = trimmed.isEmpty();
                    boolean _not = (!_isEmpty);
                    if (_not) {
                      list.add(trimmed);
                    }
                  }
                }
                stepMap.put(key, list);
              } else {
                stepMap.put(key, this.escapeString(valueRaw));
              }
            }
          }
        }
      }
    }
    final ArrayList<String> stepsList = new ArrayList<String>();
    if (((job.getSteps() != null) && (!job.getSteps().isEmpty()))) {
      EList<Step> _steps = job.getSteps();
      for (final Step step : _steps) {
        if ((step instanceof Script)) {
          final Script script = ((Script) step);
          String _command = script.getCommand();
          String _string = null;
          if (_command!=null) {
            _string=_command.toString();
          }
          stepsList.add(this.escapeString(_string));
        }
      }
    }
    boolean _isEmpty = stepsList.isEmpty();
    boolean _not = (!_isEmpty);
    if (_not) {
      stepMap.put("script", stepsList);
    }
    stepWrapper.put("step", stepMap);
    return stepWrapper;
  }
}
