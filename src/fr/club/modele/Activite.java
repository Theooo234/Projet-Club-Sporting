package fr.club.modele;

/**
 * Classe abstraite représentant une activité sportive du club.
 */
public abstract class Activite {
	protected int id;
	protected String nom;
	protected String description;

	/**
	 * Initialise une activité avec son nom et sa description. Empêche une activité
	 * sans nom.
	 */
	public Activite(String nom, String description) {
		if (nom == null || nom.isBlank()) {
			throw new IllegalArgumentException("Une activité doit avoir un nom");
		}
		this.nom = nom;
		this.description = description;
	}

	/**
	 * Recrée une activité lue depuis la base de données, avec son id. Appelle
	 * l'autre constructeur pour garder la vérification du nom.
	 */
	public Activite(int id, String nom, String description) {
		this(nom, description);
		this.id = id;
	}

	/**
	 * Getter id.
	 */
	public int getId() {
		return this.id;
	}

	/**
	 * Getter nom.
	 */
	public String getNom() {
		return this.nom;
	}

	/**
	 * Getter description.
	 */
	public String getDescription() {
		return this.description;
	}

	/**
	 * Retourne le type de l'activité (Collectif ou Individuel). Défini par chaque
	 * classe fille.
	 */
	public abstract String getType();

	/**
	 * Retourne le type, le nom et la description de l'activité.
	 */
	@Override
	public String toString() {
		return "[" + getType() + "] " + this.nom + " - " + this.description;
	}
}