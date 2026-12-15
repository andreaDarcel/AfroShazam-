/**
 */
package afroshazam.impl;

import afroshazam.AfroshazamPackage;
import afroshazam.AfroshazamTables;
import afroshazam.Artiste;
import afroshazam.GenreAfricain;
import afroshazam.Morceau;
import afroshazam.Parole;

import java.lang.reflect.InvocationTargetException;

import java.util.Collection;
import java.util.List;
import java.util.Map;

import org.eclipse.emf.common.notify.Notification;
import org.eclipse.emf.common.notify.NotificationChain;

import org.eclipse.emf.common.util.DiagnosticChain;
import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.impl.ENotificationImpl;
import org.eclipse.emf.ecore.impl.MinimalEObjectImpl;

import org.eclipse.emf.ecore.util.EObjectContainmentEList;
import org.eclipse.emf.ecore.util.EObjectResolvingEList;
import org.eclipse.emf.ecore.util.InternalEList;

import org.eclipse.ocl.pivot.evaluation.Executor;

import org.eclipse.ocl.pivot.ids.IdResolver;
import org.eclipse.ocl.pivot.ids.TypeId;

import org.eclipse.ocl.pivot.library.collection.CollectionNotEmptyOperation;

import org.eclipse.ocl.pivot.library.oclany.OclComparableGreaterThanOperation;
import org.eclipse.ocl.pivot.library.oclany.OclComparableLessThanEqualOperation;

import org.eclipse.ocl.pivot.library.string.CGStringGetSeverityOperation;
import org.eclipse.ocl.pivot.library.string.CGStringLogDiagnosticOperation;

import org.eclipse.ocl.pivot.utilities.PivotUtil;
import org.eclipse.ocl.pivot.utilities.ValueUtil;

import org.eclipse.ocl.pivot.values.IntegerValue;
import org.eclipse.ocl.pivot.values.OrderedSetValue;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Morceau</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link afroshazam.impl.MorceauImpl#getTitre <em>Titre</em>}</li>
 *   <li>{@link afroshazam.impl.MorceauImpl#getDureeSecondes <em>Duree Secondes</em>}</li>
 *   <li>{@link afroshazam.impl.MorceauImpl#getEmpreinteAudio <em>Empreinte Audio</em>}</li>
 *   <li>{@link afroshazam.impl.MorceauImpl#getGenre <em>Genre</em>}</li>
 *   <li>{@link afroshazam.impl.MorceauImpl#getInterpretes <em>Interpretes</em>}</li>
 *   <li>{@link afroshazam.impl.MorceauImpl#getParoles <em>Paroles</em>}</li>
 * </ul>
 *
 * @generated
 */
public class MorceauImpl extends MinimalEObjectImpl.Container implements Morceau {
	/**
	 * The default value of the '{@link #getTitre() <em>Titre</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getTitre()
	 * @generated
	 * @ordered
	 */
	protected static final String TITRE_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getTitre() <em>Titre</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getTitre()
	 * @generated
	 * @ordered
	 */
	protected String titre = TITRE_EDEFAULT;

	/**
	 * The default value of the '{@link #getDureeSecondes() <em>Duree Secondes</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getDureeSecondes()
	 * @generated
	 * @ordered
	 */
	protected static final int DUREE_SECONDES_EDEFAULT = 0;

	/**
	 * The cached value of the '{@link #getDureeSecondes() <em>Duree Secondes</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getDureeSecondes()
	 * @generated
	 * @ordered
	 */
	protected int dureeSecondes = DUREE_SECONDES_EDEFAULT;

	/**
	 * The default value of the '{@link #getEmpreinteAudio() <em>Empreinte Audio</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getEmpreinteAudio()
	 * @generated
	 * @ordered
	 */
	protected static final String EMPREINTE_AUDIO_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getEmpreinteAudio() <em>Empreinte Audio</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getEmpreinteAudio()
	 * @generated
	 * @ordered
	 */
	protected String empreinteAudio = EMPREINTE_AUDIO_EDEFAULT;

	/**
	 * The default value of the '{@link #getGenre() <em>Genre</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getGenre()
	 * @generated
	 * @ordered
	 */
	protected static final GenreAfricain GENRE_EDEFAULT = GenreAfricain.BIKUTSI;

	/**
	 * The cached value of the '{@link #getGenre() <em>Genre</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getGenre()
	 * @generated
	 * @ordered
	 */
	protected GenreAfricain genre = GENRE_EDEFAULT;

	/**
	 * The cached value of the '{@link #getInterpretes() <em>Interpretes</em>}' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getInterpretes()
	 * @generated
	 * @ordered
	 */
	protected EList<Artiste> interpretes;

	/**
	 * The cached value of the '{@link #getParoles() <em>Paroles</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getParoles()
	 * @generated
	 * @ordered
	 */
	protected EList<Parole> paroles;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected MorceauImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return AfroshazamPackage.Literals.MORCEAU;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getTitre() {
		return titre;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setTitre(String newTitre) {
		String oldTitre = titre;
		titre = newTitre;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, AfroshazamPackage.MORCEAU__TITRE, oldTitre, titre));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public int getDureeSecondes() {
		return dureeSecondes;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setDureeSecondes(int newDureeSecondes) {
		int oldDureeSecondes = dureeSecondes;
		dureeSecondes = newDureeSecondes;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, AfroshazamPackage.MORCEAU__DUREE_SECONDES, oldDureeSecondes, dureeSecondes));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getEmpreinteAudio() {
		return empreinteAudio;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setEmpreinteAudio(String newEmpreinteAudio) {
		String oldEmpreinteAudio = empreinteAudio;
		empreinteAudio = newEmpreinteAudio;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, AfroshazamPackage.MORCEAU__EMPREINTE_AUDIO, oldEmpreinteAudio, empreinteAudio));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public GenreAfricain getGenre() {
		return genre;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setGenre(GenreAfricain newGenre) {
		GenreAfricain oldGenre = genre;
		genre = newGenre == null ? GENRE_EDEFAULT : newGenre;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, AfroshazamPackage.MORCEAU__GENRE, oldGenre, genre));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<Artiste> getInterpretes() {
		if (interpretes == null) {
			interpretes = new EObjectResolvingEList<Artiste>(Artiste.class, this, AfroshazamPackage.MORCEAU__INTERPRETES);
		}
		return interpretes;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<Parole> getParoles() {
		if (paroles == null) {
			paroles = new EObjectContainmentEList<Parole>(Parole.class, this, AfroshazamPackage.MORCEAU__PAROLES);
		}
		return paroles;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean dureePositive(final DiagnosticChain diagnostics, final Map<Object, Object> context) {
		final String constraintName = "Morceau::dureePositive";
		try {
			/**
			 *
			 * inv dureePositive:
			 *   let severity : Integer[1] = constraintName.getSeverity()
			 *   in
			 *     if severity <= 0
			 *     then true
			 *     else
			 *       let result : Boolean[1] = self.dureeSecondes > 0
			 *       in
			 *         constraintName.logDiagnostic(self, null, diagnostics, context, null, severity, result, 0)
			 *     endif
			 */
			final /*@NonInvalid*/ Executor executor = PivotUtil.getExecutor(this);
			final /*@NonInvalid*/ IntegerValue severity_0 = CGStringGetSeverityOperation.INSTANCE.evaluate(executor, AfroshazamPackage.Literals.MORCEAU___DUREE_POSITIVE__DIAGNOSTICCHAIN_MAP);
			final /*@NonInvalid*/ boolean le = OclComparableLessThanEqualOperation.INSTANCE.evaluate(executor, severity_0, AfroshazamTables.INT_0).booleanValue();
			/*@NonInvalid*/ boolean IF_le;
			if (le) {
				IF_le = true;
			}
			else {
				final /*@NonInvalid*/ int dureeSecondes = this.getDureeSecondes();
				final /*@NonInvalid*/ IntegerValue BOXED_dureeSecondes = ValueUtil.integerValueOf(dureeSecondes);
				final /*@NonInvalid*/ boolean result = OclComparableGreaterThanOperation.INSTANCE.evaluate(executor, BOXED_dureeSecondes, AfroshazamTables.INT_0).booleanValue();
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
	public boolean auMoinsUnInterprete(final DiagnosticChain diagnostics, final Map<Object, Object> context) {
		final String constraintName = "Morceau::auMoinsUnInterprete";
		try {
			/**
			 *
			 * inv auMoinsUnInterprete:
			 *   let severity : Integer[1] = constraintName.getSeverity()
			 *   in
			 *     if severity <= 0
			 *     then true
			 *     else
			 *       let result : Boolean[1] = self.interpretes->notEmpty()
			 *       in
			 *         constraintName.logDiagnostic(self, null, diagnostics, context, null, severity, result, 0)
			 *     endif
			 */
			final /*@NonInvalid*/ Executor executor = PivotUtil.getExecutor(this);
			final /*@NonInvalid*/ IdResolver idResolver = executor.getIdResolver();
			final /*@NonInvalid*/ IntegerValue severity_0 = CGStringGetSeverityOperation.INSTANCE.evaluate(executor, AfroshazamPackage.Literals.MORCEAU___AU_MOINS_UN_INTERPRETE__DIAGNOSTICCHAIN_MAP);
			final /*@NonInvalid*/ boolean le = OclComparableLessThanEqualOperation.INSTANCE.evaluate(executor, severity_0, AfroshazamTables.INT_0).booleanValue();
			/*@NonInvalid*/ boolean IF_le;
			if (le) {
				IF_le = true;
			}
			else {
				final /*@NonInvalid*/ List<Artiste> interpretes = this.getInterpretes();
				final /*@NonInvalid*/ OrderedSetValue BOXED_interpretes = idResolver.createOrderedSetOfAll(AfroshazamTables.ORD_CLSSid_Artiste_0, interpretes);
				final /*@NonInvalid*/ boolean result = CollectionNotEmptyOperation.INSTANCE.evaluate(BOXED_interpretes).booleanValue();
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
	public NotificationChain eInverseRemove(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
			case AfroshazamPackage.MORCEAU__PAROLES:
				return ((InternalEList<?>)getParoles()).basicRemove(otherEnd, msgs);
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
			case AfroshazamPackage.MORCEAU__TITRE:
				return getTitre();
			case AfroshazamPackage.MORCEAU__DUREE_SECONDES:
				return getDureeSecondes();
			case AfroshazamPackage.MORCEAU__EMPREINTE_AUDIO:
				return getEmpreinteAudio();
			case AfroshazamPackage.MORCEAU__GENRE:
				return getGenre();
			case AfroshazamPackage.MORCEAU__INTERPRETES:
				return getInterpretes();
			case AfroshazamPackage.MORCEAU__PAROLES:
				return getParoles();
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
			case AfroshazamPackage.MORCEAU__TITRE:
				setTitre((String)newValue);
				return;
			case AfroshazamPackage.MORCEAU__DUREE_SECONDES:
				setDureeSecondes((Integer)newValue);
				return;
			case AfroshazamPackage.MORCEAU__EMPREINTE_AUDIO:
				setEmpreinteAudio((String)newValue);
				return;
			case AfroshazamPackage.MORCEAU__GENRE:
				setGenre((GenreAfricain)newValue);
				return;
			case AfroshazamPackage.MORCEAU__INTERPRETES:
				getInterpretes().clear();
				getInterpretes().addAll((Collection<? extends Artiste>)newValue);
				return;
			case AfroshazamPackage.MORCEAU__PAROLES:
				getParoles().clear();
				getParoles().addAll((Collection<? extends Parole>)newValue);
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
			case AfroshazamPackage.MORCEAU__TITRE:
				setTitre(TITRE_EDEFAULT);
				return;
			case AfroshazamPackage.MORCEAU__DUREE_SECONDES:
				setDureeSecondes(DUREE_SECONDES_EDEFAULT);
				return;
			case AfroshazamPackage.MORCEAU__EMPREINTE_AUDIO:
				setEmpreinteAudio(EMPREINTE_AUDIO_EDEFAULT);
				return;
			case AfroshazamPackage.MORCEAU__GENRE:
				setGenre(GENRE_EDEFAULT);
				return;
			case AfroshazamPackage.MORCEAU__INTERPRETES:
				getInterpretes().clear();
				return;
			case AfroshazamPackage.MORCEAU__PAROLES:
				getParoles().clear();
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
			case AfroshazamPackage.MORCEAU__TITRE:
				return TITRE_EDEFAULT == null ? titre != null : !TITRE_EDEFAULT.equals(titre);
			case AfroshazamPackage.MORCEAU__DUREE_SECONDES:
				return dureeSecondes != DUREE_SECONDES_EDEFAULT;
			case AfroshazamPackage.MORCEAU__EMPREINTE_AUDIO:
				return EMPREINTE_AUDIO_EDEFAULT == null ? empreinteAudio != null : !EMPREINTE_AUDIO_EDEFAULT.equals(empreinteAudio);
			case AfroshazamPackage.MORCEAU__GENRE:
				return genre != GENRE_EDEFAULT;
			case AfroshazamPackage.MORCEAU__INTERPRETES:
				return interpretes != null && !interpretes.isEmpty();
			case AfroshazamPackage.MORCEAU__PAROLES:
				return paroles != null && !paroles.isEmpty();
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
			case AfroshazamPackage.MORCEAU___DUREE_POSITIVE__DIAGNOSTICCHAIN_MAP:
				return dureePositive((DiagnosticChain)arguments.get(0), (Map<Object, Object>)arguments.get(1));
			case AfroshazamPackage.MORCEAU___AU_MOINS_UN_INTERPRETE__DIAGNOSTICCHAIN_MAP:
				return auMoinsUnInterprete((DiagnosticChain)arguments.get(0), (Map<Object, Object>)arguments.get(1));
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
		result.append(" (titre: ");
		result.append(titre);
		result.append(", dureeSecondes: ");
		result.append(dureeSecondes);
		result.append(", empreinteAudio: ");
		result.append(empreinteAudio);
		result.append(", genre: ");
		result.append(genre);
		result.append(')');
		return result.toString();
	}

} //MorceauImpl
