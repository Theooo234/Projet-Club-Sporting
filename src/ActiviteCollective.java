/**
 * Classe fille d'activite
 */

public class ActiviteCollective extends Activite {

	private int nbJoueursEquipe;

	/**
	 * Initialise une Activite collective avec son nom, sa description venant du
	 * constructeur parent et ajout du nb de joueurs .
	 */
	public ActiviteCollective(String nom, String description, int nbJoueursEquipe) {
		super(nom, description);
		this.nbJoueursEquipe = nbJoueursEquipe;
	}

	/**
	 * getter nb joueur
	 */
	public int getNbJoueursEquipe() {
		return this.nbJoueursEquipe;
	}

	/**
	 * redefinition getter type pour mettre collectif
	 */
	@Override
	public String getType() {
		return "Collectif";
	}

	/**
	 * redefinition toString venant du parent avec le nb de joueur equipe en plus
	 */
	@Override
	public String toString() {
		return super.toString() + " (" + this.nbJoueursEquipe + " joueurs par équipe)";
	}
}