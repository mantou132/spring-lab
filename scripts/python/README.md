# MiniOps

MiniOps is a lightweight Python-based operations toolkit for monitoring and troubleshooting the Spring Lab environment.

It provides command-line tools for checking application health and inspecting Docker Compose containers.

## Features

- **HTTP Health Check**: Check application health endpoints with configurable timeouts.
- **Docker Inspection**: Inspect Docker Compose container states.
- **JSON Output**: Output structured JSON results for automation and integration.
- **Exit Codes**: Return process exit codes to support shell scripts and scheduled jobs.

## Requirements

- Python 3.10+
- Docker
- Docker Compose

## Setup

Run these commands from the `scripts/python` directory:

```bash
# Create a virtual environment
python3 -m venv .venv

# Activate the virtual environment
source .venv/bin/activate
```

No third-party Python dependencies are currently required.

## Usage

Run commands from the `scripts/python` directory.

### HTTP Health Check

```bash
python -m miniops.cli health http://localhost:8080/actuator/health
```

Specify a request timeout:

```bash
python -m miniops.cli health http://localhost:8080/actuator/health --timeout 5
```

### Docker Container Inspection

```bash
python -m miniops.cli docker
```

### Help

```bash
python -m miniops.cli --help
```

## Exit Codes

| Exit Code | Meaning |
|---|---|
| `0` | All checks passed |
| `1` | One or more checks failed |

## Project Structure

```text
python/
├── miniops/
│   ├── __init__.py
│   ├── cli.py
│   ├── health.py
│   └── docker.py
├── tests/
├── pyproject.toml
├── README.md
└── .venv/              # Local virtual environment, not committed
```

## Roadmap

- [x] HTTP health checks
- [x] Docker container inspection
- [ ] Log analysis and error statistics
- [ ] PostgreSQL backup validation
- [ ] Unified health report
- [ ] Automated periodic inspections

## Design Goals

- Keep the toolkit lightweight and easy to run.
- Prefer Python standard library modules where practical.
- Use existing system tools such as Docker CLI when appropriate.
- Produce structured output suitable for automation.
- Make operational failures visible through meaningful exit codes.
