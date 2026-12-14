/**
 */
package afroshazam.util;

import afroshazam.*;

import java.util.Map;

import org.eclipse.emf.common.util.DiagnosticChain;
import org.eclipse.emf.common.util.ResourceLocator;

import org.eclipse.emf.ecore.EPackage;

import org.eclipse.emf.ecore.util.EObjectValidator;

/**
 * <!-- begin-user-doc -->
 * The <b>Validator</b> for the model.
 * <!-- end-user-doc -->
 * @see afroshazam.AfroshazamPackage
 * @generated
 */
public class AfroshazamValidator extends EObjectValidator {
	/**
	 * The cached model package
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final AfroshazamValidator INSTANCE = new AfroshazamValidator();

	/**
	 * A constant for the {@link org.eclipse.emf.common.util.Diagnostic#getSource() source} of diagnostic {@link org.eclipse.emf.common.util.Diagnostic#getCode() codes} from this package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.eclipse.emf.common.util.Diagnostic#getSource()
	 * @see org.eclipse.emf.common.util.Diagnostic#getCode()
	 * @generated
	 */
	public static final String DIAGNOSTIC_SOURCE = "afroshazam";

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Duree Positive' of 'Morceau'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int MORCEAU__DUREE_POSITIVE = 1;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Au Moins Un Interprete' of 'Morceau'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int MORCEAU__AU_MOINS_UN_INTERPRETE = 2;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Seconde Debut Valide' of 'Parole'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int PAROLE__SECONDE_DEBUT_VALIDE = 3;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Score Valide' of 'Session Reconnaissance'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int SESSION_RECONNAISSANCE__SCORE_VALIDE = 4;

	/**
	 * A constant with a fixed name that can be used as the base value for additional hand written constants.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private static final int GENERATED_DIAGNOSTIC_CODE_COUNT = 4;

	/**
	 * A constant with a fixed name that can be used as the base value for additional hand written constants in a derived class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected static final int DIAGNOSTIC_CODE_COUNT = GENERATED_DIAGNOSTIC_CODE_COUNT;

	/**
	 * Creates an instance of the switch.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public AfroshazamValidator() {
		super();
	}

	/**
	 * Returns the package of this validator switch.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EPackage getEPackage() {
	  return AfroshazamPackage.eINSTANCE;
	}

	/**
	 * Calls <code>validateXXX</code> for the corresponding classifier of the model.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected boolean validate(int classifierID, Object value, DiagnosticChain diagnostics, Map<Object, Object> context) {
		switch (classifierID) {
			case AfroshazamPackage.PLATEFORME:
				return validatePlateforme((Plateforme)value, diagnostics, context);
			case AfroshazamPackage.ARTISTE:
				return validateArtiste((Artiste)value, diagnostics, context);
			case AfroshazamPackage.MORCEAU:
				return validateMorceau((Morceau)value, diagnostics, context);
			case AfroshazamPackage.PAROLE:
				return validateParole((Parole)value, diagnostics, context);
			case AfroshazamPackage.SESSION_RECONNAISSANCE:
				return validateSessionReconnaissance((SessionReconnaissance)value, diagnostics, context);
			case AfroshazamPackage.GENRE_AFRICAIN:
				return validateGenreAfricain((GenreAfricain)value, diagnostics, context);
			default:
				return true;
		}
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validatePlateforme(Plateforme plateforme, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return validate_EveryDefaultConstraint(plateforme, diagnostics, context);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateArtiste(Artiste artiste, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return validate_EveryDefaultConstraint(artiste, diagnostics, context);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateMorceau(Morceau morceau, DiagnosticChain diagnostics, Map<Object, Object> context) {
		if (!validate_NoCircularContainment(morceau, diagnostics, context)) return false;
		boolean result = validate_EveryMultiplicityConforms(morceau, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryDataValueConforms(morceau, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryReferenceIsContained(morceau, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryBidirectionalReferenceIsPaired(morceau, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryProxyResolves(morceau, diagnostics, context);
		if (result || diagnostics != null) result &= validate_UniqueID(morceau, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryKeyUnique(morceau, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryMapEntryUnique(morceau, diagnostics, context);
		if (result || diagnostics != null) result &= validateMorceau_auMoinsUnInterprete(morceau, diagnostics, context);
		if (result || diagnostics != null) result &= validateMorceau_dureePositive(morceau, diagnostics, context);
		return result;
	}

	/**
	 * Validates the auMoinsUnInterprete constraint of '<em>Morceau</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateMorceau_auMoinsUnInterprete(Morceau morceau, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return morceau.auMoinsUnInterprete(diagnostics, context);
	}

	/**
	 * Validates the dureePositive constraint of '<em>Morceau</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateMorceau_dureePositive(Morceau morceau, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return morceau.dureePositive(diagnostics, context);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateParole(Parole parole, DiagnosticChain diagnostics, Map<Object, Object> context) {
		if (!validate_NoCircularContainment(parole, diagnostics, context)) return false;
		boolean result = validate_EveryMultiplicityConforms(parole, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryDataValueConforms(parole, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryReferenceIsContained(parole, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryBidirectionalReferenceIsPaired(parole, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryProxyResolves(parole, diagnostics, context);
		if (result || diagnostics != null) result &= validate_UniqueID(parole, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryKeyUnique(parole, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryMapEntryUnique(parole, diagnostics, context);
		if (result || diagnostics != null) result &= validateParole_secondeDebutValide(parole, diagnostics, context);
		return result;
	}

	/**
	 * Validates the secondeDebutValide constraint of '<em>Parole</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateParole_secondeDebutValide(Parole parole, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return parole.secondeDebutValide(diagnostics, context);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateSessionReconnaissance(SessionReconnaissance sessionReconnaissance, DiagnosticChain diagnostics, Map<Object, Object> context) {
		if (!validate_NoCircularContainment(sessionReconnaissance, diagnostics, context)) return false;
		boolean result = validate_EveryMultiplicityConforms(sessionReconnaissance, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryDataValueConforms(sessionReconnaissance, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryReferenceIsContained(sessionReconnaissance, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryBidirectionalReferenceIsPaired(sessionReconnaissance, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryProxyResolves(sessionReconnaissance, diagnostics, context);
		if (result || diagnostics != null) result &= validate_UniqueID(sessionReconnaissance, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryKeyUnique(sessionReconnaissance, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryMapEntryUnique(sessionReconnaissance, diagnostics, context);
		if (result || diagnostics != null) result &= validateSessionReconnaissance_scoreValide(sessionReconnaissance, diagnostics, context);
		return result;
	}

	/**
	 * Validates the scoreValide constraint of '<em>Session Reconnaissance</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateSessionReconnaissance_scoreValide(SessionReconnaissance sessionReconnaissance, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return sessionReconnaissance.scoreValide(diagnostics, context);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateGenreAfricain(GenreAfricain genreAfricain, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return true;
	}

	/**
	 * Returns the resource locator that will be used to fetch messages for this validator's diagnostics.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public ResourceLocator getResourceLocator() {
		// TODO
		// Specialize this to return a resource locator for messages specific to this validator.
		// Ensure that you remove @generated or mark it @generated NOT
		return super.getResourceLocator();
	}

} //AfroshazamValidator
