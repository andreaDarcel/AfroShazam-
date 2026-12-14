/**
 */
package afroshazam.util;

import afroshazam.*;

import org.eclipse.emf.common.notify.Adapter;
import org.eclipse.emf.common.notify.Notifier;

import org.eclipse.emf.common.notify.impl.AdapterFactoryImpl;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * The <b>Adapter Factory</b> for the model.
 * It provides an adapter <code>createXXX</code> method for each class of the model.
 * <!-- end-user-doc -->
 * @see afroshazam.AfroshazamPackage
 * @generated
 */
public class AfroshazamAdapterFactory extends AdapterFactoryImpl {
	/**
	 * The cached model package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected static AfroshazamPackage modelPackage;

	/**
	 * Creates an instance of the adapter factory.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public AfroshazamAdapterFactory() {
		if (modelPackage == null) {
			modelPackage = AfroshazamPackage.eINSTANCE;
		}
	}

	/**
	 * Returns whether this factory is applicable for the type of the object.
	 * <!-- begin-user-doc -->
	 * This implementation returns <code>true</code> if the object is either the model's package or is an instance object of the model.
	 * <!-- end-user-doc -->
	 * @return whether this factory is applicable for the type of the object.
	 * @generated
	 */
	@Override
	public boolean isFactoryForType(Object object) {
		if (object == modelPackage) {
			return true;
		}
		if (object instanceof EObject) {
			return ((EObject)object).eClass().getEPackage() == modelPackage;
		}
		return false;
	}

	/**
	 * The switch that delegates to the <code>createXXX</code> methods.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected AfroshazamSwitch<Adapter> modelSwitch =
		new AfroshazamSwitch<Adapter>() {
			@Override
			public Adapter casePlateforme(Plateforme object) {
				return createPlateformeAdapter();
			}
			@Override
			public Adapter caseArtiste(Artiste object) {
				return createArtisteAdapter();
			}
			@Override
			public Adapter caseMorceau(Morceau object) {
				return createMorceauAdapter();
			}
			@Override
			public Adapter caseParole(Parole object) {
				return createParoleAdapter();
			}
			@Override
			public Adapter caseSessionReconnaissance(SessionReconnaissance object) {
				return createSessionReconnaissanceAdapter();
			}
			@Override
			public Adapter defaultCase(EObject object) {
				return createEObjectAdapter();
			}
		};

	/**
	 * Creates an adapter for the <code>target</code>.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param target the object to adapt.
	 * @return the adapter for the <code>target</code>.
	 * @generated
	 */
	@Override
	public Adapter createAdapter(Notifier target) {
		return modelSwitch.doSwitch((EObject)target);
	}


	/**
	 * Creates a new adapter for an object of class '{@link afroshazam.Plateforme <em>Plateforme</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see afroshazam.Plateforme
	 * @generated
	 */
	public Adapter createPlateformeAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link afroshazam.Artiste <em>Artiste</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see afroshazam.Artiste
	 * @generated
	 */
	public Adapter createArtisteAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link afroshazam.Morceau <em>Morceau</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see afroshazam.Morceau
	 * @generated
	 */
	public Adapter createMorceauAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link afroshazam.Parole <em>Parole</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see afroshazam.Parole
	 * @generated
	 */
	public Adapter createParoleAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link afroshazam.SessionReconnaissance <em>Session Reconnaissance</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see afroshazam.SessionReconnaissance
	 * @generated
	 */
	public Adapter createSessionReconnaissanceAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for the default case.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @generated
	 */
	public Adapter createEObjectAdapter() {
		return null;
	}

} //AfroshazamAdapterFactory
