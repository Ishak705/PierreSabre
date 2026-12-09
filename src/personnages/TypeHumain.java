package personnages;

public enum TypeHumain {
	HUMAIN("un habitant"),
	COMMERCANT("un commercant"),
	YAKUZA("un yakuza"),
	RONIN("unronin"),
	SAMOURAI("un samouraï"),
	TRAITRE("un traître"),
	GRANDMERE("un grand_mère");
	
    private String nom;

    private TypeHumain(String nom) {
        this.nom = nom;
    }

    @Override
    public String toString() {
        return nom;
    }
}
