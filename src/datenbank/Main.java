package datenbank;

import javax.swing.SwingUtilities;

public class Main {
	public static void main(String[] args) {
		SwingUtilities.invokeLater(() -> {
			SpieleGUI meineGUI = new SpieleGUI();
			meineGUI.zeigeFenster();
		});
	}
}