package personnages;

public class Commercant  extends Humain{

	public Commercant(String nom, int argentCommercant) {
		super(nom, "thé", argentCommercant);
	}
	
	public int seFaireExtorquer() {
		int argentCommercant = getArgent();
		
		perdreArgent(argentCommercant);
		parler("J’ai tout perdu ! Le monde est trop injuste...");
		
		return argentCommercant;
	}
	
	public void recevoir(int argentRecu) {
		gagnerArgent(argentRecu);
		parler(argentRecu + " sous ! Je te remercie généreux donateur !");
	}
}
