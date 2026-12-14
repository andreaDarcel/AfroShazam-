/**
 */
package afroshazam.impl;

import afroshazam.AfroshazamPackage;
import afroshazam.AfroshazamTables;
import afroshazam.Parole;

import java.lang.reflect.InvocationTargetException;

import java.util.Map;

import org.eclipse.emf.common.notify.Notification;

import org.eclipse.emf.common.util.DiagnosticChain;
import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EClass;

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

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Parole</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link afroshazam.impl.ParoleImpl#getTexte <em>Texte</em>}</li>
 *   <li>{@link afroshazam.impl.ParoleImpl#getLangue <em>Langue</em>}</li>
 *   <li>{@link afroshazam.impl.ParoleImpl#getSecondeDebut <em>Seconde Debut</em>}</li>
 * </ul>
 *
 * @generated
 */
public class ParoleImpl extends MinimalEObjectImpl.Container implements Parole {
	/**
	 * The default value of the '{@link #getTexte() <em>Texte</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getTexte()
	 * @generated
	 * @ordered
	 */
	protected static final String TEXTE_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getTexte() <em>Texte</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getTexte()
	 * @generated
	 * @ordered
	 */
	protected String texte = TEXTE_EDEFAULT;

	/**
	 * The default value of the '{@link #getLangue() <em>Langue</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getLangue()
	 * @generated
	 * @ordered
	 */
	protected static final String LANGUE_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getLangue() <em>Langue</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getLangue()
	 * @generated
	 * @ordered
	 */
	protected String langue = LANGUE_EDEFAULT;

	/**
	 * The default value of the '{@link #getSecondeDebut() <em>Seconde Debut</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getSecondeDebut()
	 * @generated
	 * @ordered
	 */
	protected static final int SECONDE_DEBUT_EDEFAULT = 0;

	/**
	 * The cached value of the '{@link #getSecondeDebut() <em>Seconde Debut</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getSecondeDebut()
	 * @generated
	 * @ordered
	 */
	protected int secondeDebut = SECONDE_DEBUT_EDEFAULT;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected ParoleImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return AfroshazamPackage.Literals.PAROLE;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getTexte() {
		return texte;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setTexte(String newTexte) {
		String oldTexte = texte;
		texte = newTexte;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, AfroshazamPackage.PAROLE__TEXTE, oldTexte, texte));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getLangue() {
		return langue;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setLangue(String newLangue) {
		String oldLangue = langue;
		langue = newLangue;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, AfroshazamPackage.PAROLE__LANGUE, oldLangue, langue));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public int getSecondeDebut() {
		return secondeDebut;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setSecondeDebut(int newSecondeDebut) {
		int oldSecondeDebut = secondeDebut;
		secondeDebut = newSecondeDebut;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, AfroshazamPackage.PAROLE__SECONDE_DEBUT, oldSecondeDebut, secondeDebut));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean secondeDebutValide(final DiagnosticChain diagnostics, final Map<Object, Object> context) {
		final String constraintName = "Parole::secondeDebutValide";
		try {
			/**
			 *
			 * inv secondeDebutValide:
			 *   let severity : Integer[1] = constraintName.getSeverity()
			 *   in
			 *     if severity <= 0
			 *     then true
			 *     else
			 *       let result : Boolean[1] = self.secondeDebut >= 0
			 *       in
			 *         constraintName.logDiagnostic(self, null, diagnostics, context, null, severity, result, 0)
			 *     endif
			 */
			final /*@NonInvalid*/ Executor executor = PivotUtil.getExecutor(this);
			final /*@NonInvalid*/ IntegerValue severity_0 = CGStringGetSeverityOperation.INSTANCE.evaluate(executor, AfroshazamPackage.Literals.PAROLE___SECONDE_DEBUT_VALIDE__DIAGNOSTICCHAIN_MAP);
			final /*@NonInvalid*/ boolean le = OclComparableLessThanEqualOperation.INSTANCE.evaluate(executor, severity_0, AfroshazamTables.INT_0).booleanValue();
			/*@NonInvalid*/ boolean IF_le;
			if (le) {
				IF_le = true;
			}
			else {
				final /*@NonInvalid*/ int secondeDebut = this.getSecondeDebut();
				final /*@NonInvalid*/ IntegerValue BOXED_secondeDebut = ValueUtil.integerValueOf(secondeDebut);
				final /*@NonInvalid*/ boolean result = OclComparableGreaterThanEqualOperation.INSTANCE.evaluate(executor, BOXED_secondeDebut, AfroshazamTables.INT_0).booleanValue();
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
			case AfroshazamPackage.PAROLE__TEXTE:
				return getTexte();
			case AfroshazamPackage.PAROLE__LANGUE:
				return getLangue();
			case AfroshazamPackage.PAROLE__SECONDE_DEBUT:
				return getSecondeDebut();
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
			case AfroshazamPackage.PAROLE__TEXTE:
				setTexte((String)newValue);
				return;
			case AfroshazamPackage.PAROLE__LANGUE:
				setLangue((String)newValue);
				return;
			case AfroshazamPackage.PAROLE__SECONDE_DEBUT:
				setSecondeDebut((Integer)newValue);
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
			case AfroshazamPackage.PAROLE__TEXTE:
				setTexte(TEXTE_EDEFAULT);
				return;
			case AfroshazamPackage.PAROLE__LANGUE:
				setLangue(LANGUE_EDEFAULT);
				return;
			case AfroshazamPackage.PAROLE__SECONDE_DEBUT:
				setSecondeDebut(SECONDE_DEBUT_EDEFAULT);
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
			case AfroshazamPackage.PAROLE__TEXTE:
				return TEXTE_EDEFAULT == null ? texte != null : !TEXTE_EDEFAULT.equals(texte);
			case AfroshazamPackage.PAROLE__LANGUE:
				return LANGUE_EDEFAULT == null ? langue != null : !LANGUE_EDEFAULT.equals(langue);
			case AfroshazamPackage.PAROLE__SECONDE_DEBUT:
				return secondeDebut != SECONDE_DEBUT_EDEFAULT;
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
			case AfroshazamPackage.PAROLE___SECONDE_DEBUT_VALIDE__DIAGNOSTICCHAIN_MAP:
				return secondeDebutValide((DiagnosticChain)arguments.get(0), (Map<Object, Object>)arguments.get(1));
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
		result.append(" (texte: ");
		result.append(texte);
		result.append(", langue: ");
		result.append(langue);
		result.append(", secondeDebut: ");
		result.append(secondeDebut);
		result.append(')');
		return result.toString();
	}

} //ParoleImpl
