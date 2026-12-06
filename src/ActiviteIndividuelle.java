
public class ActiviteIndividuelle extends Activite {

	
	private String materiel;

	public ActiviteIndividuelle(String nom, String description, String materiel) {
		super(nom, description);
		this.materiel = materiel;
	}

	public String getMateriel() {
		return this.materiel;
	}

	@Override
	public String getType() {
		return "Individuel";
	}
	
	@Override
	public String toString() {
	    return super.toString() + " (matériel : " + this.materiel + ")";
	}
}