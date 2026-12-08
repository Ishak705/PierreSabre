package personnages;

import java.awt.datatransfer.Clipboard;

public class Yakuza extends Humain{
	private String clan;
	private int reputation = 0;

	
	public Yakuza(String nom, String boissonFav, int argent, String clan) {
		super(nom, boissonFav, argent);
		this.clan = clan;
	}
	
	public int getReputation() {
		return reputation;
	}
	
	public void extorquer(Commercant victime) {
		String nomVictime = victime.getNom();
		int argentCommercant = victime.getArgent();
		
		System.out.println(parler() + "Tiens, tiens, ne serait-ce pas un faible marchand qui passe par là ?");
		System.out.println(parler() + nomVictime + ", si tu tiens à la vie donne moi ta bourse !");
		
		victime.seFaireExtorquer();
		gagnerArgent(argentCommercant);
		reputation++;
		
		System.out.println(parler() + "J'ai piqué les " + argentCommercant + " sous de " + nomVictime +
							", ce qui me fait " + getArgent() + " sous dans ma poche. Hi ! Hi !");
	}
	
	public int perdre() {
		int argentYakuza = getArgent();
		int argentPerdu = argentYakuza;
		
		System.out.println(parler() + "J’ai perdu mon duel et mes " + argentYakuza + " sous, snif... J'ai déshonoré le clan de " + clan);
		
		perdreArgent(argentYakuza);
		reputation--;
		
		return argentPerdu;	
	}
	
	public void gagner(int gain) {
		gagnerArgent(gain);
		
		System.out.println(parler() + "Ce ronin pensait vraiment battre " + getNom() + " du clan "
							+ clan + " ? Je l'ai dépouillé de ses " + gain + " sous.");
	}
}
