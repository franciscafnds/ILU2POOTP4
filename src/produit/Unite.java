package produit;

public enum Unite {
	GRAMME("g"),
	KILOGRAMME("kg"),
	LITRE("l"),
	CENTILITRE("cl"),
	MILLILITRE("ml"),
	PIECE("piece");
	
	private String valeur;
	
	Unite(String valeur){
		this.valeur = valeur;
	}

	public String getValeur() {
		return valeur;
	}

}
