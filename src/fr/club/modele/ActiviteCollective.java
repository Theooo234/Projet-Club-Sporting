package fr.club.modele;

/**
 * Classe fille d'Activite pour les sports collectifs.
 */
public class ActiviteCollective extends Activite {

	private int nbJoueursEquipe;

	/**
	 * Initialise une activité collective avec son nom et sa description (venant du
	 * constructeur parent), et ajoute le nombre de joueurs.
	 */
	public ActiviteCollective(String nom, String description, int nbJoueursEquipe) {
		super(nom, description);
		this.nbJoueursEquipe = nbJoueursEquipe;
	}

	/**
	 * Recrée une activité collective lue depuis la base de données, avec son id.
	 */
	public ActiviteCollective(int id, String nom, String description, int nbJoueursEquipe) {
		super(id, nom, description);
		this.nbJoueursEquipe = nbJoueursEquipe;
	}

	/**
	 * Getter du nombre de joueurs par équipe.
	 */
	public int getNbJoueursEquipe() {
		return this.nbJoueursEquipe;
	}

	/**
	 * Redéfinition de getType pour renvoyer "Collectif".
	 */
	@Override
	public String getType() {
		return "Collectif";
	}

	/**
	 * Redéfinition du toString du parent, avec le nombre de joueurs en plus.
	 */
	@Override
	public String toString() {
		return super.toString() + " (" + this.nbJoueursEquipe + " joueurs par équipe)";
	}
}