/**
 */
package afroshazam;

import org.eclipse.emf.ecore.EFactory;

/**
 * <!-- begin-user-doc -->
 * The <b>Factory</b> for the model.
 * It provides a create method for each non-abstract class of the model.
 * <!-- end-user-doc -->
 * @see afroshazam.AfroshazamPackage
 * @generated
 */
public interface AfroshazamFactory extends EFactory {
	/**
	 * The singleton instance of the factory.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	AfroshazamFactory eINSTANCE = afroshazam.impl.AfroshazamFactoryImpl.init();

	/**
	 * Returns a new object of class '<em>Plateforme</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Plateforme</em>'.
	 * @generated
	 */
	Plateforme createPlateforme();

	/**
	 * Returns a new object of class '<em>Artiste</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Artiste</em>'.
	 * @generated
	 */
	Artiste createArtiste();

	/**
	 * Returns a new object of class '<em>Morceau</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Morceau</em>'.
	 * @generated
	 */
	Morceau createMorceau();

	/**
	 * Returns a new object of class '<em>Parole</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Parole</em>'.
	 * @generated
	 */
	Parole createParole();

	/**
	 * Returns a new object of class '<em>Session Reconnaissance</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Session Reconnaissance</em>'.
	 * @generated
	 */
	SessionReconnaissance createSessionReconnaissance();

	/**
	 * Returns the package supported by this factory.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the package supported by this factory.
	 * @generated
	 */
	AfroshazamPackage getAfroshazamPackage();

} //AfroshazamFactory
