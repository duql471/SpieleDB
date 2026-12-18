

import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			System.out.println("Treiber erfolgreich geladen!");
			
			String url = "jdbc:mysql://localhost:3306/spieledb?useSSL=false&serverTimezone=UTC";
			String user = "root";
			String password = "";
			
			Connection conn = DriverManager.getConnection(url, user, password);
			System.out.println("Verbindung zur Datenbank steht!\n");
			
			Scanner scanner = new Scanner(System.in);
			boolean laeuft = true;
			
			while (laeuft) {
				System.out.println("\n--- SPIELE-DATENBANK MENÜ ---");
				System.out.println("1 = Neues Spiel speichern");
				System.out.println("2 = Alle Spiele anzeigen");
				System.out.println("3 = Spiel löschen (nach ID)");
				System.out.println("4 = Beenden");
				System.out.println("Wähle eine Option: ");
				
				int auswahl = scanner.nextInt();
				scanner.nextLine();
				
				switch (auswahl) {
				case 1:
					System.out.print("Gib den Titel des Spiels ein: ");
					String titel = scanner.nextLine();
					System.out.print("Gib die Plattform ein: ");
					String plattform = scanner.nextLine();
					System.out.print("Gib das Erscheinungsjahr ein: ");
					int jahr = scanner.nextInt();
					
					SpielDAO.speichereSpiel(conn,  titel,  plattform, jahr);
					break;
					
				case 2:
					SpielDAO.alleSpieleAusgeben(conn);
					break;
					
				case 3:
					SpielDAO.alleSpieleAusgeben(conn);
					System.out.print("Gib die ID des Spiels ein, das gelöscht werden soll: ");
					int loeschId = scanner.nextInt();
					SpielDAO.loescheSpiel(conn, loeschId);
					break;
					
				case 4:
					laeuft = false;
					System.out.println("Programm wird beendet. Hau rein!");
					break;
					
				default:
					System.out.println("Ungültige Auswahl, Digga! Versuch's nochmal.");
				}
			}
			
			scanner.close();
			conn.close();
			
			
			
		} catch (Exception e) {
			System.out.println("Fehler aufgetreten!");
			e.printStackTrace();
		}

	}

}
