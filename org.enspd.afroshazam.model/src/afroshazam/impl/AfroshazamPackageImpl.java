/**
 */
package afroshazam.impl;

import afroshazam.AfroshazamFactory;
import afroshazam.AfroshazamPackage;
import afroshazam.Artiste;
import afroshazam.GenreAfricain;
import afroshazam.Morceau;
import afroshazam.Parole;
import afroshazam.Plateforme;
import afroshazam.SessionReconnaissance;

import afroshazam.util.AfroshazamValidator;

import org.eclipse.emf.ecore.EAttribute;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EEnum;
import org.eclipse.emf.ecore.EGenericType;
import org.eclipse.emf.ecore.EOperation;
import org.eclipse.emf.ecore.EPackage;
import org.eclipse.emf.ecore.EReference;
import org.eclipse.emf.ecore.EValidator;

import org.eclipse.emf.ecore.impl.EPackageImpl;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model <b>Package</b>.
 * <!-- end-user-doc -->
 * @generated
 */
public class AfroshazamPackageImpl extends EPackageImpl implements AfroshazamPackage {
	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass plateformeEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass artisteEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass morceauEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass paroleEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass sessionReconnaissanceEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EEnum genreAfricainEEnum = null;

	/**
	 * Creates an instance of the model <b>Package</b>, registered with
	 * {@link org.eclipse.emf.ecore.EPackage.Registry EPackage.Registry} by the package
	 * package URI value.
	 * <p>Note: the correct way to create the package is via the static
	 * factory method {@link #init init()}, which also performs
	 * initialization of the package, or returns the registered package,
	 * if one already exists.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.eclipse.emf.ecore.EPackage.Registry
	 * @see afroshazam.AfroshazamPackage#eNS_URI
	 * @see #init()
	 * @generated
	 */
	private AfroshazamPackageImpl() {
		super(eNS_URI, AfroshazamFactory.eINSTANCE);
	}
	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private static boolean isInited = false;

	/**
	 * Creates, registers, and initializes the <b>Package</b> for this model, and for any others upon which it depends.
	 *
	 * <p>This method is used to initialize {@link AfroshazamPackage#eINSTANCE} when that field is accessed.
	 * Clients should not invoke it directly. Instead, they should simply access that field to obtain the package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #eNS_URI
	 * @see #createPackageContents()
	 * @see #initializePackageContents()
	 * @generated
	 */
	public static AfroshazamPackage init() {
		if (isInited) return (AfroshazamPackage)EPackage.Registry.INSTANCE.getEPackage(AfroshazamPackage.eNS_URI);

		// Obtain or create and register package
		Object registeredAfroshazamPackage = EPackage.Registry.INSTANCE.get(eNS_URI);
		AfroshazamPackageImpl theAfroshazamPackage = registeredAfroshazamPackage instanceof AfroshazamPackageImpl ? (AfroshazamPackageImpl)registeredAfroshazamPackage : new AfroshazamPackageImpl();

		isInited = true;

		// Create package meta-data objects
		theAfroshazamPackage.createPackageContents();

		// Initialize created meta-data
		theAfroshazamPackage.initializePackageContents();

		// Register package validator
		EValidator.Registry.INSTANCE.put
			(theAfroshazamPackage,
			 new EValidator.Descriptor() {
				 @Override
				 public EValidator getEValidator() {
					 return AfroshazamValidator.INSTANCE;
				 }
			 });

		// Mark meta-data to indicate it can't be changed
		theAfroshazamPackage.freeze();

		// Update the registry and return the package
		EPackage.Registry.INSTANCE.put(AfroshazamPackage.eNS_URI, theAfroshazamPackage);
		return theAfroshazamPackage;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getPlateforme() {
		return plateformeEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getPlateforme_Artistes() {
		return (EReference)plateformeEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getPlateforme_Morceaux() {
		return (EReference)plateformeEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getPlateforme_Sessions() {
		return (EReference)plateformeEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getArtiste() {
		return artisteEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getArtiste_Nom() {
		return (EAttribute)artisteEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getArtiste_PaysOrigine() {
		return (EAttribute)artisteEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getMorceau() {
		return morceauEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getMorceau_Titre() {
		return (EAttribute)morceauEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getMorceau_DureeSecondes() {
		return (EAttribute)morceauEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getMorceau_EmpreinteAudio() {
		return (EAttribute)morceauEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getMorceau_Genre() {
		return (EAttribute)morceauEClass.getEStructuralFeatures().get(3);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getMorceau_Interpretes() {
		return (EReference)morceauEClass.getEStructuralFeatures().get(4);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getMorceau_Paroles() {
		return (EReference)morceauEClass.getEStructuralFeatures().get(5);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getMorceau__DureePositive__DiagnosticChain_Map() {
		return morceauEClass.getEOperations().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getMorceau__AuMoinsUnInterprete__DiagnosticChain_Map() {
		return morceauEClass.getEOperations().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getParole() {
		return paroleEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getParole_Texte() {
		return (EAttribute)paroleEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getParole_Langue() {
		return (EAttribute)paroleEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getParole_SecondeDebut() {
		return (EAttribute)paroleEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getParole__SecondeDebutValide__DiagnosticChain_Map() {
		return paroleEClass.getEOperations().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getSessionReconnaissance() {
		return sessionReconnaissanceEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getSessionReconnaissance_ScoreConfiance() {
		return (EAttribute)sessionReconnaissanceEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getSessionReconnaissance_ExtraitAudio() {
		return (EAttribute)sessionReconnaissanceEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getSessionReconnaissance_MorceauDetecte() {
		return (EReference)sessionReconnaissanceEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getSessionReconnaissance__ScoreValide__DiagnosticChain_Map() {
		return sessionReconnaissanceEClass.getEOperations().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EEnum getGenreAfricain() {
		return genreAfricainEEnum;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public AfroshazamFactory getAfroshazamFactory() {
		return (AfroshazamFactory)getEFactoryInstance();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private boolean isCreated = false;

	/**
	 * Creates the meta-model objects for the package.  This method is
	 * guarded to have no affect on any invocation but its first.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void createPackageContents() {
		if (isCreated) return;
		isCreated = true;

		// Create classes and their features
		plateformeEClass = createEClass(PLATEFORME);
		createEReference(plateformeEClass, PLATEFORME__ARTISTES);
		createEReference(plateformeEClass, PLATEFORME__MORCEAUX);
		createEReference(plateformeEClass, PLATEFORME__SESSIONS);

		artisteEClass = createEClass(ARTISTE);
		createEAttribute(artisteEClass, ARTISTE__NOM);
		createEAttribute(artisteEClass, ARTISTE__PAYS_ORIGINE);

		morceauEClass = createEClass(MORCEAU);
		createEAttribute(morceauEClass, MORCEAU__TITRE);
		createEAttribute(morceauEClass, MORCEAU__DUREE_SECONDES);
		createEAttribute(morceauEClass, MORCEAU__EMPREINTE_AUDIO);
		createEAttribute(morceauEClass, MORCEAU__GENRE);
		createEReference(morceauEClass, MORCEAU__INTERPRETES);
		createEReference(morceauEClass, MORCEAU__PAROLES);
		createEOperation(morceauEClass, MORCEAU___DUREE_POSITIVE__DIAGNOSTICCHAIN_MAP);
		createEOperation(morceauEClass, MORCEAU___AU_MOINS_UN_INTERPRETE__DIAGNOSTICCHAIN_MAP);

		paroleEClass = createEClass(PAROLE);
		createEAttribute(paroleEClass, PAROLE__TEXTE);
		createEAttribute(paroleEClass, PAROLE__LANGUE);
		createEAttribute(paroleEClass, PAROLE__SECONDE_DEBUT);
		createEOperation(paroleEClass, PAROLE___SECONDE_DEBUT_VALIDE__DIAGNOSTICCHAIN_MAP);

		sessionReconnaissanceEClass = createEClass(SESSION_RECONNAISSANCE);
		createEAttribute(sessionReconnaissanceEClass, SESSION_RECONNAISSANCE__SCORE_CONFIANCE);
		createEAttribute(sessionReconnaissanceEClass, SESSION_RECONNAISSANCE__EXTRAIT_AUDIO);
		createEReference(sessionReconnaissanceEClass, SESSION_RECONNAISSANCE__MORCEAU_DETECTE);
		createEOperation(sessionReconnaissanceEClass, SESSION_RECONNAISSANCE___SCORE_VALIDE__DIAGNOSTICCHAIN_MAP);

		// Create enums
		genreAfricainEEnum = createEEnum(GENRE_AFRICAIN);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private boolean isInitialized = false;

	/**
	 * Complete the initialization of the package and its meta-model.  This
	 * method is guarded to have no affect on any invocation but its first.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void initializePackageContents() {
		if (isInitialized) return;
		isInitialized = true;

		// Initialize package
		setName(eNAME);
		setNsPrefix(eNS_PREFIX);
		setNsURI(eNS_URI);

		// Create type parameters

		// Set bounds for type parameters

		// Add supertypes to classes

		// Initialize classes, features, and operations; add parameters
		initEClass(plateformeEClass, Plateforme.class, "Plateforme", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEReference(getPlateforme_Artistes(), this.getArtiste(), null, "artistes", null, 0, -1, Plateforme.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getPlateforme_Morceaux(), this.getMorceau(), null, "morceaux", null, 0, -1, Plateforme.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getPlateforme_Sessions(), this.getSessionReconnaissance(), null, "sessions", null, 0, -1, Plateforme.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(artisteEClass, Artiste.class, "Artiste", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getArtiste_Nom(), ecorePackage.getEString(), "nom", null, 1, 1, Artiste.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getArtiste_PaysOrigine(), ecorePackage.getEString(), "paysOrigine", null, 1, 1, Artiste.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(morceauEClass, Morceau.class, "Morceau", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getMorceau_Titre(), ecorePackage.getEString(), "titre", null, 1, 1, Morceau.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getMorceau_DureeSecondes(), ecorePackage.getEInt(), "dureeSecondes", null, 1, 1, Morceau.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getMorceau_EmpreinteAudio(), ecorePackage.getEString(), "empreinteAudio", null, 1, 1, Morceau.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getMorceau_Genre(), this.getGenreAfricain(), "genre", null, 0, 1, Morceau.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getMorceau_Interpretes(), this.getArtiste(), null, "interpretes", null, 1, -1, Morceau.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getMorceau_Paroles(), this.getParole(), null, "paroles", null, 0, -1, Morceau.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		EOperation op = initEOperation(getMorceau__DureePositive__DiagnosticChain_Map(), ecorePackage.getEBoolean(), "dureePositive", 0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		EGenericType g1 = createEGenericType(ecorePackage.getEMap());
		EGenericType g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		op = initEOperation(getMorceau__AuMoinsUnInterprete__DiagnosticChain_Map(), ecorePackage.getEBoolean(), "auMoinsUnInterprete", 0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(ecorePackage.getEMap());
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		initEClass(paroleEClass, Parole.class, "Parole", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getParole_Texte(), ecorePackage.getEString(), "texte", null, 1, 1, Parole.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getParole_Langue(), ecorePackage.getEString(), "langue", null, 1, 1, Parole.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getParole_SecondeDebut(), ecorePackage.getEInt(), "secondeDebut", null, 1, 1, Parole.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		op = initEOperation(getParole__SecondeDebutValide__DiagnosticChain_Map(), ecorePackage.getEBoolean(), "secondeDebutValide", 0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(ecorePackage.getEMap());
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		initEClass(sessionReconnaissanceEClass, SessionReconnaissance.class, "SessionReconnaissance", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getSessionReconnaissance_ScoreConfiance(), ecorePackage.getEDouble(), "scoreConfiance", null, 1, 1, SessionReconnaissance.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getSessionReconnaissance_ExtraitAudio(), ecorePackage.getEString(), "extraitAudio", null, 1, 1, SessionReconnaissance.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getSessionReconnaissance_MorceauDetecte(), this.getMorceau(), null, "morceauDetecte", null, 1, 1, SessionReconnaissance.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		op = initEOperation(getSessionReconnaissance__ScoreValide__DiagnosticChain_Map(), ecorePackage.getEBoolean(), "scoreValide", 0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(ecorePackage.getEMap());
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		// Initialize enums and add enum literals
		initEEnum(genreAfricainEEnum, GenreAfricain.class, "GenreAfricain");
		addEEnumLiteral(genreAfricainEEnum, GenreAfricain.BIKUTSI);
		addEEnumLiteral(genreAfricainEEnum, GenreAfricain.MAKOSSA);
		addEEnumLiteral(genreAfricainEEnum, GenreAfricain.AFROBEATS);
		addEEnumLiteral(genreAfricainEEnum, GenreAfricain.AMAPIANO);
		addEEnumLiteral(genreAfricainEEnum, GenreAfricain.NDOMBOLO);
		addEEnumLiteral(genreAfricainEEnum, GenreAfricain.COUPE_DECALE);

		// Create resource
		createResource(eNS_URI);

		// Create annotations
		// http://www.eclipse.org/emf/2002/Ecore
		createEcoreAnnotations();
		// http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot
		createPivotAnnotations();
	}

	/**
	 * Initializes the annotations for <b>http://www.eclipse.org/emf/2002/Ecore</b>.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected void createEcoreAnnotations() {
		String source = "http://www.eclipse.org/emf/2002/Ecore";
		addAnnotation
		  (this,
		   source,
		   new String[] {
		   });
		addAnnotation
		  (morceauEClass,
		   source,
		   new String[] {
			   "constraints", "auMoinsUnInterprete"
		   });
		addAnnotation
		  (paroleEClass,
		   source,
		   new String[] {
			   "constraints", "secondeDebutValide"
		   });
		addAnnotation
		  (sessionReconnaissanceEClass,
		   source,
		   new String[] {
			   "constraints", "scoreValide"
		   });
	}

	/**
	 * Initializes the annotations for <b>http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot</b>.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected void createPivotAnnotations() {
		String source = "http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot";
		addAnnotation
		  (getMorceau__DureePositive__DiagnosticChain_Map(),
		   source,
		   new String[] {
			   "body", "self.dureeSecondes > 0"
		   });
		addAnnotation
		  (getMorceau__AuMoinsUnInterprete__DiagnosticChain_Map(),
		   source,
		   new String[] {
			   "body", "self.interpretes->notEmpty()"
		   });
		addAnnotation
		  (getParole__SecondeDebutValide__DiagnosticChain_Map(),
		   source,
		   new String[] {
			   "body", "self.secondeDebut >= 0"
		   });
		addAnnotation
		  (getSessionReconnaissance__ScoreValide__DiagnosticChain_Map(),
		   source,
		   new String[] {
			   "body", "self.scoreConfiance >= 0.0 and self.scoreConfiance <= 1.0"
		   });
	}

} //AfroshazamPackageImpl
