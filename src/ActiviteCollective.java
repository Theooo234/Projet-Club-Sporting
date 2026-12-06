public class ActiviteCollective extends Activite {
	
	
	private int nbJoueursEquipe;

	public ActiviteCollective(String nom, String description, int nbJoueursEquipe) {
		super(nom, description);
		this.nbJoueursEquipe = nbJoueursEquipe;
	}

	public int getNbJoueursEquipe() {
		return this.nbJoueursEquipe;
	}

	@Override
	public String getType() {
		return "Collectif";
	}
	@Override
	public String toString() {
	    return super.toString() + " (" + this.nbJoueursEquipe + " joueurs par équipe)";
	}
}