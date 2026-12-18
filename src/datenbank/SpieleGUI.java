package datenbank;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class SpieleGUI {

	private static final String URL = "jdbc:mysql://localhost:3306/spieledb?useSSL=false&serverTimezone=UTC";
	private static final String USER = "root";
	private static final String PASS = "";

	public void zeigeFenster() {
		JFrame frame = new JFrame("Spiele-Datenbank");
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setSize(900, 400);
		frame.setLayout(new GridLayout(1, 2, 10, 10));
		JTextArea anzeigeBereich = new JTextArea();
		anzeigeBereich.setEditable(false);

		JPanel linkesPanel = new JPanel();
		linkesPanel.setLayout(new GridLayout(8, 2, 10, 10));

		JLabel titelLabel = new JLabel(" Titel: ");
		JTextField titelFeld = new JTextField();

		JLabel plattformLabel = new JLabel(" Plattform:");
		JTextField plattformFeld = new JTextField();

		JLabel jahrLabel = new JLabel(" Erscheinungsjahr:");
		JTextField jahrFeld = new JTextField();

		JButton speichernButton = new JButton("Spiel speichern");

		speichernButton.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				try {
					String titel = titelFeld.getText();
					String plattform = plattformFeld.getText();
					int jahr = Integer.parseInt(jahrFeld.getText());

					String alleSpiele;
					try (Connection conn = DriverManager.getConnection(URL, USER, PASS)) {
						SpielDAO.speichereSpiel(conn, titel, plattform, jahr);
						alleSpiele = SpielDAO.holeAlleSpieleString(conn);
					}

					anzeigeBereich.setText(alleSpiele);
					JOptionPane.showMessageDialog(frame, titel + " wurde gespeichert.");
					titelFeld.setText("");
					plattformFeld.setText("");
					jahrFeld.setText("");

				} catch (NumberFormatException ex) {
					JOptionPane.showMessageDialog(frame,
							"Fehler beim Speichern! Bitte beim Erscheinungsjahr eine gültige Zahl eingeben.");
				} catch (SQLException ex) {
					JOptionPane.showMessageDialog(frame,
							"Datenbankfehler beim Speichern: " + ex.getMessage());
				}
			}
		});

		JLabel idLabel = new JLabel(" ID (Ändern / Löschen):");
		JTextField idFeld = new JTextField();

		JButton updateButton = new JButton("Spiel aktualisieren (nach ID)");
		updateButton.setBackground(Color.ORANGE);

		updateButton.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				try {
					int id = Integer.parseInt(idFeld.getText());
					String titel = titelFeld.getText();
					String plattform = plattformFeld.getText();
					int jahr = Integer.parseInt(jahrFeld.getText());

					boolean aktualisiert;
					String alleSpiele = "";
					try (Connection conn = DriverManager.getConnection(URL, USER, PASS)) {
						aktualisiert = SpielDAO.aktualisiereSpiel(conn, id, titel, plattform, jahr);
						if (aktualisiert) {
							alleSpiele = SpielDAO.holeAlleSpieleString(conn);
						}
					}

					if (aktualisiert) {
						anzeigeBereich.setText(alleSpiele);
						JOptionPane.showMessageDialog(frame, "Spiel mit ID " + id + " wurde aktualisiert.");
						idFeld.setText("");
						titelFeld.setText("");
						plattformFeld.setText("");
						jahrFeld.setText("");
					} else {
						JOptionPane.showMessageDialog(frame, "Kein Spiel mit ID " + id + " gefunden.");
					}

				} catch (NumberFormatException ex) {
					JOptionPane.showMessageDialog(frame,
							"Fehler beim Aktualisieren! Bitte eine gültige ID und ein gültiges Jahr (Zahl) eingeben.");
				} catch (SQLException ex) {
					JOptionPane.showMessageDialog(frame,
							"Datenbankfehler beim Aktualisieren: " + ex.getMessage());
				}
			}
		});

		JButton loeschenButton = new JButton("Spiel löschen");
		loeschenButton.setBackground(Color.RED);
		loeschenButton.setForeground(Color.WHITE);

		loeschenButton.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				try {
					int id = Integer.parseInt(idFeld.getText());

					boolean geloescht;
					String alleSpiele = "";
					try (Connection conn = DriverManager.getConnection(URL, USER, PASS)) {
						geloescht = SpielDAO.loescheSpiel(conn, id);
						if (geloescht) {
							alleSpiele = SpielDAO.holeAlleSpieleString(conn);
						}
					}

					if (geloescht) {
						anzeigeBereich.setText(alleSpiele);
						JOptionPane.showMessageDialog(frame, "Spiel mit ID " + id + " wurde gelöscht.");
						idFeld.setText("");
					} else {
						JOptionPane.showMessageDialog(frame, "Kein Spiel mit ID " + id + " gefunden.");
					}

				} catch (NumberFormatException ex) {
					JOptionPane.showMessageDialog(frame, "Fehler: Bitte eine gültige ID (Zahl) eingeben.");
				} catch (SQLException ex) {
					JOptionPane.showMessageDialog(frame, "Datenbankfehler beim Löschen: " + ex.getMessage());
				}
			}
		});

		linkesPanel.add(titelLabel);
		linkesPanel.add(titelFeld);
		linkesPanel.add(plattformLabel);
		linkesPanel.add(plattformFeld);
		linkesPanel.add(jahrLabel);
		linkesPanel.add(jahrFeld);
		linkesPanel.add(new JLabel(""));
		linkesPanel.add(speichernButton);
		linkesPanel.add(new JLabel(" -------------------------"));
		linkesPanel.add(new JLabel(" -------------------------"));
		linkesPanel.add(new JLabel(""));
		linkesPanel.add(updateButton);

		linkesPanel.add(idLabel);
		linkesPanel.add(idFeld);
		linkesPanel.add(new JLabel(""));
		linkesPanel.add(loeschenButton);

		JPanel rechtesPanel = new JPanel();
		rechtesPanel.setLayout(new BorderLayout(5, 5));

		JScrollPane scrollPane = new JScrollPane(anzeigeBereich);

		JButton ladenButton = new JButton("Spiele laden");

		ladenButton.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				try (Connection conn = DriverManager.getConnection(URL, USER, PASS)) {
					String alleSpiele = SpielDAO.holeAlleSpieleString(conn);
					anzeigeBereich.setText(alleSpiele);
				} catch (SQLException ex) {
					anzeigeBereich.setText("Datenbankfehler beim Laden: " + ex.getMessage());
				}
			}
		});

		rechtesPanel.add(scrollPane, BorderLayout.CENTER);
		rechtesPanel.add(ladenButton, BorderLayout.SOUTH);

		frame.add(linkesPanel);
		frame.add(rechtesPanel);

		try (Connection connNeu = DriverManager.getConnection(URL, USER, PASS)) {
			anzeigeBereich.setText(SpielDAO.holeAlleSpieleString(connNeu));
		} catch (SQLException ex) {
			anzeigeBereich.setText("Datenbank beim Start nicht erreichbar: " + ex.getMessage());
		}

		frame.setVisible(true);
	}
}