"""Sérialiseurs JSON UTF-8 pour les API REST AfroShazam."""
from catalog.models import Artiste, Morceau, Parole, SessionReconnaissance
from services.validators import get_language_label


def serialize_artiste(artiste: Artiste) -> dict:
    return {
        "id": artiste.id,
        "nom": artiste.nom,
        "pays_origine": artiste.pays_origine,
    }


def serialize_parole(parole: Parole) -> dict:
    return {
        "id": parole.id,
        "seconde_debut": parole.seconde_debut,
        "langue": parole.langue,
        "langue_label": get_language_label(parole.langue),
        "texte": parole.texte,
    }


def serialize_morceau_summary(morceau: Morceau) -> dict:
    return {
        "id": morceau.id,
        "code": morceau.code,
        "shazam_key": morceau.shazam_key,
        "titre": morceau.titre,
        "genre": morceau.genre,
        "duree_secondes": morceau.duree_secondes,
        "cover_url": morceau.cover_url,
        "audio_url": morceau.audio_url,
        "shazam_url": morceau.shazam_url,
        "interpretes": [serialize_artiste(a) for a in morceau.interpretes.all()],
        "nb_paroles": morceau.paroles.count(),
        "has_lyrics": bool(morceau.plain_lyrics or morceau.paroles.exists()),
    }


def serialize_morceau_detail(morceau: Morceau) -> dict:
    data = serialize_morceau_summary(morceau)
    data["plain_lyrics"] = morceau.plain_lyrics
    data["lyrics_source"] = morceau.lyrics_source
    data["paroles"] = [
        serialize_parole(p) for p in morceau.paroles.order_by("seconde_debut", "id")
    ]
    return data


def serialize_session(session: SessionReconnaissance) -> dict:
    morceau = session.morceau_detecte
    return {
        "id": session.id,
        "extrait_audio": session.extrait_audio,
        "score_confiance": round(float(session.score_confiance), 4),
        "statut": session.statut,
        "mode": getattr(session, "mode", "original"),
        "position_depart_secondes": session.position_depart_secondes,
        "morceau_code": morceau.code if morceau else None,
        "morceau_titre": morceau.titre if morceau else None,
        "morceau": serialize_morceau_summary(morceau) if morceau else None,
        "cree_le": session.cree_le.isoformat() if session.cree_le else None,
    }


def serialize_recognition_response(session: SessionReconnaissance, match_data=None) -> dict:
    reconnu = session.statut == SessionReconnaissance.STATUT_DETECTE and session.morceau_detecte is not None
    payload = {
        "statut": session.statut,
        "reconnu": reconnu,
        "mode": getattr(session, "mode", "original"),
        "score_confiance": round(float(session.score_confiance), 4),
        "position_depart_secondes": session.position_depart_secondes if reconnu else None,
        "session": serialize_session(session),
        "morceau": serialize_morceau_detail(session.morceau_detecte) if reconnu else None,
    }
    if not reconnu:
        payload["message"] = "Aucun morceau détecté. Rapprochez le microphone de la source audio et réessayez."
    if match_data is not None:
        payload["diagnostic"] = {
            "processing_seconds": round(float(match_data.processing_seconds), 3),
            "offset_seconds": round(float(match_data.offset_seconds), 2),
            "mode": getattr(match_data, "mode", getattr(session, "mode", "original")),
        }
    return payload
