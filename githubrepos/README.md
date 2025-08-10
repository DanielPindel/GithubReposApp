# GitHub Repositories API Consumer

A Spring Boot application that lists non-forked GitHub repositories with branch information.

## Features
- List all non-forked repositories for a GitHub user
- Get branch information (name + last commit SHA) for each repo
- Error handling for non-existent users

## API Endpoint

```
GET /api/github/users/{username}/repos
```

### Example Request
```bash
curl http://localhost:8080/api/github/users/octocat/repos
```

### Successful Response (200)
```json
[
  {
    "repositoryName": "Hello-World",
    "ownerLogin": "octocat",
    "branches": [
      {
        "name": "main",
        "lastCommitSha": "6dcb09b5b57875f334f61aebed695e2e4193db5e"
      }
    ]
  }
]
```

### Error Response (404)
```json
{
  "status": 404,
  "message": "User not found"
}
```

### Access API
- Open: http://localhost:8080/api/github/users/{username}/repos