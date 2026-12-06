/**
 */
package eVMS;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>EVMS</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link eVMS.EVMS#getEnseignants <em>Enseignants</em>}</li>
 *   <li>{@link eVMS.EVMS#getEvenements <em>Evenements</em>}</li>
 *   <li>{@link eVMS.EVMS#getInscriptions <em>Inscriptions</em>}</li>
 *   <li>{@link eVMS.EVMS#getLieux <em>Lieux</em>}</li>
 *   <li>{@link eVMS.EVMS#getParticipants <em>Participants</em>}</li>
 * </ul>
 *
 * @see eVMS.EVMSPackage#getEVMS()
 * @model
 * @generated
 */
public interface EVMS extends EObject {
	/**
	 * Returns the value of the '<em><b>Enseignants</b></em>' containment reference list.
	 * The list contents are of type {@link eVMS.Enseignant}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Enseignants</em>' containment reference list.
	 * @see eVMS.EVMSPackage#getEVMS_Enseignants()
	 * @model containment="true"
	 * @generated
	 */
	EList<Enseignant> getEnseignants();

	/**
	 * Returns the value of the '<em><b>Evenements</b></em>' containment reference list.
	 * The list contents are of type {@link eVMS.Evenement}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Evenements</em>' containment reference list.
	 * @see eVMS.EVMSPackage#getEVMS_Evenements()
	 * @model containment="true"
	 * @generated
	 */
	EList<Evenement> getEvenements();

	/**
	 * Returns the value of the '<em><b>Inscriptions</b></em>' containment reference list.
	 * The list contents are of type {@link eVMS.Inscription}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Inscriptions</em>' containment reference list.
	 * @see eVMS.EVMSPackage#getEVMS_Inscriptions()
	 * @model containment="true"
	 * @generated
	 */
	EList<Inscription> getInscriptions();

	/**
	 * Returns the value of the '<em><b>Lieux</b></em>' containment reference list.
	 * The list contents are of type {@link eVMS.Lieu}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Lieux</em>' containment reference list.
	 * @see eVMS.EVMSPackage#getEVMS_Lieux()
	 * @model containment="true"
	 * @generated
	 */
	EList<Lieu> getLieux();

	/**
	 * Returns the value of the '<em><b>Participants</b></em>' containment reference list.
	 * The list contents are of type {@link eVMS.Participant}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Participants</em>' containment reference list.
	 * @see eVMS.EVMSPackage#getEVMS_Participants()
	 * @model containment="true"
	 * @generated
	 */
	EList<Participant> getParticipants();

} // EVMS
