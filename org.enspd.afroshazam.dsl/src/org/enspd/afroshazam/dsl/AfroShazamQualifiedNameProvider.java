package org.enspd.afroshazam.dsl;

import org.eclipse.xtext.naming.DefaultDeclarativeQualifiedNameProvider;
import org.eclipse.xtext.naming.QualifiedName;
import afroshazam.Artiste;
import afroshazam.Morceau;

public class AfroShazamQualifiedNameProvider extends DefaultDeclarativeQualifiedNameProvider {

    public QualifiedName qualifiedName(Artiste artiste) {
        if (artiste.getNom() == null || artiste.getNom().isEmpty()) {
            return null;
        }
        return QualifiedName.create(artiste.getNom());
    }

    public QualifiedName qualifiedName(Morceau morceau) {
        if (morceau.getTitre() == null || morceau.getTitre().isEmpty()) {
            return null;
        }
        return QualifiedName.create(morceau.getTitre());
    }
}