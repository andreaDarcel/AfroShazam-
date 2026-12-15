/**
 */
package afroshazam;

import org.eclipse.emf.ecore.EAttribute;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EEnum;
import org.eclipse.emf.ecore.EOperation;
import org.eclipse.emf.ecore.EPackage;
import org.eclipse.emf.ecore.EReference;

/**
 * <!-- begin-user-doc -->
 * The <b>Package</b> for the model.
 * It contains accessors for the meta objects to represent
 * <ul>
 *   <li>each class,</li>
 *   <li>each feature of each class,</li>
 *   <li>each operation of each class,</li>
 *   <li>each enum,</li>
 *   <li>and each data type</li>
 * </ul>
 * <!-- end-user-doc -->
 * @see afroshazam.AfroshazamFactory
 * @model kind="package"
 *        annotation="http://www.eclipse.org/emf/2002/Ecore"
 * @generated
 */
public interface AfroshazamPackage extends EPackage {
	/**
	 * The package name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNAME = "afroshazam";

	/**
	 * The package namespace URI.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNS_URI = "http://enspd.cm/afroshazam";

	/**
	 * The package namespace name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNS_PREFIX = "afroshazam";

	/**
	 * The singleton instance of the package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	AfroshazamPackage eINSTANCE = afroshazam.impl.AfroshazamPackageImpl.init();

	/**
	 * The meta object id for the '{@link afroshazam.impl.PlateformeImpl <em>Plateforme</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see afroshazam.impl.PlateformeImpl
	 * @see afroshazam.impl.AfroshazamPackageImpl#getPlateforme()
	 * @generated
	 */
	int PLATEFORME = 0;

	/**
	 * The feature id for the '<em><b>Artistes</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PLATEFORME__ARTISTES = 0;

	/**
	 * The feature id for the '<em><b>Morceaux</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PLATEFORME__MORCEAUX = 1;

	/**
	 * The feature id for the '<em><b>Sessions</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PLATEFORME__SESSIONS = 2;

	/**
	 * The number of structural features of the '<em>Plateforme</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PLATEFORME_FEATURE_COUNT = 3;

	/**
	 * The number of operations of the '<em>Plateforme</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PLATEFORME_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link afroshazam.impl.ArtisteImpl <em>Artiste</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see afroshazam.impl.ArtisteImpl
	 * @see afroshazam.impl.AfroshazamPackageImpl#getArtiste()
	 * @generated
	 */
	int ARTISTE = 1;

	/**
	 * The feature id for the '<em><b>Nom</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ARTISTE__NOM = 0;

	/**
	 * The feature id for the '<em><b>Pays Origine</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ARTISTE__PAYS_ORIGINE = 1;

	/**
	 * The number of structural features of the '<em>Artiste</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ARTISTE_FEATURE_COUNT = 2;

	/**
	 * The number of operations of the '<em>Artiste</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ARTISTE_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link afroshazam.impl.MorceauImpl <em>Morceau</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see afroshazam.impl.MorceauImpl
	 * @see afroshazam.impl.AfroshazamPackageImpl#getMorceau()
	 * @generated
	 */
	int MORCEAU = 2;

	/**
	 * The feature id for the '<em><b>Titre</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MORCEAU__TITRE = 0;

	/**
	 * The feature id for the '<em><b>Duree Secondes</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MORCEAU__DUREE_SECONDES = 1;

	/**
	 * The feature id for the '<em><b>Empreinte Audio</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MORCEAU__EMPREINTE_AUDIO = 2;

	/**
	 * The feature id for the '<em><b>Genre</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MORCEAU__GENRE = 3;

	/**
	 * The feature id for the '<em><b>Interpretes</b></em>' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MORCEAU__INTERPRETES = 4;

	/**
	 * The feature id for the '<em><b>Paroles</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MORCEAU__PAROLES = 5;

	/**
	 * The number of structural features of the '<em>Morceau</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MORCEAU_FEATURE_COUNT = 6;

	/**
	 * The operation id for the '<em>Duree Positive</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MORCEAU___DUREE_POSITIVE__DIAGNOSTICCHAIN_MAP = 0;

	/**
	 * The operation id for the '<em>Au Moins Un Interprete</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MORCEAU___AU_MOINS_UN_INTERPRETE__DIAGNOSTICCHAIN_MAP = 1;

	/**
	 * The number of operations of the '<em>Morceau</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MORCEAU_OPERATION_COUNT = 2;

	/**
	 * The meta object id for the '{@link afroshazam.impl.ParoleImpl <em>Parole</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see afroshazam.impl.ParoleImpl
	 * @see afroshazam.impl.AfroshazamPackageImpl#getParole()
	 * @generated
	 */
	int PAROLE = 3;

	/**
	 * The feature id for the '<em><b>Texte</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PAROLE__TEXTE = 0;

	/**
	 * The feature id for the '<em><b>Langue</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PAROLE__LANGUE = 1;

	/**
	 * The feature id for the '<em><b>Seconde Debut</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PAROLE__SECONDE_DEBUT = 2;

	/**
	 * The number of structural features of the '<em>Parole</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PAROLE_FEATURE_COUNT = 3;

	/**
	 * The operation id for the '<em>Seconde Debut Valide</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PAROLE___SECONDE_DEBUT_VALIDE__DIAGNOSTICCHAIN_MAP = 0;

	/**
	 * The number of operations of the '<em>Parole</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PAROLE_OPERATION_COUNT = 1;

	/**
	 * The meta object id for the '{@link afroshazam.impl.SessionReconnaissanceImpl <em>Session Reconnaissance</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see afroshazam.impl.SessionReconnaissanceImpl
	 * @see afroshazam.impl.AfroshazamPackageImpl#getSessionReconnaissance()
	 * @generated
	 */
	int SESSION_RECONNAISSANCE = 4;

	/**
	 * The feature id for the '<em><b>Score Confiance</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SESSION_RECONNAISSANCE__SCORE_CONFIANCE = 0;

	/**
	 * The feature id for the '<em><b>Extrait Audio</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SESSION_RECONNAISSANCE__EXTRAIT_AUDIO = 1;

	/**
	 * The feature id for the '<em><b>Morceau Detecte</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SESSION_RECONNAISSANCE__MORCEAU_DETECTE = 2;

	/**
	 * The number of structural features of the '<em>Session Reconnaissance</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SESSION_RECONNAISSANCE_FEATURE_COUNT = 3;

	/**
	 * The operation id for the '<em>Score Valide</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SESSION_RECONNAISSANCE___SCORE_VALIDE__DIAGNOSTICCHAIN_MAP = 0;

	/**
	 * The number of operations of the '<em>Session Reconnaissance</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SESSION_RECONNAISSANCE_OPERATION_COUNT = 1;

	/**
	 * The meta object id for the '{@link afroshazam.GenreAfricain <em>Genre Africain</em>}' enum.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see afroshazam.GenreAfricain
	 * @see afroshazam.impl.AfroshazamPackageImpl#getGenreAfricain()
	 * @generated
	 */
	int GENRE_AFRICAIN = 5;


	/**
	 * Returns the meta object for class '{@link afroshazam.Plateforme <em>Plateforme</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Plateforme</em>'.
	 * @see afroshazam.Plateforme
	 * @generated
	 */
	EClass getPlateforme();

	/**
	 * Returns the meta object for the containment reference list '{@link afroshazam.Plateforme#getArtistes <em>Artistes</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Artistes</em>'.
	 * @see afroshazam.Plateforme#getArtistes()
	 * @see #getPlateforme()
	 * @generated
	 */
	EReference getPlateforme_Artistes();

	/**
	 * Returns the meta object for the containment reference list '{@link afroshazam.Plateforme#getMorceaux <em>Morceaux</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Morceaux</em>'.
	 * @see afroshazam.Plateforme#getMorceaux()
	 * @see #getPlateforme()
	 * @generated
	 */
	EReference getPlateforme_Morceaux();

	/**
	 * Returns the meta object for the containment reference list '{@link afroshazam.Plateforme#getSessions <em>Sessions</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Sessions</em>'.
	 * @see afroshazam.Plateforme#getSessions()
	 * @see #getPlateforme()
	 * @generated
	 */
	EReference getPlateforme_Sessions();

	/**
	 * Returns the meta object for class '{@link afroshazam.Artiste <em>Artiste</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Artiste</em>'.
	 * @see afroshazam.Artiste
	 * @generated
	 */
	EClass getArtiste();

	/**
	 * Returns the meta object for the attribute '{@link afroshazam.Artiste#getNom <em>Nom</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Nom</em>'.
	 * @see afroshazam.Artiste#getNom()
	 * @see #getArtiste()
	 * @generated
	 */
	EAttribute getArtiste_Nom();

	/**
	 * Returns the meta object for the attribute '{@link afroshazam.Artiste#getPaysOrigine <em>Pays Origine</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Pays Origine</em>'.
	 * @see afroshazam.Artiste#getPaysOrigine()
	 * @see #getArtiste()
	 * @generated
	 */
	EAttribute getArtiste_PaysOrigine();

	/**
	 * Returns the meta object for class '{@link afroshazam.Morceau <em>Morceau</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Morceau</em>'.
	 * @see afroshazam.Morceau
	 * @generated
	 */
	EClass getMorceau();

	/**
	 * Returns the meta object for the attribute '{@link afroshazam.Morceau#getTitre <em>Titre</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Titre</em>'.
	 * @see afroshazam.Morceau#getTitre()
	 * @see #getMorceau()
	 * @generated
	 */
	EAttribute getMorceau_Titre();

	/**
	 * Returns the meta object for the attribute '{@link afroshazam.Morceau#getDureeSecondes <em>Duree Secondes</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Duree Secondes</em>'.
	 * @see afroshazam.Morceau#getDureeSecondes()
	 * @see #getMorceau()
	 * @generated
	 */
	EAttribute getMorceau_DureeSecondes();

	/**
	 * Returns the meta object for the attribute '{@link afroshazam.Morceau#getEmpreinteAudio <em>Empreinte Audio</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Empreinte Audio</em>'.
	 * @see afroshazam.Morceau#getEmpreinteAudio()
	 * @see #getMorceau()
	 * @generated
	 */
	EAttribute getMorceau_EmpreinteAudio();

	/**
	 * Returns the meta object for the attribute '{@link afroshazam.Morceau#getGenre <em>Genre</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Genre</em>'.
	 * @see afroshazam.Morceau#getGenre()
	 * @see #getMorceau()
	 * @generated
	 */
	EAttribute getMorceau_Genre();

	/**
	 * Returns the meta object for the reference list '{@link afroshazam.Morceau#getInterpretes <em>Interpretes</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference list '<em>Interpretes</em>'.
	 * @see afroshazam.Morceau#getInterpretes()
	 * @see #getMorceau()
	 * @generated
	 */
	EReference getMorceau_Interpretes();

	/**
	 * Returns the meta object for the containment reference list '{@link afroshazam.Morceau#getParoles <em>Paroles</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Paroles</em>'.
	 * @see afroshazam.Morceau#getParoles()
	 * @see #getMorceau()
	 * @generated
	 */
	EReference getMorceau_Paroles();

	/**
	 * Returns the meta object for the '{@link afroshazam.Morceau#dureePositive(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>Duree Positive</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Duree Positive</em>' operation.
	 * @see afroshazam.Morceau#dureePositive(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getMorceau__DureePositive__DiagnosticChain_Map();

	/**
	 * Returns the meta object for the '{@link afroshazam.Morceau#auMoinsUnInterprete(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>Au Moins Un Interprete</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Au Moins Un Interprete</em>' operation.
	 * @see afroshazam.Morceau#auMoinsUnInterprete(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getMorceau__AuMoinsUnInterprete__DiagnosticChain_Map();

	/**
	 * Returns the meta object for class '{@link afroshazam.Parole <em>Parole</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Parole</em>'.
	 * @see afroshazam.Parole
	 * @generated
	 */
	EClass getParole();

	/**
	 * Returns the meta object for the attribute '{@link afroshazam.Parole#getTexte <em>Texte</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Texte</em>'.
	 * @see afroshazam.Parole#getTexte()
	 * @see #getParole()
	 * @generated
	 */
	EAttribute getParole_Texte();

	/**
	 * Returns the meta object for the attribute '{@link afroshazam.Parole#getLangue <em>Langue</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Langue</em>'.
	 * @see afroshazam.Parole#getLangue()
	 * @see #getParole()
	 * @generated
	 */
	EAttribute getParole_Langue();

	/**
	 * Returns the meta object for the attribute '{@link afroshazam.Parole#getSecondeDebut <em>Seconde Debut</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Seconde Debut</em>'.
	 * @see afroshazam.Parole#getSecondeDebut()
	 * @see #getParole()
	 * @generated
	 */
	EAttribute getParole_SecondeDebut();

	/**
	 * Returns the meta object for the '{@link afroshazam.Parole#secondeDebutValide(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>Seconde Debut Valide</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Seconde Debut Valide</em>' operation.
	 * @see afroshazam.Parole#secondeDebutValide(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getParole__SecondeDebutValide__DiagnosticChain_Map();

	/**
	 * Returns the meta object for class '{@link afroshazam.SessionReconnaissance <em>Session Reconnaissance</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Session Reconnaissance</em>'.
	 * @see afroshazam.SessionReconnaissance
	 * @generated
	 */
	EClass getSessionReconnaissance();

	/**
	 * Returns the meta object for the attribute '{@link afroshazam.SessionReconnaissance#getScoreConfiance <em>Score Confiance</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Score Confiance</em>'.
	 * @see afroshazam.SessionReconnaissance#getScoreConfiance()
	 * @see #getSessionReconnaissance()
	 * @generated
	 */
	EAttribute getSessionReconnaissance_ScoreConfiance();

	/**
	 * Returns the meta object for the attribute '{@link afroshazam.SessionReconnaissance#getExtraitAudio <em>Extrait Audio</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Extrait Audio</em>'.
	 * @see afroshazam.SessionReconnaissance#getExtraitAudio()
	 * @see #getSessionReconnaissance()
	 * @generated
	 */
	EAttribute getSessionReconnaissance_ExtraitAudio();

	/**
	 * Returns the meta object for the reference '{@link afroshazam.SessionReconnaissance#getMorceauDetecte <em>Morceau Detecte</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference '<em>Morceau Detecte</em>'.
	 * @see afroshazam.SessionReconnaissance#getMorceauDetecte()
	 * @see #getSessionReconnaissance()
	 * @generated
	 */
	EReference getSessionReconnaissance_MorceauDetecte();

	/**
	 * Returns the meta object for the '{@link afroshazam.SessionReconnaissance#scoreValide(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>Score Valide</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Score Valide</em>' operation.
	 * @see afroshazam.SessionReconnaissance#scoreValide(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getSessionReconnaissance__ScoreValide__DiagnosticChain_Map();

	/**
	 * Returns the meta object for enum '{@link afroshazam.GenreAfricain <em>Genre Africain</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for enum '<em>Genre Africain</em>'.
	 * @see afroshazam.GenreAfricain
	 * @generated
	 */
	EEnum getGenreAfricain();

	/**
	 * Returns the factory that creates the instances of the model.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the factory that creates the instances of the model.
	 * @generated
	 */
	AfroshazamFactory getAfroshazamFactory();

	/**
	 * <!-- begin-user-doc -->
	 * Defines literals for the meta objects that represent
	 * <ul>
	 *   <li>each class,</li>
	 *   <li>each feature of each class,</li>
	 *   <li>each operation of each class,</li>
	 *   <li>each enum,</li>
	 *   <li>and each data type</li>
	 * </ul>
	 * <!-- end-user-doc -->
	 * @generated
	 */
	interface Literals {
		/**
		 * The meta object literal for the '{@link afroshazam.impl.PlateformeImpl <em>Plateforme</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see afroshazam.impl.PlateformeImpl
		 * @see afroshazam.impl.AfroshazamPackageImpl#getPlateforme()
		 * @generated
		 */
		EClass PLATEFORME = eINSTANCE.getPlateforme();

		/**
		 * The meta object literal for the '<em><b>Artistes</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference PLATEFORME__ARTISTES = eINSTANCE.getPlateforme_Artistes();

		/**
		 * The meta object literal for the '<em><b>Morceaux</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference PLATEFORME__MORCEAUX = eINSTANCE.getPlateforme_Morceaux();

		/**
		 * The meta object literal for the '<em><b>Sessions</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference PLATEFORME__SESSIONS = eINSTANCE.getPlateforme_Sessions();

		/**
		 * The meta object literal for the '{@link afroshazam.impl.ArtisteImpl <em>Artiste</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see afroshazam.impl.ArtisteImpl
		 * @see afroshazam.impl.AfroshazamPackageImpl#getArtiste()
		 * @generated
		 */
		EClass ARTISTE = eINSTANCE.getArtiste();

		/**
		 * The meta object literal for the '<em><b>Nom</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute ARTISTE__NOM = eINSTANCE.getArtiste_Nom();

		/**
		 * The meta object literal for the '<em><b>Pays Origine</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute ARTISTE__PAYS_ORIGINE = eINSTANCE.getArtiste_PaysOrigine();

		/**
		 * The meta object literal for the '{@link afroshazam.impl.MorceauImpl <em>Morceau</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see afroshazam.impl.MorceauImpl
		 * @see afroshazam.impl.AfroshazamPackageImpl#getMorceau()
		 * @generated
		 */
		EClass MORCEAU = eINSTANCE.getMorceau();

		/**
		 * The meta object literal for the '<em><b>Titre</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute MORCEAU__TITRE = eINSTANCE.getMorceau_Titre();

		/**
		 * The meta object literal for the '<em><b>Duree Secondes</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute MORCEAU__DUREE_SECONDES = eINSTANCE.getMorceau_DureeSecondes();

		/**
		 * The meta object literal for the '<em><b>Empreinte Audio</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute MORCEAU__EMPREINTE_AUDIO = eINSTANCE.getMorceau_EmpreinteAudio();

		/**
		 * The meta object literal for the '<em><b>Genre</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute MORCEAU__GENRE = eINSTANCE.getMorceau_Genre();

		/**
		 * The meta object literal for the '<em><b>Interpretes</b></em>' reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference MORCEAU__INTERPRETES = eINSTANCE.getMorceau_Interpretes();

		/**
		 * The meta object literal for the '<em><b>Paroles</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference MORCEAU__PAROLES = eINSTANCE.getMorceau_Paroles();

		/**
		 * The meta object literal for the '<em><b>Duree Positive</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation MORCEAU___DUREE_POSITIVE__DIAGNOSTICCHAIN_MAP = eINSTANCE.getMorceau__DureePositive__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '<em><b>Au Moins Un Interprete</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation MORCEAU___AU_MOINS_UN_INTERPRETE__DIAGNOSTICCHAIN_MAP = eINSTANCE.getMorceau__AuMoinsUnInterprete__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '{@link afroshazam.impl.ParoleImpl <em>Parole</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see afroshazam.impl.ParoleImpl
		 * @see afroshazam.impl.AfroshazamPackageImpl#getParole()
		 * @generated
		 */
		EClass PAROLE = eINSTANCE.getParole();

		/**
		 * The meta object literal for the '<em><b>Texte</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute PAROLE__TEXTE = eINSTANCE.getParole_Texte();

		/**
		 * The meta object literal for the '<em><b>Langue</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute PAROLE__LANGUE = eINSTANCE.getParole_Langue();

		/**
		 * The meta object literal for the '<em><b>Seconde Debut</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute PAROLE__SECONDE_DEBUT = eINSTANCE.getParole_SecondeDebut();

		/**
		 * The meta object literal for the '<em><b>Seconde Debut Valide</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation PAROLE___SECONDE_DEBUT_VALIDE__DIAGNOSTICCHAIN_MAP = eINSTANCE.getParole__SecondeDebutValide__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '{@link afroshazam.impl.SessionReconnaissanceImpl <em>Session Reconnaissance</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see afroshazam.impl.SessionReconnaissanceImpl
		 * @see afroshazam.impl.AfroshazamPackageImpl#getSessionReconnaissance()
		 * @generated
		 */
		EClass SESSION_RECONNAISSANCE = eINSTANCE.getSessionReconnaissance();

		/**
		 * The meta object literal for the '<em><b>Score Confiance</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute SESSION_RECONNAISSANCE__SCORE_CONFIANCE = eINSTANCE.getSessionReconnaissance_ScoreConfiance();

		/**
		 * The meta object literal for the '<em><b>Extrait Audio</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute SESSION_RECONNAISSANCE__EXTRAIT_AUDIO = eINSTANCE.getSessionReconnaissance_ExtraitAudio();

		/**
		 * The meta object literal for the '<em><b>Morceau Detecte</b></em>' reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference SESSION_RECONNAISSANCE__MORCEAU_DETECTE = eINSTANCE.getSessionReconnaissance_MorceauDetecte();

		/**
		 * The meta object literal for the '<em><b>Score Valide</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation SESSION_RECONNAISSANCE___SCORE_VALIDE__DIAGNOSTICCHAIN_MAP = eINSTANCE.getSessionReconnaissance__ScoreValide__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '{@link afroshazam.GenreAfricain <em>Genre Africain</em>}' enum.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see afroshazam.GenreAfricain
		 * @see afroshazam.impl.AfroshazamPackageImpl#getGenreAfricain()
		 * @generated
		 */
		EEnum GENRE_AFRICAIN = eINSTANCE.getGenreAfricain();

	}

} //AfroshazamPackage
