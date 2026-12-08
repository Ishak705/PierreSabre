package personnages;

public class Ronin extends Humain{
	private int honneur = 1;

	public Ronin(String nom, String boissonFav, int argent) {
		super(nom, boissonFav, argent);
	}
	
	public void donner(Commercant beneficiare) {
		int don = getArgent() * 10 / 100;
		String nomBeneficiare = beneficiare.getNom();
		
		System.out.println(parler() + nomBeneficiare + " prend ces " + don + " sous.");
		
		beneficiare.recevoir(don);
	}
	
	public void provoquer(Yakuza adversaire) {
		int forceRonin = honneur*2;
		int reputationAdversaire = adversaire.getReputation();
		
		System.out.println(parler() + "Je t'ai retrouvé vermine, tu vas payer pour ce que tu as fait à ce pauvre marchand !");
		
		if (forceRonin >= reputationAdversaire) {
			System.out.println(parler() + "Je t’ai eu petit yakuza !");
			gagnerArgent(adversaire.perdre());
		} else {
			System.out.println(parler() + "J'ai perdu contre ce yakuza, mon honneur et ma bourse ont en pris un coup.");
			adversaire.gagner(reputationAdversaire);
		}
	}
}
