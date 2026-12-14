/**
 */
package afroshazam;

import java.util.Map;

import org.eclipse.emf.common.util.DiagnosticChain;
import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Morceau</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link afroshazam.Morceau#getTitre <em>Titre</em>}</li>
 *   <li>{@link afroshazam.Morceau#getDureeSecondes <em>Duree Secondes</em>}</li>
 *   <li>{@link afroshazam.Morceau#getEmpreinteAudio <em>Empreinte Audio</em>}</li>
 *   <li>{@link afroshazam.Morceau#getGenre <em>Genre</em>}</li>
 *   <li>{@link afroshazam.Morceau#getInterpretes <em>Interpretes</em>}</li>
 *   <li>{@link afroshazam.Morceau#getParoles <em>Paroles</em>}</li>
 * </ul>
 *
 * @see afroshazam.AfroshazamPackage#getMorceau()
 * @model annotation="http://www.eclipse.org/emf/2002/Ecore constraints='auMoinsUnInterprete'"
 * @generated
 */
public interface Morceau extends EObject {
	/**
	 * Returns the value of the '<em><b>Titre</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Titre</em>' attribute.
	 * @see #setTitre(String)
	 * @see afroshazam.AfroshazamPackage#getMorceau_Titre()
	 * @model required="true"
	 * @generated
	 */
	String getTitre();

	/**
	 * Sets the value of the '{@link afroshazam.Morceau#getTitre <em>Titre</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Titre</em>' attribute.
	 * @see #getTitre()
	 * @generated
	 */
	void setTitre(String value);

	/**
	 * Returns the value of the '<em><b>Duree Secondes</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Duree Secondes</em>' attribute.
	 * @see #setDureeSecondes(int)
	 * @see afroshazam.AfroshazamPackage#getMorceau_DureeSecondes()
	 * @model required="true"
	 * @generated
	 */
	int getDureeSecondes();

	/**
	 * Sets the value of the '{@link afroshazam.Morceau#getDureeSecondes <em>Duree Secondes</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Duree Secondes</em>' attribute.
	 * @see #getDureeSecondes()
	 * @generated
	 */
	void setDureeSecondes(int value);

	/**
	 * Returns the value of the '<em><b>Empreinte Audio</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Empreinte Audio</em>' attribute.
	 * @see #setEmpreinteAudio(String)
	 * @see afroshazam.AfroshazamPackage#getMorceau_EmpreinteAudio()
	 * @model required="true"
	 * @generated
	 */
	String getEmpreinteAudio();

	/**
	 * Sets the value of the '{@link afroshazam.Morceau#getEmpreinteAudio <em>Empreinte Audio</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Empreinte Audio</em>' attribute.
	 * @see #getEmpreinteAudio()
	 * @generated
	 */
	void setEmpreinteAudio(String value);

	/**
	 * Returns the value of the '<em><b>Genre</b></em>' attribute.
	 * The literals are from the enumeration {@link afroshazam.GenreAfricain}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Genre</em>' attribute.
	 * @see afroshazam.GenreAfricain
	 * @see #setGenre(GenreAfricain)
	 * @see afroshazam.AfroshazamPackage#getMorceau_Genre()
	 * @model
	 * @generated
	 */
	GenreAfricain getGenre();

	/**
	 * Sets the value of the '{@link afroshazam.Morceau#getGenre <em>Genre</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Genre</em>' attribute.
	 * @see afroshazam.GenreAfricain
	 * @see #getGenre()
	 * @generated
	 */
	void setGenre(GenreAfricain value);

	/**
	 * Returns the value of the '<em><b>Interpretes</b></em>' reference list.
	 * The list contents are of type {@link afroshazam.Artiste}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Interpretes</em>' reference list.
	 * @see afroshazam.AfroshazamPackage#getMorceau_Interpretes()
	 * @model required="true"
	 * @generated
	 */
	EList<Artiste> getInterpretes();

	/**
	 * Returns the value of the '<em><b>Paroles</b></em>' containment reference list.
	 * The list contents are of type {@link afroshazam.Parole}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Paroles</em>' containment reference list.
	 * @see afroshazam.AfroshazamPackage#getMorceau_Paroles()
	 * @model containment="true"
	 * @generated
	 */
	EList<Parole> getParoles();

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='self.dureeSecondes &gt; 0'"
	 * @generated
	 */
	boolean dureePositive(DiagnosticChain diagnostics, Map<Object, Object> context);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='self.interpretes-&gt;notEmpty()'"
	 * @generated
	 */
	boolean auMoinsUnInterprete(DiagnosticChain diagnostics, Map<Object, Object> context);

} // Morceau
