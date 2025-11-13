package produit;

public abstract class Produit {
	private String nom;
	private Unite unite;
	
	public Produit(Unite unite) {
		this.unite = unite;
	}
	
	public String getNom() {
		return nom;
	}
	
	public Unite getUnite() {
		return unite;
	}
	
	public abstract String decrireProduit(String produit);

	
}

