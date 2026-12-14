/*******************************************************************************
 *************************************************************************
 * This code is 100% auto-generated
 * from:
 *   /org.enspd.afroshazam.model/model/Afroshazam.ecore
 * using:
 *   /org.enspd.afroshazam.model/model/Afroshazam.genmodel
 *   org.eclipse.ocl.examples.codegen.oclinecore.OCLinEcoreTables
 *
 * Do not edit it.
 *******************************************************************************/
package afroshazam;

// import afroshazam.AfroshazamPackage;
// import afroshazam.AfroshazamTables;
import org.eclipse.emf.ecore.EcorePackage;
import org.eclipse.ocl.pivot.ids.ClassId;
import org.eclipse.ocl.pivot.ids.CollectionTypeId;
import org.eclipse.ocl.pivot.ids.DataTypeId;
import org.eclipse.ocl.pivot.ids.EnumerationId;
import org.eclipse.ocl.pivot.ids.IdManager;
import org.eclipse.ocl.pivot.ids.NsURIPackageId;
import org.eclipse.ocl.pivot.ids.TypeId;
import org.eclipse.ocl.pivot.internal.library.ecore.EcoreExecutorEnumeration;
import org.eclipse.ocl.pivot.internal.library.ecore.EcoreExecutorEnumerationLiteral;
import org.eclipse.ocl.pivot.internal.library.ecore.EcoreExecutorPackage;
import org.eclipse.ocl.pivot.internal.library.ecore.EcoreExecutorProperty;
import org.eclipse.ocl.pivot.internal.library.ecore.EcoreExecutorType;
import org.eclipse.ocl.pivot.internal.library.ecore.EcoreLibraryOppositeProperty;
import org.eclipse.ocl.pivot.internal.library.executor.ExecutorFragment;
import org.eclipse.ocl.pivot.internal.library.executor.ExecutorOperation;
import org.eclipse.ocl.pivot.internal.library.executor.ExecutorProperty;
import org.eclipse.ocl.pivot.internal.library.executor.ExecutorPropertyWithImplementation;
import org.eclipse.ocl.pivot.internal.library.executor.ExecutorStandardLibrary;
import org.eclipse.ocl.pivot.oclstdlib.OCLstdlibTables;
import org.eclipse.ocl.pivot.utilities.AbstractTables;
import org.eclipse.ocl.pivot.utilities.ValueUtil;
import org.eclipse.ocl.pivot.values.IntegerValue;
import org.eclipse.ocl.pivot.values.RealValue;

/**
 * AfroshazamTables provides the dispatch tables for the afroshazam for use by the OCL dispatcher.
 *
 * In order to ensure correct static initialization, a top level class element must be accessed
 * before any nested class element. Therefore an access to PACKAGE.getClass() is recommended.
 */
public class AfroshazamTables extends AbstractTables
{
	static {
		Init.initStart();
	}

	/**
	 *	The package descriptor for the package.
	 */
	public static final EcoreExecutorPackage PACKAGE = new EcoreExecutorPackage(AfroshazamPackage.eINSTANCE);

	/**
	 *	The library of all packages and types.
	 */
	public static final ExecutorStandardLibrary LIBRARY = OCLstdlibTables.LIBRARY;

	/**
	 *	Constants used by auto-generated code.
	 */
	public static final /*@NonInvalid*/ NsURIPackageId PACKid_http_c_s_s_enspd_cm_s_afroshazam = IdManager.getNsURIPackageId("http://enspd.cm/afroshazam", null, AfroshazamPackage.eINSTANCE);
	public static final /*@NonInvalid*/ NsURIPackageId PACKid_http_c_s_s_www_eclipse_org_s_emf_s_2002_s_Ecore = IdManager.getNsURIPackageId("http://www.eclipse.org/emf/2002/Ecore", null, EcorePackage.eINSTANCE);
	public static final /*@NonInvalid*/ ClassId CLSSid_Artiste = AfroshazamTables.PACKid_http_c_s_s_enspd_cm_s_afroshazam.getClassId("Artiste", 0);
	public static final /*@NonInvalid*/ ClassId CLSSid_Morceau = AfroshazamTables.PACKid_http_c_s_s_enspd_cm_s_afroshazam.getClassId("Morceau", 0);
	public static final /*@NonInvalid*/ ClassId CLSSid_Parole = AfroshazamTables.PACKid_http_c_s_s_enspd_cm_s_afroshazam.getClassId("Parole", 0);
	public static final /*@NonInvalid*/ ClassId CLSSid_Plateforme = AfroshazamTables.PACKid_http_c_s_s_enspd_cm_s_afroshazam.getClassId("Plateforme", 0);
	public static final /*@NonInvalid*/ ClassId CLSSid_SessionReconnaissance = AfroshazamTables.PACKid_http_c_s_s_enspd_cm_s_afroshazam.getClassId("SessionReconnaissance", 0);
	public static final /*@NonInvalid*/ DataTypeId DATAid_EDouble = AfroshazamTables.PACKid_http_c_s_s_www_eclipse_org_s_emf_s_2002_s_Ecore.getDataTypeId("EDouble", 0);
	public static final /*@NonInvalid*/ DataTypeId DATAid_EInt = AfroshazamTables.PACKid_http_c_s_s_www_eclipse_org_s_emf_s_2002_s_Ecore.getDataTypeId("EInt", 0);
	public static final /*@NonInvalid*/ EnumerationId ENUMid_GenreAfricain = AfroshazamTables.PACKid_http_c_s_s_enspd_cm_s_afroshazam.getEnumerationId("GenreAfricain");
	public static final /*@NonInvalid*/ IntegerValue INT_0 = ValueUtil.integerValueOf("0");
	public static final /*@NonInvalid*/ RealValue REA_0_0 = ValueUtil.realValueOf("0.0");
	public static final /*@NonInvalid*/ RealValue REA_1_0 = ValueUtil.realValueOf("1.0");
	public static final /*@NonInvalid*/ CollectionTypeId BAG_CLSSid_Morceau = TypeId.BAG.getSpecializedId(AfroshazamTables.CLSSid_Morceau, false, ValueUtil.ZERO_VALUE, ValueUtil.UNLIMITED_VALUE);
	public static final /*@NonInvalid*/ CollectionTypeId BAG_CLSSid_SessionReconnaissance = TypeId.BAG.getSpecializedId(AfroshazamTables.CLSSid_SessionReconnaissance, false, ValueUtil.ZERO_VALUE, ValueUtil.UNLIMITED_VALUE);
	public static final /*@NonInvalid*/ CollectionTypeId ORD_CLSSid_Artiste = TypeId.ORDERED_SET.getSpecializedId(AfroshazamTables.CLSSid_Artiste, true, ValueUtil.ZERO_VALUE, ValueUtil.UNLIMITED_VALUE);
	public static final /*@NonInvalid*/ CollectionTypeId ORD_CLSSid_Artiste_0 = TypeId.ORDERED_SET.getSpecializedId(AfroshazamTables.CLSSid_Artiste, true, ValueUtil.ONE_VALUE, ValueUtil.UNLIMITED_VALUE);
	public static final /*@NonInvalid*/ CollectionTypeId ORD_CLSSid_Morceau = TypeId.ORDERED_SET.getSpecializedId(AfroshazamTables.CLSSid_Morceau, true, ValueUtil.ZERO_VALUE, ValueUtil.UNLIMITED_VALUE);
	public static final /*@NonInvalid*/ CollectionTypeId ORD_CLSSid_Parole = TypeId.ORDERED_SET.getSpecializedId(AfroshazamTables.CLSSid_Parole, true, ValueUtil.ZERO_VALUE, ValueUtil.UNLIMITED_VALUE);
	public static final /*@NonInvalid*/ CollectionTypeId ORD_CLSSid_SessionReconnaissance = TypeId.ORDERED_SET.getSpecializedId(AfroshazamTables.CLSSid_SessionReconnaissance, true, ValueUtil.ZERO_VALUE, ValueUtil.UNLIMITED_VALUE);

	/**
	 *	The type parameters for templated types and operations.
	 */
	public static class TypeParameters {
		static {
			Init.initStart();
			AfroshazamTables.init();
		}

		static {
			Init.initEnd();
		}

		/**
		 * Force initialization of the fields of AfroshazamTables::TypeParameters and all preceding sub-packages.
		 */
		public static void init() {}
	}

	/**
	 *	The type descriptors for each type.
	 */
	public static class Types {
		static {
			Init.initStart();
			TypeParameters.init();
		}

		public static final EcoreExecutorType _Artiste = new EcoreExecutorType(AfroshazamPackage.Literals.ARTISTE, PACKAGE, 0);
		public static final EcoreExecutorEnumeration _GenreAfricain = new EcoreExecutorEnumeration(AfroshazamPackage.Literals.GENRE_AFRICAIN, PACKAGE, 0);
		public static final EcoreExecutorType _Morceau = new EcoreExecutorType(AfroshazamPackage.Literals.MORCEAU, PACKAGE, 0);
		public static final EcoreExecutorType _Parole = new EcoreExecutorType(AfroshazamPackage.Literals.PAROLE, PACKAGE, 0);
		public static final EcoreExecutorType _Plateforme = new EcoreExecutorType(AfroshazamPackage.Literals.PLATEFORME, PACKAGE, 0);
		public static final EcoreExecutorType _SessionReconnaissance = new EcoreExecutorType(AfroshazamPackage.Literals.SESSION_RECONNAISSANCE, PACKAGE, 0);

		private static final EcoreExecutorType /*@NonNull*/ [] types = {
			_Artiste,
			_GenreAfricain,
			_Morceau,
			_Parole,
			_Plateforme,
			_SessionReconnaissance
		};

		/*
		 *	Install the type descriptors in the package descriptor.
		 */
		static {
			PACKAGE.init(LIBRARY, types);
			Init.initEnd();
		}

		/**
		 * Force initialization of the fields of AfroshazamTables::Types and all preceding sub-packages.
		 */
		public static void init() {}
	}

	/**
	 *	The fragment descriptors for the local elements of each type and its supertypes.
	 */
	public static class Fragments {
		static {
			Init.initStart();
			Types.init();
		}

		private static final ExecutorFragment _Artiste__Artiste = new ExecutorFragment(Types._Artiste, AfroshazamTables.Types._Artiste);
		private static final ExecutorFragment _Artiste__OclAny = new ExecutorFragment(Types._Artiste, OCLstdlibTables.Types._OclAny);
		private static final ExecutorFragment _Artiste__OclElement = new ExecutorFragment(Types._Artiste, OCLstdlibTables.Types._OclElement);

		private static final ExecutorFragment _GenreAfricain__GenreAfricain = new ExecutorFragment(Types._GenreAfricain, AfroshazamTables.Types._GenreAfricain);
		private static final ExecutorFragment _GenreAfricain__OclAny = new ExecutorFragment(Types._GenreAfricain, OCLstdlibTables.Types._OclAny);
		private static final ExecutorFragment _GenreAfricain__OclElement = new ExecutorFragment(Types._GenreAfricain, OCLstdlibTables.Types._OclElement);
		private static final ExecutorFragment _GenreAfricain__OclEnumeration = new ExecutorFragment(Types._GenreAfricain, OCLstdlibTables.Types._OclEnumeration);
		private static final ExecutorFragment _GenreAfricain__OclType = new ExecutorFragment(Types._GenreAfricain, OCLstdlibTables.Types._OclType);

		private static final ExecutorFragment _Morceau__Morceau = new ExecutorFragment(Types._Morceau, AfroshazamTables.Types._Morceau);
		private static final ExecutorFragment _Morceau__OclAny = new ExecutorFragment(Types._Morceau, OCLstdlibTables.Types._OclAny);
		private static final ExecutorFragment _Morceau__OclElement = new ExecutorFragment(Types._Morceau, OCLstdlibTables.Types._OclElement);

		private static final ExecutorFragment _Parole__OclAny = new ExecutorFragment(Types._Parole, OCLstdlibTables.Types._OclAny);
		private static final ExecutorFragment _Parole__OclElement = new ExecutorFragment(Types._Parole, OCLstdlibTables.Types._OclElement);
		private static final ExecutorFragment _Parole__Parole = new ExecutorFragment(Types._Parole, AfroshazamTables.Types._Parole);

		private static final ExecutorFragment _Plateforme__OclAny = new ExecutorFragment(Types._Plateforme, OCLstdlibTables.Types._OclAny);
		private static final ExecutorFragment _Plateforme__OclElement = new ExecutorFragment(Types._Plateforme, OCLstdlibTables.Types._OclElement);
		private static final ExecutorFragment _Plateforme__Plateforme = new ExecutorFragment(Types._Plateforme, AfroshazamTables.Types._Plateforme);

		private static final ExecutorFragment _SessionReconnaissance__OclAny = new ExecutorFragment(Types._SessionReconnaissance, OCLstdlibTables.Types._OclAny);
		private static final ExecutorFragment _SessionReconnaissance__OclElement = new ExecutorFragment(Types._SessionReconnaissance, OCLstdlibTables.Types._OclElement);
		private static final ExecutorFragment _SessionReconnaissance__SessionReconnaissance = new ExecutorFragment(Types._SessionReconnaissance, AfroshazamTables.Types._SessionReconnaissance);

		static {
			Init.initEnd();
		}

		/**
		 * Force initialization of the fields of AfroshazamTables::Fragments and all preceding sub-packages.
		 */
		public static void init() {}
	}

	/**
	 *	The parameter lists shared by operations.
	 *
	 * @noextend This class is not intended to be subclassed by clients.
	 * @noinstantiate This class is not intended to be instantiated by clients.
	 * @noreference This class is not intended to be referenced by clients.
	 */
	public static class Parameters {
		static {
			Init.initStart();
			Fragments.init();
		}

		static {
			Init.initEnd();
		}

		/**
		 * Force initialization of the fields of AfroshazamTables::Parameters and all preceding sub-packages.
		 */
		public static void init() {}
	}

	/**
	 *	The operation descriptors for each operation of each type.
	 *
	 * @noextend This class is not intended to be subclassed by clients.
	 * @noinstantiate This class is not intended to be instantiated by clients.
	 * @noreference This class is not intended to be referenced by clients.
	 */
	public static class Operations {
		static {
			Init.initStart();
			Parameters.init();
		}

		static {
			Init.initEnd();
		}

		/**
		 * Force initialization of the fields of AfroshazamTables::Operations and all preceding sub-packages.
		 */
		public static void init() {}
	}

	/**
	 *	The property descriptors for each property of each type.
	 *
	 * @noextend This class is not intended to be subclassed by clients.
	 * @noinstantiate This class is not intended to be instantiated by clients.
	 * @noreference This class is not intended to be referenced by clients.
	 */
	public static class Properties {
		static {
			Init.initStart();
			Operations.init();
		}

		public static final ExecutorProperty _Artiste__nom = new EcoreExecutorProperty(AfroshazamPackage.Literals.ARTISTE__NOM, Types._Artiste, 0);
		public static final ExecutorProperty _Artiste__paysOrigine = new EcoreExecutorProperty(AfroshazamPackage.Literals.ARTISTE__PAYS_ORIGINE, Types._Artiste, 1);
		public static final ExecutorProperty _Artiste__Morceau__interpretes = new ExecutorPropertyWithImplementation("Morceau", Types._Artiste, 2, new EcoreLibraryOppositeProperty(AfroshazamPackage.Literals.MORCEAU__INTERPRETES));
		public static final ExecutorProperty _Artiste__Plateforme__artistes = new ExecutorPropertyWithImplementation("Plateforme", Types._Artiste, 3, new EcoreLibraryOppositeProperty(AfroshazamPackage.Literals.PLATEFORME__ARTISTES));

		public static final ExecutorProperty _Morceau__dureeSecondes = new EcoreExecutorProperty(AfroshazamPackage.Literals.MORCEAU__DUREE_SECONDES, Types._Morceau, 0);
		public static final ExecutorProperty _Morceau__empreinteAudio = new EcoreExecutorProperty(AfroshazamPackage.Literals.MORCEAU__EMPREINTE_AUDIO, Types._Morceau, 1);
		public static final ExecutorProperty _Morceau__genre = new EcoreExecutorProperty(AfroshazamPackage.Literals.MORCEAU__GENRE, Types._Morceau, 2);
		public static final ExecutorProperty _Morceau__interpretes = new EcoreExecutorProperty(AfroshazamPackage.Literals.MORCEAU__INTERPRETES, Types._Morceau, 3);
		public static final ExecutorProperty _Morceau__paroles = new EcoreExecutorProperty(AfroshazamPackage.Literals.MORCEAU__PAROLES, Types._Morceau, 4);
		public static final ExecutorProperty _Morceau__titre = new EcoreExecutorProperty(AfroshazamPackage.Literals.MORCEAU__TITRE, Types._Morceau, 5);
		public static final ExecutorProperty _Morceau__Plateforme__morceaux = new ExecutorPropertyWithImplementation("Plateforme", Types._Morceau, 6, new EcoreLibraryOppositeProperty(AfroshazamPackage.Literals.PLATEFORME__MORCEAUX));
		public static final ExecutorProperty _Morceau__SessionReconnaissance__morceauDetecte = new ExecutorPropertyWithImplementation("SessionReconnaissance", Types._Morceau, 7, new EcoreLibraryOppositeProperty(AfroshazamPackage.Literals.SESSION_RECONNAISSANCE__MORCEAU_DETECTE));

		public static final ExecutorProperty _Parole__langue = new EcoreExecutorProperty(AfroshazamPackage.Literals.PAROLE__LANGUE, Types._Parole, 0);
		public static final ExecutorProperty _Parole__secondeDebut = new EcoreExecutorProperty(AfroshazamPackage.Literals.PAROLE__SECONDE_DEBUT, Types._Parole, 1);
		public static final ExecutorProperty _Parole__texte = new EcoreExecutorProperty(AfroshazamPackage.Literals.PAROLE__TEXTE, Types._Parole, 2);
		public static final ExecutorProperty _Parole__Morceau__paroles = new ExecutorPropertyWithImplementation("Morceau", Types._Parole, 3, new EcoreLibraryOppositeProperty(AfroshazamPackage.Literals.MORCEAU__PAROLES));

		public static final ExecutorProperty _Plateforme__artistes = new EcoreExecutorProperty(AfroshazamPackage.Literals.PLATEFORME__ARTISTES, Types._Plateforme, 0);
		public static final ExecutorProperty _Plateforme__morceaux = new EcoreExecutorProperty(AfroshazamPackage.Literals.PLATEFORME__MORCEAUX, Types._Plateforme, 1);
		public static final ExecutorProperty _Plateforme__sessions = new EcoreExecutorProperty(AfroshazamPackage.Literals.PLATEFORME__SESSIONS, Types._Plateforme, 2);

		public static final ExecutorProperty _SessionReconnaissance__extraitAudio = new EcoreExecutorProperty(AfroshazamPackage.Literals.SESSION_RECONNAISSANCE__EXTRAIT_AUDIO, Types._SessionReconnaissance, 0);
		public static final ExecutorProperty _SessionReconnaissance__morceauDetecte = new EcoreExecutorProperty(AfroshazamPackage.Literals.SESSION_RECONNAISSANCE__MORCEAU_DETECTE, Types._SessionReconnaissance, 1);
		public static final ExecutorProperty _SessionReconnaissance__scoreConfiance = new EcoreExecutorProperty(AfroshazamPackage.Literals.SESSION_RECONNAISSANCE__SCORE_CONFIANCE, Types._SessionReconnaissance, 2);
		public static final ExecutorProperty _SessionReconnaissance__Plateforme__sessions = new ExecutorPropertyWithImplementation("Plateforme", Types._SessionReconnaissance, 3, new EcoreLibraryOppositeProperty(AfroshazamPackage.Literals.PLATEFORME__SESSIONS));
		static {
			Init.initEnd();
		}

		/**
		 * Force initialization of the fields of AfroshazamTables::Properties and all preceding sub-packages.
		 */
		public static void init() {}
	}

	/**
	 *	The fragments for all base types in depth order: OclAny first, OclSelf last.
	 */
	public static class TypeFragments {
		static {
			Init.initStart();
			Properties.init();
		}

		private static final ExecutorFragment /*@NonNull*/ [] _Artiste =
			{
				Fragments._Artiste__OclAny /* 0 */,
				Fragments._Artiste__OclElement /* 1 */,
				Fragments._Artiste__Artiste /* 2 */
			};
		private static final int /*@NonNull*/ [] __Artiste = { 1,1,1 };

		private static final ExecutorFragment /*@NonNull*/ [] _GenreAfricain =
			{
				Fragments._GenreAfricain__OclAny /* 0 */,
				Fragments._GenreAfricain__OclElement /* 1 */,
				Fragments._GenreAfricain__OclType /* 2 */,
				Fragments._GenreAfricain__OclEnumeration /* 3 */,
				Fragments._GenreAfricain__GenreAfricain /* 4 */
			};
		private static final int /*@NonNull*/ [] __GenreAfricain = { 1,1,1,1,1 };

		private static final ExecutorFragment /*@NonNull*/ [] _Morceau =
			{
				Fragments._Morceau__OclAny /* 0 */,
				Fragments._Morceau__OclElement /* 1 */,
				Fragments._Morceau__Morceau /* 2 */
			};
		private static final int /*@NonNull*/ [] __Morceau = { 1,1,1 };

		private static final ExecutorFragment /*@NonNull*/ [] _Parole =
			{
				Fragments._Parole__OclAny /* 0 */,
				Fragments._Parole__OclElement /* 1 */,
				Fragments._Parole__Parole /* 2 */
			};
		private static final int /*@NonNull*/ [] __Parole = { 1,1,1 };

		private static final ExecutorFragment /*@NonNull*/ [] _Plateforme =
			{
				Fragments._Plateforme__OclAny /* 0 */,
				Fragments._Plateforme__OclElement /* 1 */,
				Fragments._Plateforme__Plateforme /* 2 */
			};
		private static final int /*@NonNull*/ [] __Plateforme = { 1,1,1 };

		private static final ExecutorFragment /*@NonNull*/ [] _SessionReconnaissance =
			{
				Fragments._SessionReconnaissance__OclAny /* 0 */,
				Fragments._SessionReconnaissance__OclElement /* 1 */,
				Fragments._SessionReconnaissance__SessionReconnaissance /* 2 */
			};
		private static final int /*@NonNull*/ [] __SessionReconnaissance = { 1,1,1 };

		/**
		 *	Install the fragment descriptors in the class descriptors.
		 */
		static {
			Types._Artiste.initFragments(_Artiste, __Artiste);
			Types._GenreAfricain.initFragments(_GenreAfricain, __GenreAfricain);
			Types._Morceau.initFragments(_Morceau, __Morceau);
			Types._Parole.initFragments(_Parole, __Parole);
			Types._Plateforme.initFragments(_Plateforme, __Plateforme);
			Types._SessionReconnaissance.initFragments(_SessionReconnaissance, __SessionReconnaissance);

			Init.initEnd();
		}

		/**
		 * Force initialization of the fields of AfroshazamTables::TypeFragments and all preceding sub-packages.
		 */
		public static void init() {}
	}

	/**
	 *	The lists of local operations or local operation overrides for each fragment of each type.
	 */
	public static class FragmentOperations {
		static {
			Init.initStart();
			TypeFragments.init();
		}

		private static final ExecutorOperation /*@NonNull*/ [] _Artiste__Artiste = {};
		private static final ExecutorOperation /*@NonNull*/ [] _Artiste__OclAny = {
			OCLstdlibTables.Operations._OclAny___lt__gt_ /* _'<>'(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny___eq_ /* _'='(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny__oclAsSet /* oclAsSet() */,
			OCLstdlibTables.Operations._OclAny__oclAsType /* oclAsType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInState /* oclIsInState(OclState[?]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInvalid /* oclIsInvalid() */,
			OCLstdlibTables.Operations._OclAny__oclIsKindOf /* oclIsKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsNew /* oclIsNew() */,
			OCLstdlibTables.Operations._OclAny__oclIsTypeOf /* oclIsTypeOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsUndefined /* oclIsUndefined() */,
			OCLstdlibTables.Operations._OclAny__0_oclLog /* oclLog() */,
			OCLstdlibTables.Operations._OclAny__1_oclLog /* oclLog(String[1]) */,
			OCLstdlibTables.Operations._OclAny__oclType /* oclType() */,
			OCLstdlibTables.Operations._OclAny__oclTypes /* oclTypes() */,
			OCLstdlibTables.Operations._OclAny__toString /* toString() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _Artiste__OclElement = {
			OCLstdlibTables.Operations._OclElement__allInstances /* allInstances(Integer[1]) */,
			OCLstdlibTables.Operations._OclElement__oclAsModelType /* oclAsModelType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclBase /* oclBase() */,
			OCLstdlibTables.Operations._OclElement__1_oclBase /* oclBase(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclContainer /* oclContainer() */,
			OCLstdlibTables.Operations._OclElement__oclContents /* oclContents() */,
			OCLstdlibTables.Operations._OclElement__oclExtension /* oclExtension(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclExtensions /* oclExtensions() */,
			OCLstdlibTables.Operations._OclElement__1_oclExtensions /* oclExtensions(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__oclIsModelKindOf /* oclIsModelKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclModelType /* oclModelType() */,
			OCLstdlibTables.Operations._OclElement__oclModelTypes /* oclModelTypes() */
		};

		private static final ExecutorOperation /*@NonNull*/ [] _GenreAfricain__GenreAfricain = {};
		private static final ExecutorOperation /*@NonNull*/ [] _GenreAfricain__OclAny = {
			OCLstdlibTables.Operations._OclAny___lt__gt_ /* _'<>'(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny___eq_ /* _'='(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny__oclAsSet /* oclAsSet() */,
			OCLstdlibTables.Operations._OclAny__oclAsType /* oclAsType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInState /* oclIsInState(OclState[?]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInvalid /* oclIsInvalid() */,
			OCLstdlibTables.Operations._OclAny__oclIsKindOf /* oclIsKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsNew /* oclIsNew() */,
			OCLstdlibTables.Operations._OclAny__oclIsTypeOf /* oclIsTypeOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsUndefined /* oclIsUndefined() */,
			OCLstdlibTables.Operations._OclAny__0_oclLog /* oclLog() */,
			OCLstdlibTables.Operations._OclAny__1_oclLog /* oclLog(String[1]) */,
			OCLstdlibTables.Operations._OclAny__oclType /* oclType() */,
			OCLstdlibTables.Operations._OclAny__oclTypes /* oclTypes() */,
			OCLstdlibTables.Operations._OclAny__toString /* toString() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _GenreAfricain__OclElement = {
			OCLstdlibTables.Operations._OclEnumeration__allInstances /* allInstances(Integer[1]) */,
			OCLstdlibTables.Operations._OclElement__oclAsModelType /* oclAsModelType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclBase /* oclBase() */,
			OCLstdlibTables.Operations._OclElement__1_oclBase /* oclBase(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclContainer /* oclContainer() */,
			OCLstdlibTables.Operations._OclElement__oclContents /* oclContents() */,
			OCLstdlibTables.Operations._OclElement__oclExtension /* oclExtension(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclExtensions /* oclExtensions() */,
			OCLstdlibTables.Operations._OclElement__1_oclExtensions /* oclExtensions(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__oclIsModelKindOf /* oclIsModelKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclModelType /* oclModelType() */,
			OCLstdlibTables.Operations._OclElement__oclModelTypes /* oclModelTypes() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _GenreAfricain__OclEnumeration = {
			OCLstdlibTables.Operations._OclEnumeration__allInstances /* allInstances(Integer[1]) */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _GenreAfricain__OclType = {
			OCLstdlibTables.Operations._OclType__conformsTo /* conformsTo(OclType[?]) */
		};

		private static final ExecutorOperation /*@NonNull*/ [] _Morceau__Morceau = {};
		private static final ExecutorOperation /*@NonNull*/ [] _Morceau__OclAny = {
			OCLstdlibTables.Operations._OclAny___lt__gt_ /* _'<>'(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny___eq_ /* _'='(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny__oclAsSet /* oclAsSet() */,
			OCLstdlibTables.Operations._OclAny__oclAsType /* oclAsType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInState /* oclIsInState(OclState[?]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInvalid /* oclIsInvalid() */,
			OCLstdlibTables.Operations._OclAny__oclIsKindOf /* oclIsKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsNew /* oclIsNew() */,
			OCLstdlibTables.Operations._OclAny__oclIsTypeOf /* oclIsTypeOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsUndefined /* oclIsUndefined() */,
			OCLstdlibTables.Operations._OclAny__0_oclLog /* oclLog() */,
			OCLstdlibTables.Operations._OclAny__1_oclLog /* oclLog(String[1]) */,
			OCLstdlibTables.Operations._OclAny__oclType /* oclType() */,
			OCLstdlibTables.Operations._OclAny__oclTypes /* oclTypes() */,
			OCLstdlibTables.Operations._OclAny__toString /* toString() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _Morceau__OclElement = {
			OCLstdlibTables.Operations._OclElement__allInstances /* allInstances(Integer[1]) */,
			OCLstdlibTables.Operations._OclElement__oclAsModelType /* oclAsModelType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclBase /* oclBase() */,
			OCLstdlibTables.Operations._OclElement__1_oclBase /* oclBase(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclContainer /* oclContainer() */,
			OCLstdlibTables.Operations._OclElement__oclContents /* oclContents() */,
			OCLstdlibTables.Operations._OclElement__oclExtension /* oclExtension(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclExtensions /* oclExtensions() */,
			OCLstdlibTables.Operations._OclElement__1_oclExtensions /* oclExtensions(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__oclIsModelKindOf /* oclIsModelKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclModelType /* oclModelType() */,
			OCLstdlibTables.Operations._OclElement__oclModelTypes /* oclModelTypes() */
		};

		private static final ExecutorOperation /*@NonNull*/ [] _Parole__Parole = {};
		private static final ExecutorOperation /*@NonNull*/ [] _Parole__OclAny = {
			OCLstdlibTables.Operations._OclAny___lt__gt_ /* _'<>'(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny___eq_ /* _'='(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny__oclAsSet /* oclAsSet() */,
			OCLstdlibTables.Operations._OclAny__oclAsType /* oclAsType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInState /* oclIsInState(OclState[?]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInvalid /* oclIsInvalid() */,
			OCLstdlibTables.Operations._OclAny__oclIsKindOf /* oclIsKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsNew /* oclIsNew() */,
			OCLstdlibTables.Operations._OclAny__oclIsTypeOf /* oclIsTypeOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsUndefined /* oclIsUndefined() */,
			OCLstdlibTables.Operations._OclAny__0_oclLog /* oclLog() */,
			OCLstdlibTables.Operations._OclAny__1_oclLog /* oclLog(String[1]) */,
			OCLstdlibTables.Operations._OclAny__oclType /* oclType() */,
			OCLstdlibTables.Operations._OclAny__oclTypes /* oclTypes() */,
			OCLstdlibTables.Operations._OclAny__toString /* toString() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _Parole__OclElement = {
			OCLstdlibTables.Operations._OclElement__allInstances /* allInstances(Integer[1]) */,
			OCLstdlibTables.Operations._OclElement__oclAsModelType /* oclAsModelType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclBase /* oclBase() */,
			OCLstdlibTables.Operations._OclElement__1_oclBase /* oclBase(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclContainer /* oclContainer() */,
			OCLstdlibTables.Operations._OclElement__oclContents /* oclContents() */,
			OCLstdlibTables.Operations._OclElement__oclExtension /* oclExtension(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclExtensions /* oclExtensions() */,
			OCLstdlibTables.Operations._OclElement__1_oclExtensions /* oclExtensions(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__oclIsModelKindOf /* oclIsModelKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclModelType /* oclModelType() */,
			OCLstdlibTables.Operations._OclElement__oclModelTypes /* oclModelTypes() */
		};

		private static final ExecutorOperation /*@NonNull*/ [] _Plateforme__Plateforme = {};
		private static final ExecutorOperation /*@NonNull*/ [] _Plateforme__OclAny = {
			OCLstdlibTables.Operations._OclAny___lt__gt_ /* _'<>'(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny___eq_ /* _'='(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny__oclAsSet /* oclAsSet() */,
			OCLstdlibTables.Operations._OclAny__oclAsType /* oclAsType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInState /* oclIsInState(OclState[?]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInvalid /* oclIsInvalid() */,
			OCLstdlibTables.Operations._OclAny__oclIsKindOf /* oclIsKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsNew /* oclIsNew() */,
			OCLstdlibTables.Operations._OclAny__oclIsTypeOf /* oclIsTypeOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsUndefined /* oclIsUndefined() */,
			OCLstdlibTables.Operations._OclAny__0_oclLog /* oclLog() */,
			OCLstdlibTables.Operations._OclAny__1_oclLog /* oclLog(String[1]) */,
			OCLstdlibTables.Operations._OclAny__oclType /* oclType() */,
			OCLstdlibTables.Operations._OclAny__oclTypes /* oclTypes() */,
			OCLstdlibTables.Operations._OclAny__toString /* toString() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _Plateforme__OclElement = {
			OCLstdlibTables.Operations._OclElement__allInstances /* allInstances(Integer[1]) */,
			OCLstdlibTables.Operations._OclElement__oclAsModelType /* oclAsModelType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclBase /* oclBase() */,
			OCLstdlibTables.Operations._OclElement__1_oclBase /* oclBase(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclContainer /* oclContainer() */,
			OCLstdlibTables.Operations._OclElement__oclContents /* oclContents() */,
			OCLstdlibTables.Operations._OclElement__oclExtension /* oclExtension(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclExtensions /* oclExtensions() */,
			OCLstdlibTables.Operations._OclElement__1_oclExtensions /* oclExtensions(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__oclIsModelKindOf /* oclIsModelKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclModelType /* oclModelType() */,
			OCLstdlibTables.Operations._OclElement__oclModelTypes /* oclModelTypes() */
		};

		private static final ExecutorOperation /*@NonNull*/ [] _SessionReconnaissance__SessionReconnaissance = {};
		private static final ExecutorOperation /*@NonNull*/ [] _SessionReconnaissance__OclAny = {
			OCLstdlibTables.Operations._OclAny___lt__gt_ /* _'<>'(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny___eq_ /* _'='(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny__oclAsSet /* oclAsSet() */,
			OCLstdlibTables.Operations._OclAny__oclAsType /* oclAsType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInState /* oclIsInState(OclState[?]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInvalid /* oclIsInvalid() */,
			OCLstdlibTables.Operations._OclAny__oclIsKindOf /* oclIsKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsNew /* oclIsNew() */,
			OCLstdlibTables.Operations._OclAny__oclIsTypeOf /* oclIsTypeOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsUndefined /* oclIsUndefined() */,
			OCLstdlibTables.Operations._OclAny__0_oclLog /* oclLog() */,
			OCLstdlibTables.Operations._OclAny__1_oclLog /* oclLog(String[1]) */,
			OCLstdlibTables.Operations._OclAny__oclType /* oclType() */,
			OCLstdlibTables.Operations._OclAny__oclTypes /* oclTypes() */,
			OCLstdlibTables.Operations._OclAny__toString /* toString() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _SessionReconnaissance__OclElement = {
			OCLstdlibTables.Operations._OclElement__allInstances /* allInstances(Integer[1]) */,
			OCLstdlibTables.Operations._OclElement__oclAsModelType /* oclAsModelType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclBase /* oclBase() */,
			OCLstdlibTables.Operations._OclElement__1_oclBase /* oclBase(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclContainer /* oclContainer() */,
			OCLstdlibTables.Operations._OclElement__oclContents /* oclContents() */,
			OCLstdlibTables.Operations._OclElement__oclExtension /* oclExtension(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclExtensions /* oclExtensions() */,
			OCLstdlibTables.Operations._OclElement__1_oclExtensions /* oclExtensions(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__oclIsModelKindOf /* oclIsModelKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclModelType /* oclModelType() */,
			OCLstdlibTables.Operations._OclElement__oclModelTypes /* oclModelTypes() */
		};

		/*
		 *	Install the operation descriptors in the fragment descriptors.
		 */
		static {
			Fragments._Artiste__Artiste.initOperations(_Artiste__Artiste);
			Fragments._Artiste__OclAny.initOperations(_Artiste__OclAny);
			Fragments._Artiste__OclElement.initOperations(_Artiste__OclElement);

			Fragments._GenreAfricain__GenreAfricain.initOperations(_GenreAfricain__GenreAfricain);
			Fragments._GenreAfricain__OclAny.initOperations(_GenreAfricain__OclAny);
			Fragments._GenreAfricain__OclElement.initOperations(_GenreAfricain__OclElement);
			Fragments._GenreAfricain__OclEnumeration.initOperations(_GenreAfricain__OclEnumeration);
			Fragments._GenreAfricain__OclType.initOperations(_GenreAfricain__OclType);

			Fragments._Morceau__Morceau.initOperations(_Morceau__Morceau);
			Fragments._Morceau__OclAny.initOperations(_Morceau__OclAny);
			Fragments._Morceau__OclElement.initOperations(_Morceau__OclElement);

			Fragments._Parole__OclAny.initOperations(_Parole__OclAny);
			Fragments._Parole__OclElement.initOperations(_Parole__OclElement);
			Fragments._Parole__Parole.initOperations(_Parole__Parole);

			Fragments._Plateforme__OclAny.initOperations(_Plateforme__OclAny);
			Fragments._Plateforme__OclElement.initOperations(_Plateforme__OclElement);
			Fragments._Plateforme__Plateforme.initOperations(_Plateforme__Plateforme);

			Fragments._SessionReconnaissance__OclAny.initOperations(_SessionReconnaissance__OclAny);
			Fragments._SessionReconnaissance__OclElement.initOperations(_SessionReconnaissance__OclElement);
			Fragments._SessionReconnaissance__SessionReconnaissance.initOperations(_SessionReconnaissance__SessionReconnaissance);

			Init.initEnd();
		}

		/**
		 * Force initialization of the fields of AfroshazamTables::FragmentOperations and all preceding sub-packages.
		 */
		public static void init() {}
	}

	/**
	 *	The lists of local properties for the local fragment of each type.
	 */
	public static class FragmentProperties {
		static {
			Init.initStart();
			FragmentOperations.init();
		}

		private static final ExecutorProperty /*@NonNull*/ [] _Artiste = {
			AfroshazamTables.Properties._Artiste__nom,
			OCLstdlibTables.Properties._OclElement__oclContainer,
			OCLstdlibTables.Properties._OclElement__oclContents,
			AfroshazamTables.Properties._Artiste__paysOrigine
		};

		private static final ExecutorProperty /*@NonNull*/ [] _GenreAfricain = {
			OCLstdlibTables.Properties._OclElement__oclContainer,
			OCLstdlibTables.Properties._OclElement__oclContents
		};

		private static final ExecutorProperty /*@NonNull*/ [] _Morceau = {
			AfroshazamTables.Properties._Morceau__dureeSecondes,
			AfroshazamTables.Properties._Morceau__empreinteAudio,
			AfroshazamTables.Properties._Morceau__genre,
			AfroshazamTables.Properties._Morceau__interpretes,
			OCLstdlibTables.Properties._OclElement__oclContainer,
			OCLstdlibTables.Properties._OclElement__oclContents,
			AfroshazamTables.Properties._Morceau__paroles,
			AfroshazamTables.Properties._Morceau__titre
		};

		private static final ExecutorProperty /*@NonNull*/ [] _Parole = {
			AfroshazamTables.Properties._Parole__langue,
			OCLstdlibTables.Properties._OclElement__oclContainer,
			OCLstdlibTables.Properties._OclElement__oclContents,
			AfroshazamTables.Properties._Parole__secondeDebut,
			AfroshazamTables.Properties._Parole__texte
		};

		private static final ExecutorProperty /*@NonNull*/ [] _Plateforme = {
			AfroshazamTables.Properties._Plateforme__artistes,
			AfroshazamTables.Properties._Plateforme__morceaux,
			OCLstdlibTables.Properties._OclElement__oclContainer,
			OCLstdlibTables.Properties._OclElement__oclContents,
			AfroshazamTables.Properties._Plateforme__sessions
		};

		private static final ExecutorProperty /*@NonNull*/ [] _SessionReconnaissance = {
			AfroshazamTables.Properties._SessionReconnaissance__extraitAudio,
			AfroshazamTables.Properties._SessionReconnaissance__morceauDetecte,
			OCLstdlibTables.Properties._OclElement__oclContainer,
			OCLstdlibTables.Properties._OclElement__oclContents,
			AfroshazamTables.Properties._SessionReconnaissance__scoreConfiance
		};

		/**
		 *	Install the property descriptors in the fragment descriptors.
		 */
		static {
			Fragments._Artiste__Artiste.initProperties(_Artiste);
			Fragments._GenreAfricain__GenreAfricain.initProperties(_GenreAfricain);
			Fragments._Morceau__Morceau.initProperties(_Morceau);
			Fragments._Parole__Parole.initProperties(_Parole);
			Fragments._Plateforme__Plateforme.initProperties(_Plateforme);
			Fragments._SessionReconnaissance__SessionReconnaissance.initProperties(_SessionReconnaissance);

			Init.initEnd();
		}

		/**
		 * Force initialization of the fields of AfroshazamTables::FragmentProperties and all preceding sub-packages.
		 */
		public static void init() {}
	}

	/**
	 *	The lists of enumeration literals for each enumeration.
	 */
	public static class EnumerationLiterals {
		static {
			Init.initStart();
			FragmentProperties.init();
		}

		public static final EcoreExecutorEnumerationLiteral _GenreAfricain__BIKUTSI = new EcoreExecutorEnumerationLiteral(AfroshazamPackage.Literals.GENRE_AFRICAIN.getEEnumLiteral("BIKUTSI"), Types._GenreAfricain, 0);
		public static final EcoreExecutorEnumerationLiteral _GenreAfricain__MAKOSSA = new EcoreExecutorEnumerationLiteral(AfroshazamPackage.Literals.GENRE_AFRICAIN.getEEnumLiteral("MAKOSSA"), Types._GenreAfricain, 1);
		public static final EcoreExecutorEnumerationLiteral _GenreAfricain__AFROBEATS = new EcoreExecutorEnumerationLiteral(AfroshazamPackage.Literals.GENRE_AFRICAIN.getEEnumLiteral("AFROBEATS"), Types._GenreAfricain, 2);
		public static final EcoreExecutorEnumerationLiteral _GenreAfricain__AMAPIANO = new EcoreExecutorEnumerationLiteral(AfroshazamPackage.Literals.GENRE_AFRICAIN.getEEnumLiteral("AMAPIANO"), Types._GenreAfricain, 3);
		public static final EcoreExecutorEnumerationLiteral _GenreAfricain__NDOMBOLO = new EcoreExecutorEnumerationLiteral(AfroshazamPackage.Literals.GENRE_AFRICAIN.getEEnumLiteral("NDOMBOLO"), Types._GenreAfricain, 4);
		public static final EcoreExecutorEnumerationLiteral _GenreAfricain__COUPE_DECALE = new EcoreExecutorEnumerationLiteral(AfroshazamPackage.Literals.GENRE_AFRICAIN.getEEnumLiteral("COUPE_DECALE"), Types._GenreAfricain, 5);
		private static final EcoreExecutorEnumerationLiteral /*@NonNull*/ [] _GenreAfricain = {
			_GenreAfricain__BIKUTSI,
			_GenreAfricain__MAKOSSA,
			_GenreAfricain__AFROBEATS,
			_GenreAfricain__AMAPIANO,
			_GenreAfricain__NDOMBOLO,
			_GenreAfricain__COUPE_DECALE
		};

		/**
		 *	Install the enumeration literals in the enumerations.
		 */
		static {
			Types._GenreAfricain.initLiterals(_GenreAfricain);

			Init.initEnd();
		}

		/**
		 * Force initialization of the fields of AfroshazamTables::EnumerationLiterals and all preceding sub-packages.
		 */
		public static void init() {}
	}

	/**
	 * The multiple packages above avoid problems with the Java 65536 byte limit but introduce a difficulty in ensuring that
	 * static construction occurs in the disciplined order of the packages when construction may start in any of the packages.
	 * The problem is resolved by ensuring that the static construction of each package first initializes its immediate predecessor.
	 * On completion of predecessor initialization, the residual packages are initialized by starting an initialization in the last package.
	 * This class maintains a count so that the various predecessors can distinguish whether they are the starting point and so
	 * ensure that residual construction occurs just once after all predecessors.
	 */
	private static class Init {
		/**
		 * Counter of nested static constructions. On return to zero residual construction starts. -ve once residual construction started.
		 */
		private static int initCount = 0;

		/**
		 * Invoked at the start of a static construction to defer residual construction until primary constructions complete.
		 */
		private static void initStart() {
			if (initCount >= 0) {
				initCount++;
			}
		}

		/**
		 * Invoked at the end of a static construction to activate residual construction once primary constructions complete.
		 */
		private static void initEnd() {
			if (initCount > 0) {
				if (--initCount == 0) {
					initCount = -1;
					EnumerationLiterals.init();
				}
			}
		}
	}

	static {
		Init.initEnd();
	}

	/*
	 * Force initialization of outer fields. Inner fields are lazily initialized.
	 */
	public static void init() {
		new AfroshazamTables();
	}

	private AfroshazamTables() {
		super(AfroshazamPackage.eNS_URI);
	}
}
