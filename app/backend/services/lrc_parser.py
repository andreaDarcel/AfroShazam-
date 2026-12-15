"""Parseur de fichiers .lrc en UTF-8 avec détection de langue ISO 639."""
from dataclasses import dataclass
from pathlib import Path
import re
from typing import Iterable

from .validators import KNOWN_ISO_639_CODES, validate_iso_language_639

TIMESTAMP_RE = re.compile(r"\[(\d{1,3}):(\d{2})(?:[.:](\d{1,3}))?\]")
META_LANG_RE = re.compile(r"^\[(?:la|lang|language)\s*:\s*([a-zA-Z]{2,3})\s*\]$", re.IGNORECASE)
LINE_PREFIX_BRACKET_RE = re.compile(r"^[\[(]([a-zA-Z]{2,3})[\])]\s+(.+)$")
LINE_PREFIX_COLON_RE = re.compile(r"^([a-zA-Z]{2,3})\s*:\s+(.+)$")


@dataclass(frozen=True)
class ParsedLyricLine:
    seconde_debut: int
    texte: str
    langue: str


def _safe_lang(candidate: str | None, fallback: str) -> str:
    if candidate:
        code = candidate.strip().lower()
        if code in KNOWN_ISO_639_CODES:
            return code
    return validate_iso_language_639(fallback)


def parse_lrc_content(
    content: str,
    default_language: str = "fr",
    duree_secondes: int | None = None,
) -> list[ParsedLyricLine]:
    """Parse le contenu texte d'un fichier .lrc et retourne les lignes triées par seconde_debut."""
    file_default_lang = validate_iso_language_639(default_language)
    parsed: list[ParsedLyricLine] = []

    for raw_line in content.splitlines():
        line = raw_line.lstrip("\ufeff").strip()
        if not line:
            continue

        meta_match = META_LANG_RE.match(line)
        if meta_match:
            file_default_lang = _safe_lang(meta_match.group(1), file_default_lang)
            continue

        timestamps = list(TIMESTAMP_RE.finditer(line))
        if not timestamps:
            continue

        text_part = TIMESTAMP_RE.sub("", line).strip()
        if not text_part:
            continue

        line_lang = file_default_lang
        prefix_match = LINE_PREFIX_BRACKET_RE.match(text_part) or LINE_PREFIX_COLON_RE.match(text_part)
        if prefix_match:
            maybe_lang = prefix_match.group(1).lower()
            if maybe_lang in KNOWN_ISO_639_CODES:
                line_lang = maybe_lang
                text_part = prefix_match.group(2).strip()

        if not text_part:
            continue

        for ts in timestamps:
            minutes = int(ts.group(1))
            seconds = int(ts.group(2))
            total_seconds = minutes * 60 + seconds
            if total_seconds < 0:
                continue
            if duree_secondes is not None and total_seconds >= int(duree_secondes):
                continue
            parsed.append(
                ParsedLyricLine(
                    seconde_debut=total_seconds,
                    texte=text_part,
                    langue=line_lang,
                )
            )

    parsed.sort(key=lambda item: item.seconde_debut)
    return parsed


def parse_lrc_file(
    lrc_path: Path,
    default_language: str = "fr",
    duree_secondes: int | None = None,
) -> list[ParsedLyricLine]:
    """Lit un fichier .lrc en UTF-8 strict (avec gestion du BOM éventuel)."""
    content = lrc_path.read_text(encoding="utf-8-sig")
    return parse_lrc_content(
        content,
        default_language=default_language,
        duree_secondes=duree_secondes,
    )


def format_lrc_lines(lines: Iterable[ParsedLyricLine]) -> str:
    """Sérialise des lignes de paroles au format standard .lrc UTF-8."""
    out = []
    for item in sorted(lines, key=lambda x: x.seconde_debut):
        mm = item.seconde_debut // 60
        ss = item.seconde_debut % 60
        out.append(f"[{mm:02d}:{ss:02d}.00] [{item.langue}] {item.texte}")
    return "\n".join(out) + ("\n" if out else "")
