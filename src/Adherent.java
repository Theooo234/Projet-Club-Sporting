
/**
 * Représente un adhérent du club sportif.
 */
public class Adherent {
	private int id;
	private String nom;
	private String prenom;
	private static int compteur = 0;

	/**
	 * Initialise un nouvel adhérent avec id genere automatiquement, son nom et son
	 * prénom.
	 */

	public Adherent(final String nom, final String prenom) {
		this.id = ++compteur;
		this.nom = nom;
		this.prenom = prenom;
	}

	/**
	 * getter id , renvoie l'id de l'adherent
	 */
	public int getId() {
		return this.id;
	}

	/**
	 * getter nom , renvoie le nm de l'adherent
	 */
	public String getNom() {
		return this.nom;
	}

	/**
	 * getter prenom , renvoie le prenom de l'adherent
	 */
	public String getPrenom() {
		return this.prenom;
	}

	/**
	 * Retourne une description de l'adhérent (id, prénom, nom).
	 */
	@Override
	public String toString() {
		return "ID : " + this.id + " | " + this.prenom + " " + this.nom;
	}

	/**
	 * Redefinition equals pour le contains et le remove afin qu'un adherent soit
	 * retrouve grace a son id
	 */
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

	/* Retourne un code de hachage basé sur l'id,comme avec equals(). */
	@Override
	public int hashCode() {
		return Integer.hashCode(this.id);
	}
}