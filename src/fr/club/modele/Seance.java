package fr.club.modele;

import java.util.ArrayList;
import java.util.List;

/**
 * Représente une séance d'une activité du club, avec un horaire, une capacité
 * maximale et la liste des adhérents inscrits.
 */
public class Seance {
	private int id;
	private Activite activite;
	private String horaire;
	private int capaciteMax;
	private List<Adherent> inscrits = new ArrayList<>();

	/**
	 * Initialise une séance avec son activité, son horaire et sa capacité
	 * maximale.L'id vaut 0 tant que la séance n'est pas enregistrée en base et la
	 * séance commence sans inscrit. Empêche une séance sans activité ou avec une
	 * capacité nulle ou négative.
	 */
	public Seance(Activite activite, String horaire, int capaciteMax) {
		if (activite == null) {
			throw new IllegalArgumentException("Une séance doit avoir une activité");
		}
		if (capaciteMax <= 0) {
			throw new IllegalArgumentException("La capacité doit être positive");
		}
		this.id = 0;
		this.activite = activite;
		this.horaire = horaire;
		this.capaciteMax = capaciteMax;
	}

	/**
	 * Recrée une séance lue depuis la base de données, avec son id. Garde les mêmes
	 * vérifications que l'autre constructeur.
	 */
	public Seance(int id, Activite activite, String horaire, int capaciteMax) {
		if (activite == null) {
			throw new IllegalArgumentException("Une séance doit avoir une activité");
		}
		if (capaciteMax <= 0) {
			throw new IllegalArgumentException("La capacité doit être positive");
		}
		this.id = id;
		this.activite = activite;
		this.horaire = horaire;
		this.capaciteMax = capaciteMax;
	}

	/**
	 * Retourne l'id de la séance.
	 */
	public int getId() {
		return this.id;
	}

	/**
	 * Retourne l'horaire de la séance.
	 */
	public String getHoraire() {
		return this.horaire;
	}

	/**
	 * Retourne la capacité maximale de la séance.
	 */
	public int getCapaciteMax() {
		return this.capaciteMax;
	}

	/**
	 * Retourne l'activité pratiquée pendant la séance.
	 */
	public Activite getActivite() {
		return this.activite;
	}

	/**
	 * Retourne le nombre d'adhérents inscrits à la séance.
	 */
	public int getNbInscrits() {
		return this.inscrits.size();
	}

	/**
	 * Retourne le nombre de places encore disponibles.
	 */
	public int getPlacesRestantes() {
		return this.capaciteMax - inscrits.size();
	}

	/**
	 * Retourne true si la séance n'a plus de place disponible.
	 */
	public boolean estComplete() {
		return getPlacesRestantes() == 0;
	}

	/**
	 * Retourne true si l'adhérent est déjà inscrit à la séance. Utilise le equals
	 * d'Adherent, donc la comparaison se fait sur l'id.
	 */
	public boolean estInscrit(Adherent adherent) {
		return inscrits.contains(adherent);
	}

	/**
	 * Inscrit un adhérent à la séance. Refuse un adhérent null, un adhérent déjà
	 * inscrit ou une inscription quand la séance est complète.
	 */
	public void inscrire(Adherent adherent) {
		if (adherent == null) {
			throw new IllegalArgumentException("Adhérent invalide");
		}
		if (estInscrit(adherent)) {
			throw new IllegalArgumentException("Cet adhérent est déjà inscrit à cette séance");
		}
		if (estComplete()) {
			throw new IllegalArgumentException("La séance est complète");
		}
		inscrits.add(adherent);
	}

	/**
	 * Désinscrit un adhérent de la séance, ce qui libère une place. Refuse un
	 * adhérent null ou un adhérent qui n'est pas inscrit.
	 */
	public void desinscrire(Adherent adherent) {
		if (adherent == null) {
			throw new IllegalArgumentException("Adhérent invalide");
		}

		if (!estInscrit(adherent)) {
			throw new IllegalArgumentException("Cet adhérent n'est pas inscrit, il ne peut alors être desinscrit");
		}
		inscrits.remove(adherent);
	}

	/**
	 * Redéfinition du toString pour afficher l'id, l'activité, l'horaire et le
	 * nombre d'inscrits sur la capacité maximale.
	 */
	@Override
	public String toString() {
		return "Séance " + this.id + " | " + this.activite.getNom() + " | " + this.horaire + " | " + getNbInscrits()
				+ "/" + this.capaciteMax + " inscrits";
	}

	/**
	 * Affiche la liste des adhérents inscrits, ou "Aucun inscrit" si la séance est
	 * vide.
	 */
	public void afficherInscrits() {
		if (inscrits.isEmpty()) {
			System.out.println("Aucun inscrit");
		} else {
			for (Adherent adherent : inscrits) {
				System.out.println(adherent);
			}
		}
	}

}
