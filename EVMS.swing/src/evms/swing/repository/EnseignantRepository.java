package evms.swing.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import eVMS.EVMSFactory;
import eVMS.Enseignant;
import evms.swing.config.DatabaseConnection;

/** JDBC repository for reading {@link Enseignant} records. */
public class EnseignantRepository {

    public List<Enseignant> findAll() throws SQLException {
        List<Enseignant> enseignants = new ArrayList<>();
        String sql = "SELECT id, nom, prenom, email FROM enseignant ORDER BY id";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Enseignant enseignant = EVMSFactory.eINSTANCE.createEnseignant();
                enseignant.setId(rs.getInt("id"));
                enseignant.setNom(rs.getString("nom"));
                enseignant.setPrenom(rs.getString("prenom"));
                enseignant.setEmail(rs.getString("email"));
                enseignants.add(enseignant);
            }
        }
        return enseignants;
    }
}
