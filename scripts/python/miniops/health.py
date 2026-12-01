
from urllib.request import urlopen
from urllib.error import HTTPError, URLError
from typing import TypedDict


class HealthResult(TypedDict):
    url: str
    status: str
    status_code: int | None
    error: str | None


def check_health(url: str, timeout: float = 3.0) -> HealthResult:
    try:
        with urlopen(url, timeout=timeout) as response:
            return {
                "url": url,
                "status": "UP" if response.status == 200 else "DOWN",
                "status_code": response.status,
                "error": None,
            }

    except HTTPError as error:
        return {
            "url": url,
            "status": "DOWN",
            "status_code": error.code,
            "error": str(error),
        }

    except (URLError, TimeoutError, OSError) as error:
        return {
            "url": url,
            "status": "DOWN",
            "status_code": None,
            "error": str(error),
        }
