package fr.club.modele;

/**
 * Classe fille d'Activite pour les sports individuels.
 */
public class ActiviteIndividuelle extends Activite {

	private String materiel;

	/**
	 * Initialise une activité individuelle avec son nom et sa description (venant
	 * du constructeur parent), et ajoute le matériel requis.
	 */
	public ActiviteIndividuelle(String nom, String description, String materiel) {
		super(nom, description);
		this.materiel = materiel;
	}

	/**
	 * Recrée une activité individuelle lue depuis la base de données, avec son id.
	 */
	public ActiviteIndividuelle(int id, String nom, String description, String materiel) {
		super(id, nom, description);
		this.materiel = materiel;
	}

	/**
	 * Getter matériel.
	 */
	public String getMateriel() {
		return this.materiel;
	}

	/**
	 * Redéfinition de getType pour renvoyer "Individuel".
	 */
	@Override
	public String getType() {
		return "Individuel";
	}

	/**
	 * Redéfinition du toString du parent, avec le matériel en plus.
	 */
	@Override
	public String toString() {
		return super.toString() + " (matériel : " + this.materiel + ")";
	}
}