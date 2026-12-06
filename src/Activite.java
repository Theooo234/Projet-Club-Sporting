
/**
 * Classe abstraite Activite
 */
public abstract class Activite {
	protected String nom;
	protected String description;

	/**
	 * Initialise une Activite avec son nom, sa description,empeche un activite sans
	 * nom.
	 */
	public Activite(String nom, String description) {
		if (nom == null || nom.isBlank()) {
			throw new IllegalArgumentException("Une activite doit avoir un nom");
		}
		this.nom = nom;
		this.description = description;
	}

	/**
	 * getter nom
	 */
	public String getNom() {
		return this.nom;
	}

	/**
	 * getter description
	 */
	public String getDescription() {
		return this.description;
	}

	/**
	 * un getter abstrait pour les classes filles qui y mettront, collectif ,
	 * individuel .
	 */
	public abstract String getType();

	/*
	 * Retourne le type de l'activité (Collectif ou Individuel). Défini par chaque
	 * classe fille
	 */
	@Override
	public String toString() {
		return "[" + getType() + "] " + this.nom + " - " + this.description;
	}
}
