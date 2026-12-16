import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class db {
    private static final String URL =
            "jdbc:mariadb://localhost:3306/lf08_trainer" +
            "?useSSL=false" +
            "&allowPublicKeyRetrieval=true" +
            "&disableSslHostnameVerification=true" +
            "&authPlugins=mysql_native_password,mysql_clear_password";
    private static final String USER = "root";
    private static final String PASS = "root";

    public Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }

    // READ: Kategorien laden
    public Map<Integer, String> getAlleKategorien() throws SQLException {
        Map<Integer, String> kategorien = new LinkedHashMap<>();
        String sql = "SELECT KategorieID, Bezeichnung FROM Kategorie ORDER BY KategorieID";

        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {
                kategorien.put(rs.getInt("KategorieID"), rs.getString("Bezeichnung"));
            }
        }
        return kategorien;
    }

    // READ: Lernkarten laden (optional gefiltert nach Kategorie oder Suchbegriff)
    public List<model> getLernkarten(String kategorieFilter, String suchbegriff) throws SQLException {
        List<model> liste = new ArrayList<>();
        StringBuilder sql = new StringBuilder(
                "SELECT l.KartenID, l.KategorieID, k.Bezeichnung AS KategorieName, " +
                "l.Frage, l.Antwort, l.Schwierigkeit, l.Beherrscht " +
                "FROM Lernkarte l " +
                "JOIN Kategorie k ON l.KategorieID = k.KategorieID WHERE 1=1 "
        );

        List<Object> params = new ArrayList<>();

        if (kategorieFilter != null && !kategorieFilter.equals("Alle")) {
            sql.append("AND k.Bezeichnung = ? ");
            params.add(kategorieFilter);
        }

        if (suchbegriff != null && !suchbegriff.trim().isEmpty()) {
            sql.append("AND (l.Frage LIKE ? OR l.Antwort LIKE ?) ");
            String pattern = "%" + suchbegriff.trim() + "%";
            params.add(pattern);
            params.add(pattern);
        }

        sql.append("ORDER BY l.KartenID DESC");

        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql.toString())) {

            for (int i = 0; i < params.size(); i++) {
                pstmt.setObject(i + 1, params.get(i));
            }

            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    liste.add(new model(
                            rs.getInt("KartenID"),
                            rs.getInt("KategorieID"),
                            rs.getString("KategorieName"),
                            rs.getString("Frage"),
                            rs.getString("Antwort"),
                            rs.getString("Schwierigkeit"),
                            rs.getBoolean("Beherrscht")
                    ));
                }
            }
        }
        return liste;
    }

    // CREATE: Neue Lernkarte anlegen
    public void addLernkarte(model karte) throws SQLException {
        String sql = "INSERT INTO Lernkarte (KategorieID, Frage, Antwort, Schwierigkeit, Beherrscht) " +
                     "VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, karte.getKategorieID());
            pstmt.setString(2, karte.getFrage());
            pstmt.setString(3, karte.getAntwort());
            pstmt.setString(4, karte.getSchwierigkeit());
            pstmt.setBoolean(5, karte.isBeherrscht());
            pstmt.executeUpdate();
        }
    }

    // UPDATE: Bestehende Lernkarte aktualisieren
    public void updateLernkarte(model karte) throws SQLException {
        String sql = "UPDATE Lernkarte SET KategorieID = ?, Frage = ?, Antwort = ?, " +
                     "Schwierigkeit = ?, Beherrscht = ? WHERE KartenID = ?";

        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, karte.getKategorieID());
            pstmt.setString(2, karte.getFrage());
            pstmt.setString(3, karte.getAntwort());
            pstmt.setString(4, karte.getSchwierigkeit());
            pstmt.setBoolean(5, karte.isBeherrscht());
            pstmt.setInt(6, karte.getKartenID());
            pstmt.executeUpdate();
        }
    }

    // DELETE: Lernkarte löschen
    public void deleteLernkarte(int kartenID) throws SQLException {
        String sql = "DELETE FROM Lernkarte WHERE KartenID = ?";

        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, kartenID);
            pstmt.executeUpdate();
        }
    }

    // ZUFALLSFRAGE: Eine noch nicht beherrschte Karte ziehen
    public model getZufallsKarte(String kategorieFilter) throws SQLException {
        StringBuilder sql = new StringBuilder(
                "SELECT l.KartenID, l.KategorieID, k.Bezeichnung AS KategorieName, " +
                "l.Frage, l.Antwort, l.Schwierigkeit, l.Beherrscht " +
                "FROM Lernkarte l " +
                "JOIN Kategorie k ON l.KategorieID = k.KategorieID " +
                "WHERE l.Beherrscht = FALSE "
        );

        boolean hatFilter = kategorieFilter != null && !kategorieFilter.equals("Alle");
        if (hatFilter) {
            sql.append("AND k.Bezeichnung = ? ");
        }
        sql.append("ORDER BY RAND() LIMIT 1");

        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql.toString())) {

            if (hatFilter) {
                pstmt.setString(1, kategorieFilter);
            }

            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return new model(
                            rs.getInt("KartenID"),
                            rs.getInt("KategorieID"),
                            rs.getString("KategorieName"),
                            rs.getString("Frage"),
                            rs.getString("Antwort"),
                            rs.getString("Schwierigkeit"),
                            rs.getBoolean("Beherrscht")
                    );
                }
            }
        }
        return null;
    }
}