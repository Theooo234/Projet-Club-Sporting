package fr.club.modele;

/**
 * Représente un adhérent du club sportif.
 */
public class Adherent {
	private int id;
	private String nom;
	private String prenom;

	/**
	 * Crée un nouvel adhérent, pas encore enregistré en base (id = 0). C'est la
	 * base qui lui donnera son vrai id. Empêche un nom ou un prénom vide.
	 */
	public Adherent(final String nom, final String prenom) {
		if (nom == null || nom.isBlank() || prenom == null || prenom.isBlank()) {
			throw new IllegalArgumentException("Le nom et le prénom sont obligatoires");
		}
		this.id = 0;
		this.nom = nom;
		this.prenom = prenom;
	}

	/**
	 * Recrée un adhérent lu depuis la base de données, avec son id.
	 */
	public Adherent(final int id, final String nom, final String prenom) {
		this.id = id;
		this.nom = nom;
		this.prenom = prenom;
	}

	/**
	 * Getter id, renvoie l'id de l'adhérent.
	 */
	public int getId() {
		return this.id;
	}

	/**
	 * Getter nom, renvoie le nom de l'adhérent.
	 */
	public String getNom() {
		return this.nom;
	}

	/**
	 * Getter prénom, renvoie le prénom de l'adhérent.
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
	 * Redéfinition de equals pour le contains et le remove, afin qu'un adhérent
	 * soit retrouvé grâce à son id.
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

	/**
	 * Retourne un code de hachage basé sur l'id, cohérent avec equals().
	 */
	@Override
	public int hashCode() {
		return Integer.hashCode(this.id);
	}
}