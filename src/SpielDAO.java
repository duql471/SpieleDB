

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class SpielDAO {
	
	public static void speichereSpiel(Connection conn, String titel, String plattform, int jahr) {
		String sql = "INSERT INTO spiele (titel, plattform, erscheinungsjahr) VALUES (?, ?, ?)";
		
		try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
			pstmt.setString(1,  titel);
			pstmt.setString(2, plattform);
			pstmt.setInt(3,  jahr);
			
			int rowsAffected = pstmt.executeUpdate();
			System.out.println("\n" + rowsAffected + " Datensatz erfolgreich via DAO hinzugefügt!");
		} catch (Exception e) {
			System.out.println("Fehler beimn Speichern!");
			e.printStackTrace();
		}
	}
	
	public static void alleSpieleAusgeben(Connection conn) {
		String sql = "SELECT id, titel, plattform, erscheinungsjahr FROM spiele";
		
		try (Statement stmt = conn.createStatement();
			ResultSet rs = stmt.executeQuery(sql)) {
			
			System.out.println("\n--- Aktuelle Spiele-Bibliothek (aus der DAO) ---");
			while (rs.next()) {
				int id = rs.getInt("id");
				String titel = rs.getString("titel");
				String plattform = rs.getString("plattform");
				int jahr = rs.getInt("erscheinungsjahr");
				
				Spiel meinSpiel = new Spiel(id, titel, plattform, jahr);
				System.out.println(meinSpiel);
			}
		} catch (Exception e) {
			System.out.println("Fehler beimAuslesen!");
			e.printStackTrace();
		}
	}
	
	public static void loescheSpiel(Connection conn, int id) {
		String sql = "DELETE FROM spiele WHERE id = ?";
		
		try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
			pstmt.setInt(1,  id);
			
			int rowsAffected = pstmt.executeUpdate();
			if (rowsAffected > 0) {
				System.out.println("\nSpiel mit der ID " + id + " wurde erfolgreich gelöscht!");
			} else {
				System.out.println("\nKein Spiel mit der ID " + id + " gefunden. ");
			}
		} catch (Exception e) {
			System.out.println("Fehler beim Löschen!");
			e.printStackTrace();
		}
	}
}