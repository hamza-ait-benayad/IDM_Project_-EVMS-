/**
 */
package eVMS.impl;

import eVMS.EVMS;
import eVMS.EVMSPackage;
import eVMS.Enseignant;
import eVMS.Evenement;
import eVMS.Inscription;
import eVMS.Lieu;
import eVMS.Participant;

import java.util.Collection;

import org.eclipse.emf.common.notify.NotificationChain;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.impl.MinimalEObjectImpl;

import org.eclipse.emf.ecore.util.EObjectContainmentEList;
import org.eclipse.emf.ecore.util.InternalEList;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>EVMS</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link eVMS.impl.EVMSImpl#getEnseignants <em>Enseignants</em>}</li>
 *   <li>{@link eVMS.impl.EVMSImpl#getEvenements <em>Evenements</em>}</li>
 *   <li>{@link eVMS.impl.EVMSImpl#getInscriptions <em>Inscriptions</em>}</li>
 *   <li>{@link eVMS.impl.EVMSImpl#getLieux <em>Lieux</em>}</li>
 *   <li>{@link eVMS.impl.EVMSImpl#getParticipants <em>Participants</em>}</li>
 * </ul>
 *
 * @generated
 */
public class EVMSImpl extends MinimalEObjectImpl.Container implements EVMS {
	/**
	 * The cached value of the '{@link #getEnseignants() <em>Enseignants</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getEnseignants()
	 * @generated
	 * @ordered
	 */
	protected EList<Enseignant> enseignants;

	/**
	 * The cached value of the '{@link #getEvenements() <em>Evenements</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getEvenements()
	 * @generated
	 * @ordered
	 */
	protected EList<Evenement> evenements;

	/**
	 * The cached value of the '{@link #getInscriptions() <em>Inscriptions</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getInscriptions()
	 * @generated
	 * @ordered
	 */
	protected EList<Inscription> inscriptions;

	/**
	 * The cached value of the '{@link #getLieux() <em>Lieux</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getLieux()
	 * @generated
	 * @ordered
	 */
	protected EList<Lieu> lieux;

	/**
	 * The cached value of the '{@link #getParticipants() <em>Participants</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getParticipants()
	 * @generated
	 * @ordered
	 */
	protected EList<Participant> participants;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected EVMSImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return EVMSPackage.Literals.EVMS;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<Enseignant> getEnseignants() {
		if (enseignants == null) {
			enseignants = new EObjectContainmentEList<Enseignant>(Enseignant.class, this,
					EVMSPackage.EVMS__ENSEIGNANTS);
		}
		return enseignants;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<Evenement> getEvenements() {
		if (evenements == null) {
			evenements = new EObjectContainmentEList<Evenement>(Evenement.class, this, EVMSPackage.EVMS__EVENEMENTS);
		}
		return evenements;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<Inscription> getInscriptions() {
		if (inscriptions == null) {
			inscriptions = new EObjectContainmentEList<Inscription>(Inscription.class, this,
					EVMSPackage.EVMS__INSCRIPTIONS);
		}
		return inscriptions;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<Lieu> getLieux() {
		if (lieux == null) {
			lieux = new EObjectContainmentEList<Lieu>(Lieu.class, this, EVMSPackage.EVMS__LIEUX);
		}
		return lieux;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<Participant> getParticipants() {
		if (participants == null) {
			participants = new EObjectContainmentEList<Participant>(Participant.class, this,
					EVMSPackage.EVMS__PARTICIPANTS);
		}
		return participants;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseRemove(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
		case EVMSPackage.EVMS__ENSEIGNANTS:
			return ((InternalEList<?>) getEnseignants()).basicRemove(otherEnd, msgs);
		case EVMSPackage.EVMS__EVENEMENTS:
			return ((InternalEList<?>) getEvenements()).basicRemove(otherEnd, msgs);
		case EVMSPackage.EVMS__INSCRIPTIONS:
			return ((InternalEList<?>) getInscriptions()).basicRemove(otherEnd, msgs);
		case EVMSPackage.EVMS__LIEUX:
			return ((InternalEList<?>) getLieux()).basicRemove(otherEnd, msgs);
		case EVMSPackage.EVMS__PARTICIPANTS:
			return ((InternalEList<?>) getParticipants()).basicRemove(otherEnd, msgs);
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
		case EVMSPackage.EVMS__ENSEIGNANTS:
			return getEnseignants();
		case EVMSPackage.EVMS__EVENEMENTS:
			return getEvenements();
		case EVMSPackage.EVMS__INSCRIPTIONS:
			return getInscriptions();
		case EVMSPackage.EVMS__LIEUX:
			return getLieux();
		case EVMSPackage.EVMS__PARTICIPANTS:
			return getParticipants();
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
		case EVMSPackage.EVMS__ENSEIGNANTS:
			getEnseignants().clear();
			getEnseignants().addAll((Collection<? extends Enseignant>) newValue);
			return;
		case EVMSPackage.EVMS__EVENEMENTS:
			getEvenements().clear();
			getEvenements().addAll((Collection<? extends Evenement>) newValue);
			return;
		case EVMSPackage.EVMS__INSCRIPTIONS:
			getInscriptions().clear();
			getInscriptions().addAll((Collection<? extends Inscription>) newValue);
			return;
		case EVMSPackage.EVMS__LIEUX:
			getLieux().clear();
			getLieux().addAll((Collection<? extends Lieu>) newValue);
			return;
		case EVMSPackage.EVMS__PARTICIPANTS:
			getParticipants().clear();
			getParticipants().addAll((Collection<? extends Participant>) newValue);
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
		case EVMSPackage.EVMS__ENSEIGNANTS:
			getEnseignants().clear();
			return;
		case EVMSPackage.EVMS__EVENEMENTS:
			getEvenements().clear();
			return;
		case EVMSPackage.EVMS__INSCRIPTIONS:
			getInscriptions().clear();
			return;
		case EVMSPackage.EVMS__LIEUX:
			getLieux().clear();
			return;
		case EVMSPackage.EVMS__PARTICIPANTS:
			getParticipants().clear();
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
		case EVMSPackage.EVMS__ENSEIGNANTS:
			return enseignants != null && !enseignants.isEmpty();
		case EVMSPackage.EVMS__EVENEMENTS:
			return evenements != null && !evenements.isEmpty();
		case EVMSPackage.EVMS__INSCRIPTIONS:
			return inscriptions != null && !inscriptions.isEmpty();
		case EVMSPackage.EVMS__LIEUX:
			return lieux != null && !lieux.isEmpty();
		case EVMSPackage.EVMS__PARTICIPANTS:
			return participants != null && !participants.isEmpty();
		}
		return super.eIsSet(featureID);
	}

} //EVMSImpl
