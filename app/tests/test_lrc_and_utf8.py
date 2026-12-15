from pathlib import Path
import tempfile
from django.test import SimpleTestCase

from services.lrc_parser import parse_lrc_content, parse_lrc_file


class LrcAndUtf8Tests(SimpleTestCase):
    def test_parse_lrc_formats_and_languages(self):
        lrc_text = "\n".join(
            [
                "[ti:Étoile du Wouri]",
                "[la:dua]",
                "[00:05.50] O si ma bwa na mba",
                "[00:12] [fr] Lumière sur l'eau du Wouri",
                "[00:18.250][01:02.00] ewo: Refrain d'Éwondo",
                "[04:10.00] Hors durée ignoré",
            ]
        )
        lines = parse_lrc_content(lrc_text, default_language="fr", duree_secondes=200)
        self.assertEqual(len(lines), 4)
        self.assertEqual(lines[0].seconde_debut, 5)
        self.assertEqual(lines[0].langue, "dua")
        self.assertEqual(lines[1].seconde_debut, 12)
        self.assertEqual(lines[1].langue, "fr")
        self.assertEqual(lines[1].texte, "Lumière sur l'eau du Wouri")
        self.assertEqual(lines[2].seconde_debut, 18)
        self.assertEqual(lines[2].langue, "ewo")
        self.assertEqual(lines[3].seconde_debut, 62)
        self.assertEqual(lines[3].langue, "ewo")

    def test_utf8_strict_accents_and_apostrophes(self):
        with tempfile.TemporaryDirectory() as tmp:
            lrc_path = Path(tmp) / "etoile.lrc"
            content = "[00:02.10] Étoile du Wouri — l'aube d'Éwondo à Yaoundé\n"
            lrc_path.write_bytes(b"\xef\xbb\xbf" + content.encode("utf-8"))

            lines = parse_lrc_file(lrc_path, default_language="fr", duree_secondes=120)
            self.assertEqual(len(lines), 1)
            self.assertEqual(lines[0].texte, "Étoile du Wouri — l'aube d'Éwondo à Yaoundé")
