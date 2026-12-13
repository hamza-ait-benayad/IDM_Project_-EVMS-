package evms.swing.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import eVMS.EVMSFactory;
import eVMS.Enseignant;
import eVMS.Evenement;
import eVMS.Lieu;
import evms.swing.config.DatabaseConnection;

/** JDBC repository for CRUD operations on {@link Evenement} entities. */
public class EvenementRepository {

    public List<Evenement> findAll() throws SQLException {
        List<Evenement> evenements = new ArrayList<>();
        String sql = """
                SELECT e.id, e.titre, e.description, e.date_debut, e.date_fin,
                       e.enseignant_id, en.nom AS enseignant_nom, en.prenom AS enseignant_prenom,
                       e.lieu_id, l.nom AS lieu_nom
                FROM evenement e
                JOIN enseignant en ON e.enseignant_id = en.id
                JOIN lieu l ON e.lieu_id = l.id
                ORDER BY e.id
                """;
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Evenement evenement = EVMSFactory.eINSTANCE.createEvenement();
                evenement.setId(rs.getInt("id"));
                evenement.setTitre(rs.getString("titre"));
                evenement.setDescription(rs.getString("description"));
                evenement.setDateDebut(parseDate(rs.getString("date_debut")));
                evenement.setDateFin(parseDate(rs.getString("date_fin")));

                Enseignant enseignant = EVMSFactory.eINSTANCE.createEnseignant();
                enseignant.setId(rs.getInt("enseignant_id"));
                enseignant.setNom(rs.getString("enseignant_nom"));
                enseignant.setPrenom(rs.getString("enseignant_prenom"));

                Lieu lieu = EVMSFactory.eINSTANCE.createLieu();
                lieu.setId(rs.getInt("lieu_id"));
                lieu.setNom(rs.getString("lieu_nom"));

                evenement.setEnseignant(enseignant);
                evenement.setLieu(lieu);
                evenements.add(evenement);
            }
        }
        return evenements;
    }

    public void save(Evenement evenement) throws SQLException {
        String sql = """
                INSERT INTO evenement (id, titre, description, date_debut, date_fin, enseignant_id, lieu_id)
                VALUES (?, ?, ?, ?, ?, ?, ?)
                """;
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, evenement.getId());
            ps.setString(2, evenement.getTitre());
            ps.setString(3, evenement.getDescription());
            ps.setString(4, formatDate(evenement.getDateDebut()));
            ps.setString(5, formatDate(evenement.getDateFin()));
            ps.setInt(6, evenement.getEnseignant().getId());
            ps.setInt(7, evenement.getLieu().getId());
            ps.executeUpdate();
        }
    }

    public void update(Evenement evenement) throws SQLException {
        String sql = """
                UPDATE evenement
                SET titre = ?, description = ?, date_debut = ?, date_fin = ?, enseignant_id = ?, lieu_id = ?
                WHERE id = ?
                """;
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, evenement.getTitre());
            ps.setString(2, evenement.getDescription());
            ps.setString(3, formatDate(evenement.getDateDebut()));
            ps.setString(4, formatDate(evenement.getDateFin()));
            ps.setInt(5, evenement.getEnseignant().getId());
            ps.setInt(6, evenement.getLieu().getId());
            ps.setInt(7, evenement.getId());
            ps.executeUpdate();
        }
    }

    public void delete(int id) throws SQLException {
        String sql = "DELETE FROM evenement WHERE id = ?";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    private Date parseDate(String value) {
        return value == null || value.isBlank() ? null : Date.from(Instant.parse(value));
    }

    private String formatDate(Date date) {
        return date == null ? null : date.toInstant().toString();
    }
}
