
/**
 * Représente un adhérent du club sportif.
 */
public class Adherent {
	private int id;
	private String nom;
	private String prenom;
	private static int compteur = 0;

	/**
	 * Initialise un nouvel adhérent avec son identifiant, son nom et son prénom.
	 */

	public Adherent(final String nom, final String prenom) {
		this.id = ++compteur;
		this.nom = nom;
		this.prenom = prenom;
	}

	public int getId() {
		return this.id;
	}
	public String getNom() {
		return this.nom;
	}
	public String getPrenom() {
		return this.prenom;
	}
	

	/**
	 * Affiche les informations de l'adhérent.
	 */

	@Override
	public String toString() {
		return "ID : " + this.id + " | " + this.prenom + " " + this.nom;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj) {
			return true;
		}
		if (obj == null || getClass() != obj.getClass()) {
			return false;
		}
		Adherent autre = (Adherent) obj;
		return this.id == autre.id;
	}

	@Override
	public int hashCode() {
		return Integer.hashCode(this.id);
	}
}