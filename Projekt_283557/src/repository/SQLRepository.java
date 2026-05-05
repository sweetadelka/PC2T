package repository;

import model.*;
import java.sql.*;

public class SQLRepository {

    private static final String URL = "jdbc:sqlite:data.db";

    private Connection connect() throws SQLException {
        return DriverManager.getConnection(URL);
    }

    public void vytvorTabulku() {
        String sql = """
            CREATE TABLE IF NOT EXISTS zamestnanec (
                id INTEGER PRIMARY KEY,
                typ TEXT,
                jmeno TEXT,
                prijmeni TEXT,
                rok INTEGER
            )
        """;

        try (Connection c = connect();
             Statement s = c.createStatement()) {

            s.execute(sql);

        } catch (SQLException e) {
            System.out.println("Chyba DB: " + e.getMessage());
        }
    }

    public void uloz(Databaze db) {
        String delete = "DELETE FROM zamestnanec";
        String insert = "INSERT INTO zamestnanec VALUES (?, ?, ?, ?, ?)";

        try (Connection c = connect();
             Statement s = c.createStatement();
             PreparedStatement ps = c.prepareStatement(insert)) {

            s.execute(delete);

            for (Zamestnanec z : db.getAll()) {
                ps.setInt(1, z.getId());
                ps.setString(2, z.getTyp().name());
                ps.setString(3, z.getJmeno());
                ps.setString(4, z.getPrijmeni());
                ps.setInt(5, z.getRokNarozeni());
                ps.executeUpdate();
            }

        } catch (SQLException e) {
            System.out.println("DB nedostupna");
        }
    }

    public void nacti(Databaze db) {
        String sql = "SELECT * FROM zamestnanec";

        try (Connection c = connect();
             Statement s = c.createStatement();
             ResultSet rs = s.executeQuery(sql)) {

        	while (rs.next()) {
        	    int id = rs.getInt("id");
        	    String typ = rs.getString("typ");
        	    String j = rs.getString("jmeno");
        	    String p = rs.getString("prijmeni");
        	    int rok = rs.getInt("rok");

        	    TypZamestnance t = TypZamestnance.valueOf(typ);

        	    Zamestnanec z;

        	    if (t == TypZamestnance.DATA_ANALYTIK) {
        	        z = new DataAnalytik(id, j, p, rok);
        	    } else {
        	        z = new BezpecnostniSpecialista(id, j, p, rok);
        	    }

        	    db.pridej(z);
        	}

        	db.nastavNextIdPodleDat();

        } catch (SQLException e) {
            System.out.println("DB neni → jedu bez ni");
        }
    }
}