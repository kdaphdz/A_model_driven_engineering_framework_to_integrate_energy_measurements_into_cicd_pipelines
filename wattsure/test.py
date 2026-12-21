import requests
import json

# Configura estos valores según tu caso
GITHUB_TOKEN = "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"
OWNER = "kdaphdz"
REPO = "exception-handling"
BASE_BRANCH = "main"
HEAD_BRANCH = "refactor/auto-061258cf"  # o "usuario:feature-branch" si es fork

url = f"https://api.github.com/repos/{OWNER}/{REPO}/pulls"

headers = {
    "Accept": "application/vnd.github+json",
    "Authorization": f"Bearer {GITHUB_TOKEN}",
    "X-GitHub-Api-Version": "2022-11-28"
}

data = {
    "title": "Test PR creación simple",
    "head": HEAD_BRANCH,
    "base": BASE_BRANCH,
    "body": "PR creado desde script simple de ejemplo"
}

print("Payload enviado:")
print(json.dumps(data, indent=2))

response = requests.post(url, headers=headers, json=data)

print("Status code:", response.status_code)
print("Respuesta completa:")
print(response.text)
