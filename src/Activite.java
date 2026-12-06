public abstract class Activite {
    protected String nom;
    protected String description;


    public Activite(String nom, String description) {
        if (nom == null || nom.isBlank()){
        	throw new IllegalArgumentException("Une activite doit avoir un nom");
        }
        this.nom = nom ;
        this.description = description ;	
    }
	public String getNom() {
		return this.nom;
	}
	public String getDescription() {
		return this.description;
	}

    public abstract String getType(); 

    @Override
    public String toString() {
    	return "[" + getType() + "] " + this.nom + " - " + this.description;
    }
}
