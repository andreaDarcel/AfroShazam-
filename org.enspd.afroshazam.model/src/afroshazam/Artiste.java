/**
 */
package afroshazam;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Artiste</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link afroshazam.Artiste#getNom <em>Nom</em>}</li>
 *   <li>{@link afroshazam.Artiste#getPaysOrigine <em>Pays Origine</em>}</li>
 * </ul>
 *
 * @see afroshazam.AfroshazamPackage#getArtiste()
 * @model
 * @generated
 */
public interface Artiste extends EObject {
	/**
	 * Returns the value of the '<em><b>Nom</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Nom</em>' attribute.
	 * @see #setNom(String)
	 * @see afroshazam.AfroshazamPackage#getArtiste_Nom()
	 * @model required="true"
	 * @generated
	 */
	String getNom();

	/**
	 * Sets the value of the '{@link afroshazam.Artiste#getNom <em>Nom</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Nom</em>' attribute.
	 * @see #getNom()
	 * @generated
	 */
	void setNom(String value);

	/**
	 * Returns the value of the '<em><b>Pays Origine</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Pays Origine</em>' attribute.
	 * @see #setPaysOrigine(String)
	 * @see afroshazam.AfroshazamPackage#getArtiste_PaysOrigine()
	 * @model required="true"
	 * @generated
	 */
	String getPaysOrigine();

	/**
	 * Sets the value of the '{@link afroshazam.Artiste#getPaysOrigine <em>Pays Origine</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Pays Origine</em>' attribute.
	 * @see #getPaysOrigine()
	 * @generated
	 */
	void setPaysOrigine(String value);

} // Artiste
