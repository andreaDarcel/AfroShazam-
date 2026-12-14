/**
 */
package afroshazam;

import java.util.Map;

import org.eclipse.emf.common.util.DiagnosticChain;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Session Reconnaissance</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link afroshazam.SessionReconnaissance#getScoreConfiance <em>Score Confiance</em>}</li>
 *   <li>{@link afroshazam.SessionReconnaissance#getExtraitAudio <em>Extrait Audio</em>}</li>
 *   <li>{@link afroshazam.SessionReconnaissance#getMorceauDetecte <em>Morceau Detecte</em>}</li>
 * </ul>
 *
 * @see afroshazam.AfroshazamPackage#getSessionReconnaissance()
 * @model annotation="http://www.eclipse.org/emf/2002/Ecore constraints='scoreValide'"
 * @generated
 */
public interface SessionReconnaissance extends EObject {
	/**
	 * Returns the value of the '<em><b>Score Confiance</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Score Confiance</em>' attribute.
	 * @see #setScoreConfiance(double)
	 * @see afroshazam.AfroshazamPackage#getSessionReconnaissance_ScoreConfiance()
	 * @model required="true"
	 * @generated
	 */
	double getScoreConfiance();

	/**
	 * Sets the value of the '{@link afroshazam.SessionReconnaissance#getScoreConfiance <em>Score Confiance</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Score Confiance</em>' attribute.
	 * @see #getScoreConfiance()
	 * @generated
	 */
	void setScoreConfiance(double value);

	/**
	 * Returns the value of the '<em><b>Extrait Audio</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Extrait Audio</em>' attribute.
	 * @see #setExtraitAudio(String)
	 * @see afroshazam.AfroshazamPackage#getSessionReconnaissance_ExtraitAudio()
	 * @model required="true"
	 * @generated
	 */
	String getExtraitAudio();

	/**
	 * Sets the value of the '{@link afroshazam.SessionReconnaissance#getExtraitAudio <em>Extrait Audio</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Extrait Audio</em>' attribute.
	 * @see #getExtraitAudio()
	 * @generated
	 */
	void setExtraitAudio(String value);

	/**
	 * Returns the value of the '<em><b>Morceau Detecte</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Morceau Detecte</em>' reference.
	 * @see #setMorceauDetecte(Morceau)
	 * @see afroshazam.AfroshazamPackage#getSessionReconnaissance_MorceauDetecte()
	 * @model required="true"
	 * @generated
	 */
	Morceau getMorceauDetecte();

	/**
	 * Sets the value of the '{@link afroshazam.SessionReconnaissance#getMorceauDetecte <em>Morceau Detecte</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Morceau Detecte</em>' reference.
	 * @see #getMorceauDetecte()
	 * @generated
	 */
	void setMorceauDetecte(Morceau value);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='self.scoreConfiance &gt;= 0.0 and self.scoreConfiance &lt;= 1.0'"
	 * @generated
	 */
	boolean scoreValide(DiagnosticChain diagnostics, Map<Object, Object> context);

} // SessionReconnaissance
