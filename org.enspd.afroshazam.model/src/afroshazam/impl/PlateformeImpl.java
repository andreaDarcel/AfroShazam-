/**
 */
package afroshazam.impl;

import afroshazam.AfroshazamPackage;
import afroshazam.Artiste;
import afroshazam.Morceau;
import afroshazam.Plateforme;
import afroshazam.SessionReconnaissance;

import java.util.Collection;

import org.eclipse.emf.common.notify.NotificationChain;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.impl.MinimalEObjectImpl;

import org.eclipse.emf.ecore.util.EObjectContainmentEList;
import org.eclipse.emf.ecore.util.InternalEList;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Plateforme</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link afroshazam.impl.PlateformeImpl#getArtistes <em>Artistes</em>}</li>
 *   <li>{@link afroshazam.impl.PlateformeImpl#getMorceaux <em>Morceaux</em>}</li>
 *   <li>{@link afroshazam.impl.PlateformeImpl#getSessions <em>Sessions</em>}</li>
 * </ul>
 *
 * @generated
 */
public class PlateformeImpl extends MinimalEObjectImpl.Container implements Plateforme {
	/**
	 * The cached value of the '{@link #getArtistes() <em>Artistes</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getArtistes()
	 * @generated
	 * @ordered
	 */
	protected EList<Artiste> artistes;

	/**
	 * The cached value of the '{@link #getMorceaux() <em>Morceaux</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getMorceaux()
	 * @generated
	 * @ordered
	 */
	protected EList<Morceau> morceaux;

	/**
	 * The cached value of the '{@link #getSessions() <em>Sessions</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getSessions()
	 * @generated
	 * @ordered
	 */
	protected EList<SessionReconnaissance> sessions;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected PlateformeImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return AfroshazamPackage.Literals.PLATEFORME;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<Artiste> getArtistes() {
		if (artistes == null) {
			artistes = new EObjectContainmentEList<Artiste>(Artiste.class, this, AfroshazamPackage.PLATEFORME__ARTISTES);
		}
		return artistes;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<Morceau> getMorceaux() {
		if (morceaux == null) {
			morceaux = new EObjectContainmentEList<Morceau>(Morceau.class, this, AfroshazamPackage.PLATEFORME__MORCEAUX);
		}
		return morceaux;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<SessionReconnaissance> getSessions() {
		if (sessions == null) {
			sessions = new EObjectContainmentEList<SessionReconnaissance>(SessionReconnaissance.class, this, AfroshazamPackage.PLATEFORME__SESSIONS);
		}
		return sessions;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseRemove(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
			case AfroshazamPackage.PLATEFORME__ARTISTES:
				return ((InternalEList<?>)getArtistes()).basicRemove(otherEnd, msgs);
			case AfroshazamPackage.PLATEFORME__MORCEAUX:
				return ((InternalEList<?>)getMorceaux()).basicRemove(otherEnd, msgs);
			case AfroshazamPackage.PLATEFORME__SESSIONS:
				return ((InternalEList<?>)getSessions()).basicRemove(otherEnd, msgs);
		}
		return super.eInverseRemove(otherEnd, featureID, msgs);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case AfroshazamPackage.PLATEFORME__ARTISTES:
				return getArtistes();
			case AfroshazamPackage.PLATEFORME__MORCEAUX:
				return getMorceaux();
			case AfroshazamPackage.PLATEFORME__SESSIONS:
				return getSessions();
		}
		return super.eGet(featureID, resolve, coreType);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	@Override
	public void eSet(int featureID, Object newValue) {
		switch (featureID) {
			case AfroshazamPackage.PLATEFORME__ARTISTES:
				getArtistes().clear();
				getArtistes().addAll((Collection<? extends Artiste>)newValue);
				return;
			case AfroshazamPackage.PLATEFORME__MORCEAUX:
				getMorceaux().clear();
				getMorceaux().addAll((Collection<? extends Morceau>)newValue);
				return;
			case AfroshazamPackage.PLATEFORME__SESSIONS:
				getSessions().clear();
				getSessions().addAll((Collection<? extends SessionReconnaissance>)newValue);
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
			case AfroshazamPackage.PLATEFORME__ARTISTES:
				getArtistes().clear();
				return;
			case AfroshazamPackage.PLATEFORME__MORCEAUX:
				getMorceaux().clear();
				return;
			case AfroshazamPackage.PLATEFORME__SESSIONS:
				getSessions().clear();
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
			case AfroshazamPackage.PLATEFORME__ARTISTES:
				return artistes != null && !artistes.isEmpty();
			case AfroshazamPackage.PLATEFORME__MORCEAUX:
				return morceaux != null && !morceaux.isEmpty();
			case AfroshazamPackage.PLATEFORME__SESSIONS:
				return sessions != null && !sessions.isEmpty();
		}
		return super.eIsSet(featureID);
	}

} //PlateformeImpl
