#!/usr/bin/env python
"""Point d'entrée CLI Django pour AfroShazam."""
import os
from pathlib import Path
import sys


def main() -> None:
    app_dir = str(Path(__file__).resolve().parent.parent)
    if app_dir not in sys.path:
        sys.path.insert(0, app_dir)
    os.environ.setdefault("DJANGO_SETTINGS_MODULE", "afroshazam_project.settings")
    try:
        from django.core.management import execute_from_command_line
    except ImportError as exc:
        raise ImportError(
            "Django introuvable. Activez votre environnement virtuel et exécutez "
            "'pip install -r app/requirements.txt'."
        ) from exc
    execute_from_command_line(sys.argv)


if __name__ == "__main__":
    main()
