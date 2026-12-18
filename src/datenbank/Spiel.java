package datenbank;

public class Spiel {
	private int id;
	private String titel;
	private String plattform;
	private int erscheinungsjahr;
	
	public Spiel(int id, String titel, String plattform, int erscheinungsjahr) {
		this.id = id;
		this.titel = titel;
		this.plattform = plattform;
		this.erscheinungsjahr = erscheinungsjahr;
	}
	
	public int getId() {
		return id;
	}
	
	public String getTitel() {
		return titel;
	}
	
	public String getPlattform() {
		return plattform;
	}
	
	public int getErscheinungsjahr() {
		return erscheinungsjahr;
	}
	
	@Override
	public String toString() {
		return "ID: " + id + " | " + titel + " (" + plattform + ", " + erscheinungsjahr + ")";
	}
	
}
