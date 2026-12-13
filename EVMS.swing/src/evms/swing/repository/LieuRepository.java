package evms.swing.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import eVMS.EVMSFactory;
import eVMS.Lieu;
import evms.swing.config.DatabaseConnection;

/** JDBC repository for reading {@link Lieu} records. */
public class LieuRepository {

    public List<Lieu> findAll() throws SQLException {
        List<Lieu> lieux = new ArrayList<>();
        String sql = "SELECT id, nom, adresse, capacite FROM lieu ORDER BY id";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Lieu lieu = EVMSFactory.eINSTANCE.createLieu();
                lieu.setId(rs.getInt("id"));
                lieu.setNom(rs.getString("nom"));
                lieu.setAdresse(rs.getString("adresse"));
                lieu.setCapacite(rs.getInt("capacite"));
                lieux.add(lieu);
            }
        }
        return lieux;
    }
}
