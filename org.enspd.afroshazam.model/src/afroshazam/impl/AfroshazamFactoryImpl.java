/**
 */
package afroshazam.impl;

import afroshazam.*;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EDataType;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.EPackage;

import org.eclipse.emf.ecore.impl.EFactoryImpl;

import org.eclipse.emf.ecore.plugin.EcorePlugin;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model <b>Factory</b>.
 * <!-- end-user-doc -->
 * @generated
 */
public class AfroshazamFactoryImpl extends EFactoryImpl implements AfroshazamFactory {
	/**
	 * Creates the default factory implementation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static AfroshazamFactory init() {
		try {
			AfroshazamFactory theAfroshazamFactory = (AfroshazamFactory)EPackage.Registry.INSTANCE.getEFactory(AfroshazamPackage.eNS_URI);
			if (theAfroshazamFactory != null) {
				return theAfroshazamFactory;
			}
		}
		catch (Exception exception) {
			EcorePlugin.INSTANCE.log(exception);
		}
		return new AfroshazamFactoryImpl();
	}

	/**
	 * Creates an instance of the factory.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public AfroshazamFactoryImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EObject create(EClass eClass) {
		switch (eClass.getClassifierID()) {
			case AfroshazamPackage.PLATEFORME: return createPlateforme();
			case AfroshazamPackage.ARTISTE: return createArtiste();
			case AfroshazamPackage.MORCEAU: return createMorceau();
			case AfroshazamPackage.PAROLE: return createParole();
			case AfroshazamPackage.SESSION_RECONNAISSANCE: return createSessionReconnaissance();
			default:
				throw new IllegalArgumentException("The class '" + eClass.getName() + "' is not a valid classifier");
		}
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object createFromString(EDataType eDataType, String initialValue) {
		switch (eDataType.getClassifierID()) {
			case AfroshazamPackage.GENRE_AFRICAIN:
				return createGenreAfricainFromString(eDataType, initialValue);
			default:
				throw new IllegalArgumentException("The datatype '" + eDataType.getName() + "' is not a valid classifier");
		}
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String convertToString(EDataType eDataType, Object instanceValue) {
		switch (eDataType.getClassifierID()) {
			case AfroshazamPackage.GENRE_AFRICAIN:
				return convertGenreAfricainToString(eDataType, instanceValue);
			default:
				throw new IllegalArgumentException("The datatype '" + eDataType.getName() + "' is not a valid classifier");
		}
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Plateforme createPlateforme() {
		PlateformeImpl plateforme = new PlateformeImpl();
		return plateforme;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Artiste createArtiste() {
		ArtisteImpl artiste = new ArtisteImpl();
		return artiste;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Morceau createMorceau() {
		MorceauImpl morceau = new MorceauImpl();
		return morceau;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Parole createParole() {
		ParoleImpl parole = new ParoleImpl();
		return parole;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public SessionReconnaissance createSessionReconnaissance() {
		SessionReconnaissanceImpl sessionReconnaissance = new SessionReconnaissanceImpl();
		return sessionReconnaissance;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public GenreAfricain createGenreAfricainFromString(EDataType eDataType, String initialValue) {
		GenreAfricain result = GenreAfricain.get(initialValue);
		if (result == null) throw new IllegalArgumentException("The value '" + initialValue + "' is not a valid enumerator of '" + eDataType.getName() + "'");
		return result;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String convertGenreAfricainToString(EDataType eDataType, Object instanceValue) {
		return instanceValue == null ? null : instanceValue.toString();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public AfroshazamPackage getAfroshazamPackage() {
		return (AfroshazamPackage)getEPackage();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @deprecated
	 * @generated
	 */
	@Deprecated
	public static AfroshazamPackage getPackage() {
		return AfroshazamPackage.eINSTANCE;
	}

} //AfroshazamFactoryImpl
