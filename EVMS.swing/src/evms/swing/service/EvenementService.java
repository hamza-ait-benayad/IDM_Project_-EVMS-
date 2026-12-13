package evms.swing.service;

import java.sql.SQLException;
import java.util.List;

import eVMS.Evenement;
import evms.swing.repository.EvenementRepository;

/** Business validation and persistence service for {@link Evenement}. */
public class EvenementService {
    private final EvenementRepository repository = new EvenementRepository();

    public List<Evenement> findAll() throws SQLException {
        return repository.findAll();
    }

    public void create(Evenement evenement) throws SQLException {
        validate(evenement);
        repository.save(evenement);
    }

    public void update(Evenement evenement) throws SQLException {
        validate(evenement);
        repository.update(evenement);
    }

    public void delete(int id) throws SQLException {
        repository.delete(id);
    }

    private void validate(Evenement e) {
        if (e == null) {
            throw new IllegalArgumentException("Evenement obligatoire.");
        }
        if (e.getId() <= 0) {
            throw new IllegalArgumentException("Identifiant invalide (doit etre > 0).");
        }
        if (e.getTitre() == null || e.getTitre().isBlank()) {
            throw new IllegalArgumentException("Le titre est obligatoire.");
        }
        if (e.getDateDebut() == null || e.getDateFin() == null) {
            throw new IllegalArgumentException("Les dates sont obligatoires.");
        }
        if (e.getDateFin().before(e.getDateDebut())) {
            throw new IllegalArgumentException("La date de fin doit etre posterieure a la date de debut.");
        }
        if (e.getEnseignant() == null || e.getLieu() == null) {
            throw new IllegalArgumentException("Enseignant et lieu obligatoires.");
        }
    }
}
