package personnages;

public class Humain {
	private String nom;
	private String boissonFav;
	private int argentPossede;
	
	
	
	public Humain(String nom, String boissonFav, int argent) {
		this.nom = nom;
		this.boissonFav = boissonFav;
		this.argentPossede = argent;
	}

	public String getNom() {
		return nom;
	}
	
	public int getArgent() {
		return argentPossede;
	}
	
	protected String parler() {
		return "(" + nom + ") - ";
	}
	
	public void perdreArgent(int perte) {
		argentPossede -= perte;
	}
	
	public void gagnerArgent(int gain) {
		argentPossede += gain;
	}
	
	
	
	public void direBonjour() {
		System.out.println(parler() + "Bonjour ! je m'applle " + nom + " et j'aime boire du " + boissonFav);
	}
	
	public void boire() {
		System.out.println(parler() + "Mmmm, un bon verre de " + boissonFav + " ! GLOUPS !");;
	}
	
	public void acheter(String bien, int prix) {
		if (prix <= argentPossede) {
			perdreArgent(prix);
			System.out.println(parler() + "J'ai " + argentPossede + " sous en poche. Je vais pouvoir m'offrir " + bien + " à "  + prix + " sous.");;
			
		} else {
			System.out.println(parler() + "Je n'ai plus que " + argentPossede + " sous en poche. Je ne peux même pas m'offrir " + bien + " à " + prix + " sous.");;
		}
	}
	
	
}
