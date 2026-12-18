package datenbank;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class SpielDAO {

	public static void speichereSpiel(Connection conn, String titel, String plattform, int jahr) throws SQLException {
		String sql = "INSERT INTO spiele (titel, plattform, erscheinungsjahr) VALUES (?, ?, ?)";

		try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
			pstmt.setString(1, titel);
			pstmt.setString(2, plattform);
			pstmt.setInt(3, jahr);

			int rowsAffected = pstmt.executeUpdate();
			System.out.println("\n" + rowsAffected + " Datensatz erfolgreich via DAO hinzugefügt!");
		}
	}

	public static void alleSpieleAusgeben(Connection conn) throws SQLException {
		String sql = "SELECT id, titel, plattform, erscheinungsjahr FROM spiele";

		try (Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {

			System.out.println("\n--- Aktuelle Spiele-Bibliothek (aus der DAO) ---");
			while (rs.next()) {
				int id = rs.getInt("id");
				String titel = rs.getString("titel");
				String plattform = rs.getString("plattform");
				int jahr = rs.getInt("erscheinungsjahr");

				Spiel meinSpiel = new Spiel(id, titel, plattform, jahr);
				System.out.println(meinSpiel);
			}
		}
	}

	public static boolean loescheSpiel(Connection conn, int id) throws SQLException {
		String sql = "DELETE FROM spiele WHERE id = ?";

		try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
			pstmt.setInt(1, id);
			return pstmt.executeUpdate() > 0;
		}
	}

	public static String holeAlleSpieleString(Connection conn) throws SQLException {
		StringBuilder ausgabe = new StringBuilder();
		String sql = "SELECT id, titel, plattform, erscheinungsjahr FROM spiele";

		try (Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {

			while (rs.next()) {
				Spiel meinSpiel = new Spiel(rs.getInt("id"), rs.getString("titel"), rs.getString("plattform"),
						rs.getInt("erscheinungsjahr"));
				ausgabe.append(meinSpiel.toString()).append("\n");
			}
		}
		return ausgabe.toString();
	}

	public static boolean aktualisiereSpiel(Connection conn, int id, String neuerTitel, String neuePlattform,
			int neuesJahr) throws SQLException {
		String sql = "UPDATE spiele SET titel = ?, plattform = ?, erscheinungsjahr = ? WHERE id = ?";

		try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
			pstmt.setString(1, neuerTitel);
			pstmt.setString(2, neuePlattform);
			pstmt.setInt(3, neuesJahr);
			pstmt.setInt(4, id);

			return pstmt.executeUpdate() > 0;
		}
	}
}