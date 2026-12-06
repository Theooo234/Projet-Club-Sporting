
public class ActiviteIndividuelle extends Activite {

	private String materiel;

	/**
	 * Initialise une Activite individuelle avec son nom, sa description venant du
	 * constructeur parent et ajout du materiel requis.
	 */
	public ActiviteIndividuelle(String nom, String description, String materiel) {
		super(nom, description);
		this.materiel = materiel;
	}

	/**
	 * getter materiel
	 */
	public String getMateriel() {
		return this.materiel;
	}

	/**
	 * getter type avec individuel
	 */
	@Override
	public String getType() {
		return "Individuel";
	}

	/**
	 * redefinition toString venant du parent avec le materiel en plus
	 */
	@Override
	public String toString() {
		return super.toString() + " (matériel : " + this.materiel + ")";
	}
}