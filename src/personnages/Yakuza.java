package personnages;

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
		
		parler("Tiens, tiens, ne serait-ce pas un faible marchand qui passe par là ?");
		parler(nomVictime + ", si tu tiens à la vie donne moi ta bourse !");
		
		victime.seFaireExtorquer();
		gagnerArgent(argentCommercant);
		reputation++;
		
		parler("J'ai piqué les " + argentCommercant + " sous de " + nomVictime +
				", ce qui me fait " + getArgent() + " sous dans ma poche. Hi ! Hi !");
	}
	
	public int perdre() {
		int argentYakuza = getArgent();
		int argentPerdu = argentYakuza;
		
		parler("J’ai perdu mon duel et mes " + argentYakuza + " sous, snif... J'ai déshonoré le clan de " + clan);
		
		perdreArgent(argentYakuza);
		reputation--;
		
		return argentPerdu;	
	}
	
	public void gagner(int gain) {
		gagnerArgent(gain);
		
		parler("Ce ronin pensait vraiment battre " + getNom() + " du clan "
				+ clan + " ? Je l'ai dépouillé de ses " + gain + " sous.");
	}
	
	@Override
	public void direBonjour() {
		super.direBonjour();
		parler("Mon clan est celui de " + clan + ".");
	}
	
}
