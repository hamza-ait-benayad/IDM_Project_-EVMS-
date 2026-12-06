/**
 */
package eVMS;

import org.eclipse.emf.ecore.EAttribute;
import org.eclipse.emf.ecore.EClass;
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
 * @see eVMS.EVMSFactory
 * @model kind="package"
 * @generated
 */
public interface EVMSPackage extends EPackage {
	/**
	 * The package name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNAME = "eVMS";

	/**
	 * The package namespace URI.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNS_URI = "http://www.example.org/eVMS";

	/**
	 * The package namespace name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNS_PREFIX = "eVMS";

	/**
	 * The singleton instance of the package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	EVMSPackage eINSTANCE = eVMS.impl.EVMSPackageImpl.init();

	/**
	 * The meta object id for the '{@link eVMS.impl.EnseignantImpl <em>Enseignant</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see eVMS.impl.EnseignantImpl
	 * @see eVMS.impl.EVMSPackageImpl#getEnseignant()
	 * @generated
	 */
	int ENSEIGNANT = 0;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ENSEIGNANT__ID = 0;

	/**
	 * The feature id for the '<em><b>Nom</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ENSEIGNANT__NOM = 1;

	/**
	 * The feature id for the '<em><b>Prenom</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ENSEIGNANT__PRENOM = 2;

	/**
	 * The feature id for the '<em><b>Email</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ENSEIGNANT__EMAIL = 3;

	/**
	 * The feature id for the '<em><b>Evenements</b></em>' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ENSEIGNANT__EVENEMENTS = 4;

	/**
	 * The number of structural features of the '<em>Enseignant</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ENSEIGNANT_FEATURE_COUNT = 5;

	/**
	 * The number of operations of the '<em>Enseignant</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ENSEIGNANT_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link eVMS.impl.EvenementImpl <em>Evenement</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see eVMS.impl.EvenementImpl
	 * @see eVMS.impl.EVMSPackageImpl#getEvenement()
	 * @generated
	 */
	int EVENEMENT = 1;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EVENEMENT__ID = 0;

	/**
	 * The feature id for the '<em><b>Titre</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EVENEMENT__TITRE = 1;

	/**
	 * The feature id for the '<em><b>Description</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EVENEMENT__DESCRIPTION = 2;

	/**
	 * The feature id for the '<em><b>Date Debut</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EVENEMENT__DATE_DEBUT = 3;

	/**
	 * The feature id for the '<em><b>Date Fin</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EVENEMENT__DATE_FIN = 4;

	/**
	 * The feature id for the '<em><b>Enseignant</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EVENEMENT__ENSEIGNANT = 5;

	/**
	 * The feature id for the '<em><b>Inscriptions</b></em>' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EVENEMENT__INSCRIPTIONS = 6;

	/**
	 * The feature id for the '<em><b>Lieu</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EVENEMENT__LIEU = 7;

	/**
	 * The number of structural features of the '<em>Evenement</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EVENEMENT_FEATURE_COUNT = 8;

	/**
	 * The number of operations of the '<em>Evenement</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EVENEMENT_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link eVMS.impl.ParticipantImpl <em>Participant</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see eVMS.impl.ParticipantImpl
	 * @see eVMS.impl.EVMSPackageImpl#getParticipant()
	 * @generated
	 */
	int PARTICIPANT = 2;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PARTICIPANT__ID = 0;

	/**
	 * The feature id for the '<em><b>Nom</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PARTICIPANT__NOM = 1;

	/**
	 * The feature id for the '<em><b>Prenom</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PARTICIPANT__PRENOM = 2;

	/**
	 * The feature id for the '<em><b>Email</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PARTICIPANT__EMAIL = 3;

	/**
	 * The feature id for the '<em><b>Inscriptions</b></em>' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PARTICIPANT__INSCRIPTIONS = 4;

	/**
	 * The number of structural features of the '<em>Participant</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PARTICIPANT_FEATURE_COUNT = 5;

	/**
	 * The number of operations of the '<em>Participant</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PARTICIPANT_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link eVMS.impl.InscriptionImpl <em>Inscription</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see eVMS.impl.InscriptionImpl
	 * @see eVMS.impl.EVMSPackageImpl#getInscription()
	 * @generated
	 */
	int INSCRIPTION = 3;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int INSCRIPTION__ID = 0;

	/**
	 * The feature id for the '<em><b>Date Inscription</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int INSCRIPTION__DATE_INSCRIPTION = 1;

	/**
	 * The feature id for the '<em><b>Statut</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int INSCRIPTION__STATUT = 2;

	/**
	 * The feature id for the '<em><b>Evenement</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int INSCRIPTION__EVENEMENT = 3;

	/**
	 * The feature id for the '<em><b>Participant</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int INSCRIPTION__PARTICIPANT = 4;

	/**
	 * The number of structural features of the '<em>Inscription</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int INSCRIPTION_FEATURE_COUNT = 5;

	/**
	 * The number of operations of the '<em>Inscription</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int INSCRIPTION_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link eVMS.impl.LieuImpl <em>Lieu</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see eVMS.impl.LieuImpl
	 * @see eVMS.impl.EVMSPackageImpl#getLieu()
	 * @generated
	 */
	int LIEU = 4;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LIEU__ID = 0;

	/**
	 * The feature id for the '<em><b>Nom</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LIEU__NOM = 1;

	/**
	 * The feature id for the '<em><b>Adresse</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LIEU__ADRESSE = 2;

	/**
	 * The feature id for the '<em><b>Capacite</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LIEU__CAPACITE = 3;

	/**
	 * The feature id for the '<em><b>Evenements</b></em>' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LIEU__EVENEMENTS = 4;

	/**
	 * The number of structural features of the '<em>Lieu</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LIEU_FEATURE_COUNT = 5;

	/**
	 * The number of operations of the '<em>Lieu</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LIEU_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link eVMS.impl.EVMSImpl <em>EVMS</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see eVMS.impl.EVMSImpl
	 * @see eVMS.impl.EVMSPackageImpl#getEVMS()
	 * @generated
	 */
	int EVMS = 5;

	/**
	 * The feature id for the '<em><b>Enseignants</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EVMS__ENSEIGNANTS = 0;

	/**
	 * The feature id for the '<em><b>Evenements</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EVMS__EVENEMENTS = 1;

	/**
	 * The feature id for the '<em><b>Inscriptions</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EVMS__INSCRIPTIONS = 2;

	/**
	 * The feature id for the '<em><b>Lieux</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EVMS__LIEUX = 3;

	/**
	 * The feature id for the '<em><b>Participants</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EVMS__PARTICIPANTS = 4;

	/**
	 * The number of structural features of the '<em>EVMS</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EVMS_FEATURE_COUNT = 5;

	/**
	 * The number of operations of the '<em>EVMS</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EVMS_OPERATION_COUNT = 0;

	/**
	 * Returns the meta object for class '{@link eVMS.Enseignant <em>Enseignant</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Enseignant</em>'.
	 * @see eVMS.Enseignant
	 * @generated
	 */
	EClass getEnseignant();

	/**
	 * Returns the meta object for the attribute '{@link eVMS.Enseignant#getId <em>Id</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Id</em>'.
	 * @see eVMS.Enseignant#getId()
	 * @see #getEnseignant()
	 * @generated
	 */
	EAttribute getEnseignant_Id();

	/**
	 * Returns the meta object for the attribute '{@link eVMS.Enseignant#getNom <em>Nom</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Nom</em>'.
	 * @see eVMS.Enseignant#getNom()
	 * @see #getEnseignant()
	 * @generated
	 */
	EAttribute getEnseignant_Nom();

	/**
	 * Returns the meta object for the attribute '{@link eVMS.Enseignant#getPrenom <em>Prenom</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Prenom</em>'.
	 * @see eVMS.Enseignant#getPrenom()
	 * @see #getEnseignant()
	 * @generated
	 */
	EAttribute getEnseignant_Prenom();

	/**
	 * Returns the meta object for the attribute '{@link eVMS.Enseignant#getEmail <em>Email</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Email</em>'.
	 * @see eVMS.Enseignant#getEmail()
	 * @see #getEnseignant()
	 * @generated
	 */
	EAttribute getEnseignant_Email();

	/**
	 * Returns the meta object for the reference list '{@link eVMS.Enseignant#getEvenements <em>Evenements</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference list '<em>Evenements</em>'.
	 * @see eVMS.Enseignant#getEvenements()
	 * @see #getEnseignant()
	 * @generated
	 */
	EReference getEnseignant_Evenements();

	/**
	 * Returns the meta object for class '{@link eVMS.Evenement <em>Evenement</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Evenement</em>'.
	 * @see eVMS.Evenement
	 * @generated
	 */
	EClass getEvenement();

	/**
	 * Returns the meta object for the attribute '{@link eVMS.Evenement#getId <em>Id</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Id</em>'.
	 * @see eVMS.Evenement#getId()
	 * @see #getEvenement()
	 * @generated
	 */
	EAttribute getEvenement_Id();

	/**
	 * Returns the meta object for the attribute '{@link eVMS.Evenement#getTitre <em>Titre</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Titre</em>'.
	 * @see eVMS.Evenement#getTitre()
	 * @see #getEvenement()
	 * @generated
	 */
	EAttribute getEvenement_Titre();

	/**
	 * Returns the meta object for the attribute '{@link eVMS.Evenement#getDescription <em>Description</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Description</em>'.
	 * @see eVMS.Evenement#getDescription()
	 * @see #getEvenement()
	 * @generated
	 */
	EAttribute getEvenement_Description();

	/**
	 * Returns the meta object for the attribute '{@link eVMS.Evenement#getDateDebut <em>Date Debut</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Date Debut</em>'.
	 * @see eVMS.Evenement#getDateDebut()
	 * @see #getEvenement()
	 * @generated
	 */
	EAttribute getEvenement_DateDebut();

	/**
	 * Returns the meta object for the attribute '{@link eVMS.Evenement#getDateFin <em>Date Fin</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Date Fin</em>'.
	 * @see eVMS.Evenement#getDateFin()
	 * @see #getEvenement()
	 * @generated
	 */
	EAttribute getEvenement_DateFin();

	/**
	 * Returns the meta object for the reference '{@link eVMS.Evenement#getEnseignant <em>Enseignant</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference '<em>Enseignant</em>'.
	 * @see eVMS.Evenement#getEnseignant()
	 * @see #getEvenement()
	 * @generated
	 */
	EReference getEvenement_Enseignant();

	/**
	 * Returns the meta object for the reference list '{@link eVMS.Evenement#getInscriptions <em>Inscriptions</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference list '<em>Inscriptions</em>'.
	 * @see eVMS.Evenement#getInscriptions()
	 * @see #getEvenement()
	 * @generated
	 */
	EReference getEvenement_Inscriptions();

	/**
	 * Returns the meta object for the reference '{@link eVMS.Evenement#getLieu <em>Lieu</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference '<em>Lieu</em>'.
	 * @see eVMS.Evenement#getLieu()
	 * @see #getEvenement()
	 * @generated
	 */
	EReference getEvenement_Lieu();

	/**
	 * Returns the meta object for class '{@link eVMS.Participant <em>Participant</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Participant</em>'.
	 * @see eVMS.Participant
	 * @generated
	 */
	EClass getParticipant();

	/**
	 * Returns the meta object for the attribute '{@link eVMS.Participant#getId <em>Id</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Id</em>'.
	 * @see eVMS.Participant#getId()
	 * @see #getParticipant()
	 * @generated
	 */
	EAttribute getParticipant_Id();

	/**
	 * Returns the meta object for the attribute '{@link eVMS.Participant#getNom <em>Nom</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Nom</em>'.
	 * @see eVMS.Participant#getNom()
	 * @see #getParticipant()
	 * @generated
	 */
	EAttribute getParticipant_Nom();

	/**
	 * Returns the meta object for the attribute '{@link eVMS.Participant#getPrenom <em>Prenom</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Prenom</em>'.
	 * @see eVMS.Participant#getPrenom()
	 * @see #getParticipant()
	 * @generated
	 */
	EAttribute getParticipant_Prenom();

	/**
	 * Returns the meta object for the attribute '{@link eVMS.Participant#getEmail <em>Email</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Email</em>'.
	 * @see eVMS.Participant#getEmail()
	 * @see #getParticipant()
	 * @generated
	 */
	EAttribute getParticipant_Email();

	/**
	 * Returns the meta object for the reference list '{@link eVMS.Participant#getInscriptions <em>Inscriptions</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference list '<em>Inscriptions</em>'.
	 * @see eVMS.Participant#getInscriptions()
	 * @see #getParticipant()
	 * @generated
	 */
	EReference getParticipant_Inscriptions();

	/**
	 * Returns the meta object for class '{@link eVMS.Inscription <em>Inscription</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Inscription</em>'.
	 * @see eVMS.Inscription
	 * @generated
	 */
	EClass getInscription();

	/**
	 * Returns the meta object for the attribute '{@link eVMS.Inscription#getId <em>Id</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Id</em>'.
	 * @see eVMS.Inscription#getId()
	 * @see #getInscription()
	 * @generated
	 */
	EAttribute getInscription_Id();

	/**
	 * Returns the meta object for the attribute '{@link eVMS.Inscription#getDateInscription <em>Date Inscription</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Date Inscription</em>'.
	 * @see eVMS.Inscription#getDateInscription()
	 * @see #getInscription()
	 * @generated
	 */
	EAttribute getInscription_DateInscription();

	/**
	 * Returns the meta object for the attribute '{@link eVMS.Inscription#getStatut <em>Statut</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Statut</em>'.
	 * @see eVMS.Inscription#getStatut()
	 * @see #getInscription()
	 * @generated
	 */
	EAttribute getInscription_Statut();

	/**
	 * Returns the meta object for the reference '{@link eVMS.Inscription#getEvenement <em>Evenement</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference '<em>Evenement</em>'.
	 * @see eVMS.Inscription#getEvenement()
	 * @see #getInscription()
	 * @generated
	 */
	EReference getInscription_Evenement();

	/**
	 * Returns the meta object for the reference '{@link eVMS.Inscription#getParticipant <em>Participant</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference '<em>Participant</em>'.
	 * @see eVMS.Inscription#getParticipant()
	 * @see #getInscription()
	 * @generated
	 */
	EReference getInscription_Participant();

	/**
	 * Returns the meta object for class '{@link eVMS.Lieu <em>Lieu</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Lieu</em>'.
	 * @see eVMS.Lieu
	 * @generated
	 */
	EClass getLieu();

	/**
	 * Returns the meta object for the attribute '{@link eVMS.Lieu#getId <em>Id</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Id</em>'.
	 * @see eVMS.Lieu#getId()
	 * @see #getLieu()
	 * @generated
	 */
	EAttribute getLieu_Id();

	/**
	 * Returns the meta object for the attribute '{@link eVMS.Lieu#getNom <em>Nom</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Nom</em>'.
	 * @see eVMS.Lieu#getNom()
	 * @see #getLieu()
	 * @generated
	 */
	EAttribute getLieu_Nom();

	/**
	 * Returns the meta object for the attribute '{@link eVMS.Lieu#getAdresse <em>Adresse</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Adresse</em>'.
	 * @see eVMS.Lieu#getAdresse()
	 * @see #getLieu()
	 * @generated
	 */
	EAttribute getLieu_Adresse();

	/**
	 * Returns the meta object for the attribute '{@link eVMS.Lieu#getCapacite <em>Capacite</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Capacite</em>'.
	 * @see eVMS.Lieu#getCapacite()
	 * @see #getLieu()
	 * @generated
	 */
	EAttribute getLieu_Capacite();

	/**
	 * Returns the meta object for the reference list '{@link eVMS.Lieu#getEvenements <em>Evenements</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference list '<em>Evenements</em>'.
	 * @see eVMS.Lieu#getEvenements()
	 * @see #getLieu()
	 * @generated
	 */
	EReference getLieu_Evenements();

	/**
	 * Returns the meta object for class '{@link eVMS.EVMS <em>EVMS</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>EVMS</em>'.
	 * @see eVMS.EVMS
	 * @generated
	 */
	EClass getEVMS();

	/**
	 * Returns the meta object for the containment reference list '{@link eVMS.EVMS#getEnseignants <em>Enseignants</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Enseignants</em>'.
	 * @see eVMS.EVMS#getEnseignants()
	 * @see #getEVMS()
	 * @generated
	 */
	EReference getEVMS_Enseignants();

	/**
	 * Returns the meta object for the containment reference list '{@link eVMS.EVMS#getEvenements <em>Evenements</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Evenements</em>'.
	 * @see eVMS.EVMS#getEvenements()
	 * @see #getEVMS()
	 * @generated
	 */
	EReference getEVMS_Evenements();

	/**
	 * Returns the meta object for the containment reference list '{@link eVMS.EVMS#getInscriptions <em>Inscriptions</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Inscriptions</em>'.
	 * @see eVMS.EVMS#getInscriptions()
	 * @see #getEVMS()
	 * @generated
	 */
	EReference getEVMS_Inscriptions();

	/**
	 * Returns the meta object for the containment reference list '{@link eVMS.EVMS#getLieux <em>Lieux</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Lieux</em>'.
	 * @see eVMS.EVMS#getLieux()
	 * @see #getEVMS()
	 * @generated
	 */
	EReference getEVMS_Lieux();

	/**
	 * Returns the meta object for the containment reference list '{@link eVMS.EVMS#getParticipants <em>Participants</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Participants</em>'.
	 * @see eVMS.EVMS#getParticipants()
	 * @see #getEVMS()
	 * @generated
	 */
	EReference getEVMS_Participants();

	/**
	 * Returns the factory that creates the instances of the model.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the factory that creates the instances of the model.
	 * @generated
	 */
	EVMSFactory getEVMSFactory();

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
		 * The meta object literal for the '{@link eVMS.impl.EnseignantImpl <em>Enseignant</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see eVMS.impl.EnseignantImpl
		 * @see eVMS.impl.EVMSPackageImpl#getEnseignant()
		 * @generated
		 */
		EClass ENSEIGNANT = eINSTANCE.getEnseignant();

		/**
		 * The meta object literal for the '<em><b>Id</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute ENSEIGNANT__ID = eINSTANCE.getEnseignant_Id();

		/**
		 * The meta object literal for the '<em><b>Nom</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute ENSEIGNANT__NOM = eINSTANCE.getEnseignant_Nom();

		/**
		 * The meta object literal for the '<em><b>Prenom</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute ENSEIGNANT__PRENOM = eINSTANCE.getEnseignant_Prenom();

		/**
		 * The meta object literal for the '<em><b>Email</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute ENSEIGNANT__EMAIL = eINSTANCE.getEnseignant_Email();

		/**
		 * The meta object literal for the '<em><b>Evenements</b></em>' reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference ENSEIGNANT__EVENEMENTS = eINSTANCE.getEnseignant_Evenements();

		/**
		 * The meta object literal for the '{@link eVMS.impl.EvenementImpl <em>Evenement</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see eVMS.impl.EvenementImpl
		 * @see eVMS.impl.EVMSPackageImpl#getEvenement()
		 * @generated
		 */
		EClass EVENEMENT = eINSTANCE.getEvenement();

		/**
		 * The meta object literal for the '<em><b>Id</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute EVENEMENT__ID = eINSTANCE.getEvenement_Id();

		/**
		 * The meta object literal for the '<em><b>Titre</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute EVENEMENT__TITRE = eINSTANCE.getEvenement_Titre();

		/**
		 * The meta object literal for the '<em><b>Description</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute EVENEMENT__DESCRIPTION = eINSTANCE.getEvenement_Description();

		/**
		 * The meta object literal for the '<em><b>Date Debut</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute EVENEMENT__DATE_DEBUT = eINSTANCE.getEvenement_DateDebut();

		/**
		 * The meta object literal for the '<em><b>Date Fin</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute EVENEMENT__DATE_FIN = eINSTANCE.getEvenement_DateFin();

		/**
		 * The meta object literal for the '<em><b>Enseignant</b></em>' reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference EVENEMENT__ENSEIGNANT = eINSTANCE.getEvenement_Enseignant();

		/**
		 * The meta object literal for the '<em><b>Inscriptions</b></em>' reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference EVENEMENT__INSCRIPTIONS = eINSTANCE.getEvenement_Inscriptions();

		/**
		 * The meta object literal for the '<em><b>Lieu</b></em>' reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference EVENEMENT__LIEU = eINSTANCE.getEvenement_Lieu();

		/**
		 * The meta object literal for the '{@link eVMS.impl.ParticipantImpl <em>Participant</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see eVMS.impl.ParticipantImpl
		 * @see eVMS.impl.EVMSPackageImpl#getParticipant()
		 * @generated
		 */
		EClass PARTICIPANT = eINSTANCE.getParticipant();

		/**
		 * The meta object literal for the '<em><b>Id</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute PARTICIPANT__ID = eINSTANCE.getParticipant_Id();

		/**
		 * The meta object literal for the '<em><b>Nom</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute PARTICIPANT__NOM = eINSTANCE.getParticipant_Nom();

		/**
		 * The meta object literal for the '<em><b>Prenom</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute PARTICIPANT__PRENOM = eINSTANCE.getParticipant_Prenom();

		/**
		 * The meta object literal for the '<em><b>Email</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute PARTICIPANT__EMAIL = eINSTANCE.getParticipant_Email();

		/**
		 * The meta object literal for the '<em><b>Inscriptions</b></em>' reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference PARTICIPANT__INSCRIPTIONS = eINSTANCE.getParticipant_Inscriptions();

		/**
		 * The meta object literal for the '{@link eVMS.impl.InscriptionImpl <em>Inscription</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see eVMS.impl.InscriptionImpl
		 * @see eVMS.impl.EVMSPackageImpl#getInscription()
		 * @generated
		 */
		EClass INSCRIPTION = eINSTANCE.getInscription();

		/**
		 * The meta object literal for the '<em><b>Id</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute INSCRIPTION__ID = eINSTANCE.getInscription_Id();

		/**
		 * The meta object literal for the '<em><b>Date Inscription</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute INSCRIPTION__DATE_INSCRIPTION = eINSTANCE.getInscription_DateInscription();

		/**
		 * The meta object literal for the '<em><b>Statut</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute INSCRIPTION__STATUT = eINSTANCE.getInscription_Statut();

		/**
		 * The meta object literal for the '<em><b>Evenement</b></em>' reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference INSCRIPTION__EVENEMENT = eINSTANCE.getInscription_Evenement();

		/**
		 * The meta object literal for the '<em><b>Participant</b></em>' reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference INSCRIPTION__PARTICIPANT = eINSTANCE.getInscription_Participant();

		/**
		 * The meta object literal for the '{@link eVMS.impl.LieuImpl <em>Lieu</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see eVMS.impl.LieuImpl
		 * @see eVMS.impl.EVMSPackageImpl#getLieu()
		 * @generated
		 */
		EClass LIEU = eINSTANCE.getLieu();

		/**
		 * The meta object literal for the '<em><b>Id</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute LIEU__ID = eINSTANCE.getLieu_Id();

		/**
		 * The meta object literal for the '<em><b>Nom</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute LIEU__NOM = eINSTANCE.getLieu_Nom();

		/**
		 * The meta object literal for the '<em><b>Adresse</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute LIEU__ADRESSE = eINSTANCE.getLieu_Adresse();

		/**
		 * The meta object literal for the '<em><b>Capacite</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute LIEU__CAPACITE = eINSTANCE.getLieu_Capacite();

		/**
		 * The meta object literal for the '<em><b>Evenements</b></em>' reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference LIEU__EVENEMENTS = eINSTANCE.getLieu_Evenements();

		/**
		 * The meta object literal for the '{@link eVMS.impl.EVMSImpl <em>EVMS</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see eVMS.impl.EVMSImpl
		 * @see eVMS.impl.EVMSPackageImpl#getEVMS()
		 * @generated
		 */
		EClass EVMS = eINSTANCE.getEVMS();

		/**
		 * The meta object literal for the '<em><b>Enseignants</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference EVMS__ENSEIGNANTS = eINSTANCE.getEVMS_Enseignants();

		/**
		 * The meta object literal for the '<em><b>Evenements</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference EVMS__EVENEMENTS = eINSTANCE.getEVMS_Evenements();

		/**
		 * The meta object literal for the '<em><b>Inscriptions</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference EVMS__INSCRIPTIONS = eINSTANCE.getEVMS_Inscriptions();

		/**
		 * The meta object literal for the '<em><b>Lieux</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference EVMS__LIEUX = eINSTANCE.getEVMS_Lieux();

		/**
		 * The meta object literal for the '<em><b>Participants</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference EVMS__PARTICIPANTS = eINSTANCE.getEVMS_Participants();

	}

} //EVMSPackage
