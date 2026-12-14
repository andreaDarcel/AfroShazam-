/**
 */
package afroshazam.impl;

import afroshazam.AfroshazamPackage;
import afroshazam.Artiste;

import org.eclipse.emf.common.notify.Notification;

import org.eclipse.emf.ecore.EClass;

import org.eclipse.emf.ecore.impl.ENotificationImpl;
import org.eclipse.emf.ecore.impl.MinimalEObjectImpl;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Artiste</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link afroshazam.impl.ArtisteImpl#getNom <em>Nom</em>}</li>
 *   <li>{@link afroshazam.impl.ArtisteImpl#getPaysOrigine <em>Pays Origine</em>}</li>
 * </ul>
 *
 * @generated
 */
public class ArtisteImpl extends MinimalEObjectImpl.Container implements Artiste {
	/**
	 * The default value of the '{@link #getNom() <em>Nom</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getNom()
	 * @generated
	 * @ordered
	 */
	protected static final String NOM_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getNom() <em>Nom</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getNom()
	 * @generated
	 * @ordered
	 */
	protected String nom = NOM_EDEFAULT;

	/**
	 * The default value of the '{@link #getPaysOrigine() <em>Pays Origine</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getPaysOrigine()
	 * @generated
	 * @ordered
	 */
	protected static final String PAYS_ORIGINE_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getPaysOrigine() <em>Pays Origine</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getPaysOrigine()
	 * @generated
	 * @ordered
	 */
	protected String paysOrigine = PAYS_ORIGINE_EDEFAULT;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected ArtisteImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return AfroshazamPackage.Literals.ARTISTE;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getNom() {
		return nom;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setNom(String newNom) {
		String oldNom = nom;
		nom = newNom;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, AfroshazamPackage.ARTISTE__NOM, oldNom, nom));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getPaysOrigine() {
		return paysOrigine;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setPaysOrigine(String newPaysOrigine) {
		String oldPaysOrigine = paysOrigine;
		paysOrigine = newPaysOrigine;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, AfroshazamPackage.ARTISTE__PAYS_ORIGINE, oldPaysOrigine, paysOrigine));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case AfroshazamPackage.ARTISTE__NOM:
				return getNom();
			case AfroshazamPackage.ARTISTE__PAYS_ORIGINE:
				return getPaysOrigine();
		}
		return super.eGet(featureID, resolve, coreType);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void eSet(int featureID, Object newValue) {
		switch (featureID) {
			case AfroshazamPackage.ARTISTE__NOM:
				setNom((String)newValue);
				return;
			case AfroshazamPackage.ARTISTE__PAYS_ORIGINE:
				setPaysOrigine((String)newValue);
				return;
		}
		super.eSet(featureID, newValue);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void eUnset(int featureID) {
		switch (featureID) {
			case AfroshazamPackage.ARTISTE__NOM:
				setNom(NOM_EDEFAULT);
				return;
			case AfroshazamPackage.ARTISTE__PAYS_ORIGINE:
				setPaysOrigine(PAYS_ORIGINE_EDEFAULT);
				return;
		}
		super.eUnset(featureID);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean eIsSet(int featureID) {
		switch (featureID) {
			case AfroshazamPackage.ARTISTE__NOM:
				return NOM_EDEFAULT == null ? nom != null : !NOM_EDEFAULT.equals(nom);
			case AfroshazamPackage.ARTISTE__PAYS_ORIGINE:
				return PAYS_ORIGINE_EDEFAULT == null ? paysOrigine != null : !PAYS_ORIGINE_EDEFAULT.equals(paysOrigine);
		}
		return super.eIsSet(featureID);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String toString() {
		if (eIsProxy()) return super.toString();

		StringBuilder result = new StringBuilder(super.toString());
		result.append(" (nom: ");
		result.append(nom);
		result.append(", paysOrigine: ");
		result.append(paysOrigine);
		result.append(')');
		return result.toString();
	}

} //ArtisteImpl
