# commitextractor

Tool that replays real commits from source repositories into a target GitHub repository where a self-hosted runner is configured.

For each commit it injects a workflow that calls `runner-config` to measure energy consumption, copies the repository files into the target repo and pushes a new commit. This makes every original commit run again on the instrumented runner.

## How it works

```text
source repo ──checkout commit──►  copy files + inject workflow
                                      │
                                      ▼
                              target repo <name>_commitrextractor
                                      │  push
                                      ▼
                              self-hosted runner → wattsure
```

The script asks for confirmation (`y/n`) before committing and pushing each commit, and appends a line to `extracted_commits.log` with the branch, commit hash, date and whether it was pushed or skipped.

## Usage

```bash
python commitrextractor.py --org <github-org> --token <github-token>
```

To clean up afterwards, delete the generated repositories and local clones/logs:

```bash
python remover.py --org <github-org> --token <github-token>
```

`remover.py` deletes every repository in the organization whose name contains `_commitrextractor`, plus the `local_repo_*` / `remote_repo_*` folders and `extracted_commits.log`.

## Input layout

Each project has its own folder with:

| File | Purpose |
| --- | --- |
| `repo_url.txt` | URL of the source repository to clone. |
| `commits.txt` | Number of most recent commits to replay. |
| `workflow_file.txt` | Name of the workflow file to generate. |
| `<workflow>.yml` | Workflow template. `${{TOKEN}}` is replaced with the token passed on the command line. |
| `extracted_commits.log` | Generated log of processed commits. |

The script reads these folders from `REPOS_DIR = "repos"` (`data/` in this checkout), so rename/copy `data` to `repos` or change `REPOS_DIR` before running.

## Scripts

| Script | Purpose |
| --- | --- |
| `commitrextractor.py` | Creates the target repo, clones both repos, replays the commits and pushes them. |
| `remover.py` | Deletes the generated repos and local artifacts. |

## Requirements

- Python 3 with `GitPython` and `requests`.
- A GitHub personal access token with permission to create and delete repositories in the organization.
- Git configured locally and network access to GitHub.
