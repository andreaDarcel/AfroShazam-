/**
 */
package afroshazam.impl;

import afroshazam.AfroshazamPackage;
import afroshazam.AfroshazamTables;
import afroshazam.Morceau;
import afroshazam.SessionReconnaissance;

import java.lang.reflect.InvocationTargetException;

import java.util.Map;

import org.eclipse.emf.common.notify.Notification;

import org.eclipse.emf.common.util.DiagnosticChain;
import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.impl.ENotificationImpl;
import org.eclipse.emf.ecore.impl.MinimalEObjectImpl;

import org.eclipse.ocl.pivot.evaluation.Executor;

import org.eclipse.ocl.pivot.ids.TypeId;

import org.eclipse.ocl.pivot.library.oclany.OclComparableGreaterThanEqualOperation;
import org.eclipse.ocl.pivot.library.oclany.OclComparableLessThanEqualOperation;

import org.eclipse.ocl.pivot.library.string.CGStringGetSeverityOperation;
import org.eclipse.ocl.pivot.library.string.CGStringLogDiagnosticOperation;

import org.eclipse.ocl.pivot.utilities.PivotUtil;
import org.eclipse.ocl.pivot.utilities.ValueUtil;

import org.eclipse.ocl.pivot.values.IntegerValue;
import org.eclipse.ocl.pivot.values.RealValue;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Session Reconnaissance</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link afroshazam.impl.SessionReconnaissanceImpl#getScoreConfiance <em>Score Confiance</em>}</li>
 *   <li>{@link afroshazam.impl.SessionReconnaissanceImpl#getExtraitAudio <em>Extrait Audio</em>}</li>
 *   <li>{@link afroshazam.impl.SessionReconnaissanceImpl#getMorceauDetecte <em>Morceau Detecte</em>}</li>
 * </ul>
 *
 * @generated
 */
public class SessionReconnaissanceImpl extends MinimalEObjectImpl.Container implements SessionReconnaissance {
	/**
	 * The default value of the '{@link #getScoreConfiance() <em>Score Confiance</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getScoreConfiance()
	 * @generated
	 * @ordered
	 */
	protected static final double SCORE_CONFIANCE_EDEFAULT = 0.0;

	/**
	 * The cached value of the '{@link #getScoreConfiance() <em>Score Confiance</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getScoreConfiance()
	 * @generated
	 * @ordered
	 */
	protected double scoreConfiance = SCORE_CONFIANCE_EDEFAULT;

	/**
	 * The default value of the '{@link #getExtraitAudio() <em>Extrait Audio</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getExtraitAudio()
	 * @generated
	 * @ordered
	 */
	protected static final String EXTRAIT_AUDIO_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getExtraitAudio() <em>Extrait Audio</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getExtraitAudio()
	 * @generated
	 * @ordered
	 */
	protected String extraitAudio = EXTRAIT_AUDIO_EDEFAULT;

	/**
	 * The cached value of the '{@link #getMorceauDetecte() <em>Morceau Detecte</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getMorceauDetecte()
	 * @generated
	 * @ordered
	 */
	protected Morceau morceauDetecte;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected SessionReconnaissanceImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return AfroshazamPackage.Literals.SESSION_RECONNAISSANCE;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public double getScoreConfiance() {
		return scoreConfiance;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setScoreConfiance(double newScoreConfiance) {
		double oldScoreConfiance = scoreConfiance;
		scoreConfiance = newScoreConfiance;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, AfroshazamPackage.SESSION_RECONNAISSANCE__SCORE_CONFIANCE, oldScoreConfiance, scoreConfiance));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getExtraitAudio() {
		return extraitAudio;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setExtraitAudio(String newExtraitAudio) {
		String oldExtraitAudio = extraitAudio;
		extraitAudio = newExtraitAudio;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, AfroshazamPackage.SESSION_RECONNAISSANCE__EXTRAIT_AUDIO, oldExtraitAudio, extraitAudio));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Morceau getMorceauDetecte() {
		if (morceauDetecte != null && morceauDetecte.eIsProxy()) {
			InternalEObject oldMorceauDetecte = (InternalEObject)morceauDetecte;
			morceauDetecte = (Morceau)eResolveProxy(oldMorceauDetecte);
			if (morceauDetecte != oldMorceauDetecte) {
				if (eNotificationRequired())
					eNotify(new ENotificationImpl(this, Notification.RESOLVE, AfroshazamPackage.SESSION_RECONNAISSANCE__MORCEAU_DETECTE, oldMorceauDetecte, morceauDetecte));
			}
		}
		return morceauDetecte;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Morceau basicGetMorceauDetecte() {
		return morceauDetecte;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setMorceauDetecte(Morceau newMorceauDetecte) {
		Morceau oldMorceauDetecte = morceauDetecte;
		morceauDetecte = newMorceauDetecte;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, AfroshazamPackage.SESSION_RECONNAISSANCE__MORCEAU_DETECTE, oldMorceauDetecte, morceauDetecte));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean scoreValide(final DiagnosticChain diagnostics, final Map<Object, Object> context) {
		final String constraintName = "SessionReconnaissance::scoreValide";
		try {
			/**
			 *
			 * inv scoreValide:
			 *   let severity : Integer[1] = constraintName.getSeverity()
			 *   in
			 *     if severity <= 0
			 *     then true
			 *     else
			 *       let result : Boolean[?] = self.scoreConfiance >= 0.0 and self.scoreConfiance <= 1.0
			 *       in
			 *         constraintName.logDiagnostic(self, null, diagnostics, context, null, severity, result, 0)
			 *     endif
			 */
			final /*@NonInvalid*/ Executor executor = PivotUtil.getExecutor(this);
			final /*@NonInvalid*/ IntegerValue severity_0 = CGStringGetSeverityOperation.INSTANCE.evaluate(executor, AfroshazamPackage.Literals.SESSION_RECONNAISSANCE___SCORE_VALIDE__DIAGNOSTICCHAIN_MAP);
			final /*@NonInvalid*/ boolean le = OclComparableLessThanEqualOperation.INSTANCE.evaluate(executor, severity_0, AfroshazamTables.INT_0).booleanValue();
			/*@NonInvalid*/ boolean IF_le;
			if (le) {
				IF_le = true;
			}
			else {
				final /*@NonInvalid*/ double scoreConfiance_0 = this.getScoreConfiance();
				final /*@NonInvalid*/ RealValue BOXED_scoreConfiance_0 = ValueUtil.realValueOf(scoreConfiance_0);
				final /*@NonInvalid*/ boolean ge = OclComparableGreaterThanEqualOperation.INSTANCE.evaluate(executor, BOXED_scoreConfiance_0, AfroshazamTables.REA_0_0).booleanValue();
				final /*@NonInvalid*/ Boolean result;
				if (!ge) {
					result = ValueUtil.FALSE_VALUE;
				}
				else {
					final /*@NonInvalid*/ boolean le_0 = OclComparableLessThanEqualOperation.INSTANCE.evaluate(executor, BOXED_scoreConfiance_0, AfroshazamTables.REA_1_0).booleanValue();
					if (!le_0) {
						result = ValueUtil.FALSE_VALUE;
					}
					else {
						result = ValueUtil.TRUE_VALUE;
					}
				}
				final /*@NonInvalid*/ boolean logDiagnostic = CGStringLogDiagnosticOperation.INSTANCE.evaluate(executor, TypeId.BOOLEAN, constraintName, this, (Object)null, diagnostics, context, (Object)null, severity_0, result, AfroshazamTables.INT_0).booleanValue();
				IF_le = logDiagnostic;
			}
			return IF_le;
		}
		catch (Throwable e) {
			return ValueUtil.validationFailedDiagnostic(constraintName, this, diagnostics, context, e);
		}
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case AfroshazamPackage.SESSION_RECONNAISSANCE__SCORE_CONFIANCE:
				return getScoreConfiance();
			case AfroshazamPackage.SESSION_RECONNAISSANCE__EXTRAIT_AUDIO:
				return getExtraitAudio();
			case AfroshazamPackage.SESSION_RECONNAISSANCE__MORCEAU_DETECTE:
				if (resolve) return getMorceauDetecte();
				return basicGetMorceauDetecte();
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
			case AfroshazamPackage.SESSION_RECONNAISSANCE__SCORE_CONFIANCE:
				setScoreConfiance((Double)newValue);
				return;
			case AfroshazamPackage.SESSION_RECONNAISSANCE__EXTRAIT_AUDIO:
				setExtraitAudio((String)newValue);
				return;
			case AfroshazamPackage.SESSION_RECONNAISSANCE__MORCEAU_DETECTE:
				setMorceauDetecte((Morceau)newValue);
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
			case AfroshazamPackage.SESSION_RECONNAISSANCE__SCORE_CONFIANCE:
				setScoreConfiance(SCORE_CONFIANCE_EDEFAULT);
				return;
			case AfroshazamPackage.SESSION_RECONNAISSANCE__EXTRAIT_AUDIO:
				setExtraitAudio(EXTRAIT_AUDIO_EDEFAULT);
				return;
			case AfroshazamPackage.SESSION_RECONNAISSANCE__MORCEAU_DETECTE:
				setMorceauDetecte((Morceau)null);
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
			case AfroshazamPackage.SESSION_RECONNAISSANCE__SCORE_CONFIANCE:
				return scoreConfiance != SCORE_CONFIANCE_EDEFAULT;
			case AfroshazamPackage.SESSION_RECONNAISSANCE__EXTRAIT_AUDIO:
				return EXTRAIT_AUDIO_EDEFAULT == null ? extraitAudio != null : !EXTRAIT_AUDIO_EDEFAULT.equals(extraitAudio);
			case AfroshazamPackage.SESSION_RECONNAISSANCE__MORCEAU_DETECTE:
				return morceauDetecte != null;
		}
		return super.eIsSet(featureID);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	@SuppressWarnings("unchecked")
	public Object eInvoke(int operationID, EList<?> arguments) throws InvocationTargetException {
		switch (operationID) {
			case AfroshazamPackage.SESSION_RECONNAISSANCE___SCORE_VALIDE__DIAGNOSTICCHAIN_MAP:
				return scoreValide((DiagnosticChain)arguments.get(0), (Map<Object, Object>)arguments.get(1));
		}
		return super.eInvoke(operationID, arguments);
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
		result.append(" (scoreConfiance: ");
		result.append(scoreConfiance);
		result.append(", extraitAudio: ");
		result.append(extraitAudio);
		result.append(')');
		return result.toString();
	}

} //SessionReconnaissanceImpl
