/**
 */
package afroshazam;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Plateforme</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link afroshazam.Plateforme#getArtistes <em>Artistes</em>}</li>
 *   <li>{@link afroshazam.Plateforme#getMorceaux <em>Morceaux</em>}</li>
 *   <li>{@link afroshazam.Plateforme#getSessions <em>Sessions</em>}</li>
 * </ul>
 *
 * @see afroshazam.AfroshazamPackage#getPlateforme()
 * @model
 * @generated
 */
public interface Plateforme extends EObject {
	/**
	 * Returns the value of the '<em><b>Artistes</b></em>' containment reference list.
	 * The list contents are of type {@link afroshazam.Artiste}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Artistes</em>' containment reference list.
	 * @see afroshazam.AfroshazamPackage#getPlateforme_Artistes()
	 * @model containment="true"
	 * @generated
	 */
	EList<Artiste> getArtistes();

	/**
	 * Returns the value of the '<em><b>Morceaux</b></em>' containment reference list.
	 * The list contents are of type {@link afroshazam.Morceau}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Morceaux</em>' containment reference list.
	 * @see afroshazam.AfroshazamPackage#getPlateforme_Morceaux()
	 * @model containment="true"
	 * @generated
	 */
	EList<Morceau> getMorceaux();

	/**
	 * Returns the value of the '<em><b>Sessions</b></em>' containment reference list.
	 * The list contents are of type {@link afroshazam.SessionReconnaissance}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Sessions</em>' containment reference list.
	 * @see afroshazam.AfroshazamPackage#getPlateforme_Sessions()
	 * @model containment="true"
	 * @generated
	 */
	EList<SessionReconnaissance> getSessions();

} // Plateforme
