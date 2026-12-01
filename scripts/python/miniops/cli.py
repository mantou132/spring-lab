
import argparse
import json
import sys

from miniops.docker import check_containers
from miniops.health import check_health


def main() -> None:
    parser = argparse.ArgumentParser(
        description="MiniOps - lightweight operations toolkit"
    )

    subparsers = parser.add_subparsers(dest="command", required=True)

    health_parser = subparsers.add_parser("health", help="Check HTTP health")
    health_parser.add_argument("url")
    health_parser.add_argument("--timeout", type=float, default=3.0)

    subparsers.add_parser("docker", help="Check Docker containers")

    args = parser.parse_args()

    if args.command == "health":
        result = check_health(args.url, args.timeout)
        print(json.dumps(result, indent=2, ensure_ascii=False))
        sys.exit(0 if result["status"] == "UP" else 1)

    if args.command == "docker":
        result = check_containers()
        print(json.dumps(result, indent=2, ensure_ascii=False))

        all_running = all(item["running"] for item in result)
        sys.exit(0 if all_running else 1)


if __name__ == "__main__":
    main()
