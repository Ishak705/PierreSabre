package personnages;

import java.util.Iterator;

public class Humain {
	private static final int MEROIRE_MAX = 30;
	
	private String nom;
	private String boissonFav;
	private int argentPossede;
	protected Humain[] memoire = new Humain[MEROIRE_MAX];
	protected int nbConnaissance = 0;
	
	
	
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
	
	protected void parler(String texte) {
		System.out.println("(" + nom + ") - " + texte);
	}
	
	public void direBonjour() {
		parler("Bonjour ! je m'applle " + nom + " et j'aime boire du " + boissonFav + ".");
	}	
	
	public void boire() {
		parler("Mmmm, un bon verre de " + boissonFav + " ! GLOUPS !");
	}
	
	protected void gagnerArgent(int gain) {
		argentPossede += gain;
	}
	
	protected void perdreArgent(int perte) {
		argentPossede -= perte;
	}
		
	public void acheter(String bien, int prix) {
		if (prix <= argentPossede) {
			perdreArgent(prix);
			parler("J'ai " + argentPossede + " sous en poche. Je vais pouvoir m'offrir " + bien + " à "  + prix + " sous.");
			
		} else {
			parler("Je n'ai plus que " + argentPossede + " sous en poche. Je ne peux même pas m'offrir " + bien + " à " + prix + " sous.");
		}
	}
	
	public void faireConnaissanceAvec(Humain humain) {
		this.direBonjour();
		humain.repondre(this);
		this.memoriser(humain);
	}
	
	protected void memoriser(Humain humain) {
		if (nbConnaissance == MEROIRE_MAX) {
			for (int i = 1; i < nbConnaissance; i++) {
				memoire[i-1] = memoire[i];
			}
			memoire[nbConnaissance-1] = humain;
		} else {
			memoire[nbConnaissance] = humain;
			nbConnaissance++;
		}
	}
	
	private void repondre(Humain humain) {
		this.direBonjour();
		this.memoriser(humain);
	}
	
	public void listerConnaissance() {
		
	    System.out.print("(" + nom + ") - Je connais beaucoup de monde dont : ");
		
		for (int i = 0; i < nbConnaissance; i++) {
			
			if (i == nbConnaissance-1) {
				System.out.print(memoire[i].getNom() + ". ");
			} else {
				System.out.print(memoire[i].getNom() + ", ");
			}
		}
		System.out.println();
	}
	
}
