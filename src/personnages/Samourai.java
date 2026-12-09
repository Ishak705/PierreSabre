package personnages;

public class Samourai extends Humain{
	private String nomSeigneur;
	
	public Samourai(String nomSeigneur, String nom, String boissonFav, int argent) {
		super(nom, boissonFav, argent);
		this.nomSeigneur = nomSeigneur;
	}
	
	
	@Override
	public void direBonjour() {
		super.direBonjour();
		parler("Je suis fier de servir le seigneur " + nomSeigneur + ".");
	}
	
	
	public void boire(String boisson) {
		parler("Qu'est-ce que je vais choisir comme boisson ? Tiens je vais prendre " + boisson);
	}
	


}
