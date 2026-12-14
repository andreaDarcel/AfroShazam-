/**
 */
package afroshazam;

import java.util.Map;

import org.eclipse.emf.common.util.DiagnosticChain;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Parole</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link afroshazam.Parole#getTexte <em>Texte</em>}</li>
 *   <li>{@link afroshazam.Parole#getLangue <em>Langue</em>}</li>
 *   <li>{@link afroshazam.Parole#getSecondeDebut <em>Seconde Debut</em>}</li>
 * </ul>
 *
 * @see afroshazam.AfroshazamPackage#getParole()
 * @model annotation="http://www.eclipse.org/emf/2002/Ecore constraints='secondeDebutValide'"
 * @generated
 */
public interface Parole extends EObject {
	/**
	 * Returns the value of the '<em><b>Texte</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Texte</em>' attribute.
	 * @see #setTexte(String)
	 * @see afroshazam.AfroshazamPackage#getParole_Texte()
	 * @model required="true"
	 * @generated
	 */
	String getTexte();

	/**
	 * Sets the value of the '{@link afroshazam.Parole#getTexte <em>Texte</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Texte</em>' attribute.
	 * @see #getTexte()
	 * @generated
	 */
	void setTexte(String value);

	/**
	 * Returns the value of the '<em><b>Langue</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Langue</em>' attribute.
	 * @see #setLangue(String)
	 * @see afroshazam.AfroshazamPackage#getParole_Langue()
	 * @model required="true"
	 * @generated
	 */
	String getLangue();

	/**
	 * Sets the value of the '{@link afroshazam.Parole#getLangue <em>Langue</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Langue</em>' attribute.
	 * @see #getLangue()
	 * @generated
	 */
	void setLangue(String value);

	/**
	 * Returns the value of the '<em><b>Seconde Debut</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Seconde Debut</em>' attribute.
	 * @see #setSecondeDebut(int)
	 * @see afroshazam.AfroshazamPackage#getParole_SecondeDebut()
	 * @model required="true"
	 * @generated
	 */
	int getSecondeDebut();

	/**
	 * Sets the value of the '{@link afroshazam.Parole#getSecondeDebut <em>Seconde Debut</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Seconde Debut</em>' attribute.
	 * @see #getSecondeDebut()
	 * @generated
	 */
	void setSecondeDebut(int value);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='self.secondeDebut &gt;= 0'"
	 * @generated
	 */
	boolean secondeDebutValide(DiagnosticChain diagnostics, Map<Object, Object> context);

} // Parole
