package personnages;

import java.util.Iterator;
import java.util.Random;

public class GrandMere extends Humain{
	private static final int MEMOIRE_MAX_MAMI = 5;
	
	public GrandMere(String nom, int argent) {
		super(nom, "tisane", argent);
	}

	
	protected void memoriser(Humain humain) {
		if (nbConnaissance == MEMOIRE_MAX_MAMI) {
			parler("Oh ma tête ! Je ne peux plus retenir le nom d'une personne supplémentaire !");
			
		} else {
			memoire[nbConnaissance] = humain;
			nbConnaissance++;
		}
	}
	
	private String humainHasard() {
		
		TypeHumain[] types = TypeHumain.values();
		
		Random random = new Random();
		int indice = random.nextInt(types.length - 1);
		
		return types[indice].toString();
	}
	
	public void ragoter() {
		
		for (int i = 0; i < nbConnaissance; i++) {
			Humain humain = memoire[i];
			
			if (humain instanceof Traitre) {
				parler("Je sais que " + humain.getNom() + " est un traître. Petit chenapan !");
				
			} else {
				 parler("Je crois que " + humain.getNom() + " est " + humainHasard());
			}

		}
		
	}
}
