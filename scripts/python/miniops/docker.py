
import json
import subprocess
from pathlib import Path
from typing import TypedDict


PROJECT_ROOT = Path(__file__).resolve().parents[3]


class ContainerStatus(TypedDict):
    name: str
    service: str
    state: str
    health: str
    running: bool


def check_containers() -> list[ContainerStatus]:
    result = subprocess.run(
        ["docker", "compose", "ps", "--format", "json"],
        cwd=PROJECT_ROOT,
        capture_output=True,
        text=True,
        timeout=10,
    )

    if result.returncode != 0:
        raise RuntimeError(result.stderr.strip())

    containers: list[ContainerStatus] = []

    for line in result.stdout.splitlines():
        if not line.strip():
            continue

        item = json.loads(line)

        state = item.get("State", "unknown")

        containers.append({
            "name": item.get("Name", ""),
            "service": item.get("Service", ""),
            "state": state,
            "health": item.get("Health", ""),
            "running": state.lower() == "running",
        })

    return containers
