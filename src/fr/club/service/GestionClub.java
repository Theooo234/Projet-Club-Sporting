package fr.club.service;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import fr.club.dao.ActiviteDAO;
import fr.club.dao.AdherentDAO;
import fr.club.dao.InscriptionDAO;
import fr.club.dao.SeanceDAO;
import fr.club.modele.Activite;
import fr.club.modele.Adherent;
import fr.club.modele.Seance;

/**
 * Gère les adhérents, les activités, les séances et les inscriptions du club,
 * pour séparer l'affichage de la logique métier. Les données sont enregistrées
 * en base grâce aux DAO, et gardées en mémoire pour l'affichage.
 */
public class GestionClub {
	private Map<Integer, Adherent> adherents = new LinkedHashMap<>();
	private List<Activite> activites = new ArrayList<>();
	private List<Seance> seances = new ArrayList<>();

	private final AdherentDAO adherentDAO;
	private final ActiviteDAO activiteDAO;
	private final SeanceDAO seanceDAO;
	private final InscriptionDAO inscriptionDAO;

	/**
	 * Crée les DAO avec la connexion, puis charge toutes les données de la base.
	 */
	public GestionClub(Connection connexion) throws SQLException {
		this.adherentDAO = new AdherentDAO(connexion);
		this.activiteDAO = new ActiviteDAO(connexion);
		this.seanceDAO = new SeanceDAO(connexion, activiteDAO);
		this.inscriptionDAO = new InscriptionDAO(connexion);
		chargerDonnees();
	}

	/**
	 * Lit la base et remplit la Map et les listes en mémoire. Remet aussi chaque
	 * adhérent dans les séances où il est inscrit.
	 */
	private void chargerDonnees() throws SQLException {
		for (Adherent adherent : adherentDAO.trouverTous()) {
			adherents.put(adherent.getId(), adherent);
		}
		activites.addAll(activiteDAO.trouverToutes());
		seances.addAll(seanceDAO.trouverToutes());

		for (Seance seance : seances) {
			for (int idAdherent : inscriptionDAO.trouverAdherentsDeSeance(seance.getId())) {
				seance.inscrire(adherents.get(idAdherent));
			}
		}
	}

	/**
	 * Retourne true si aucune activité n'existe encore (base vide).
	 */
	public boolean estVide() {
		return activites.isEmpty();
	}

	/**
	 * Enregistre un adhérent en base, puis l'ajoute en mémoire. Retourne l'adhérent
	 * avec l'id donné par la base.
	 */
	public Adherent ajouterAdherent(Adherent adherent) throws SQLException {
		if (adherent == null) {
			throw new IllegalArgumentException("Adhérent invalide");
		}
		Adherent enregistre = adherentDAO.ajouter(adherent);
		adherents.put(enregistre.getId(), enregistre);
		return enregistre;
	}

	/**
	 * Retourne l'adhérent correspondant à l'id. Lance une erreur si aucun adhérent
	 * n'a cet id.
	 */
	public Adherent trouverAdherent(int id) {
		Adherent adherent = adherents.get(id);
		if (adherent == null) {
			throw new IllegalArgumentException("Aucun adhérent avec l'id " + id);
		}
		return adherent;
	}

	/**
	 * Affiche tous les adhérents du club, ou "Aucun adhérent" si le club est vide.
	 */
	public void afficherAdherents() {
		if (adherents.isEmpty()) {
			System.out.println("Aucun adhérent");
		} else {
			for (Adherent adherent : adherents.values()) {
				System.out.println(adherent);
			}
		}
	}

	/**
	 * Enregistre une activité en base, puis l'ajoute en mémoire. Retourne
	 * l'activité avec l'id donné par la base.
	 */
	public Activite ajouterActivite(Activite activite) throws SQLException {
		if (activite == null) {
			throw new IllegalArgumentException("Activité invalide");
		}
		Activite enregistree = activiteDAO.ajouter(activite);
		activites.add(enregistree);
		return enregistree;
	}

	/**
	 * Affiche toutes les activités, ou "Aucune activité" si la liste est vide.
	 */
	public void afficherActivites() {
		if (activites.isEmpty()) {
			System.out.println("Aucune activité");
		} else {
			for (Activite activite : activites) {
				System.out.println(activite);
			}
		}
	}

	/**
	 * Enregistre une séance en base, puis l'ajoute en mémoire. Retourne la séance
	 * avec l'id donné par la base.
	 */
	public Seance ajouterSeance(Seance seance) throws SQLException {
		if (seance == null) {
			throw new IllegalArgumentException("Séance invalide");
		}
		Seance enregistree = seanceDAO.ajouter(seance);
		seances.add(enregistree);
		return enregistree;
	}

	/**
	 * Retourne la séance correspondant à l'id en parcourant la liste. Lance une
	 * erreur si aucune séance n'a cet id.
	 */
	public Seance trouverSeance(int id) {
		for (Seance seance : seances) {
			if (seance.getId() == id) {
				return seance;
			}
		}
		throw new IllegalArgumentException("Aucune séance avec l'id " + id);
	}

	/**
	 * Affiche toutes les séances avec leur nombre d'inscrits sur la capacité.
	 */
	public void afficherSeances() {
		if (seances.isEmpty()) {
			System.out.println("Aucune séance");
		} else {
			for (Seance seance : seances) {
				System.out.println(seance);
			}
		}
	}

	/**
	 * Affiche uniquement les séances qui ont encore des places disponibles.
	 */
	public void afficherSeancesDisponibles() {
		boolean trouve = false;
		for (Seance seance : seances) {
			if (!seance.estComplete()) {
				System.out.println(seance + " | " + seance.getPlacesRestantes() + " place(s) restante(s)");
				trouve = true;
			}
		}
		if (!trouve) {
			System.out.println("Aucune séance disponible");
		}
	}

	/**
	 * Inscrit un adhérent à une séance à partir de leurs id. Seance.inscrire
	 * vérifie d'abord les règles (complet, doublon), puis l'inscription est
	 * enregistrée en base. Si la base échoue, on annule l'inscription en mémoire.
	 */
	public void inscrire(int idAdherent, int idSeance) throws SQLException {
		Adherent adherent = trouverAdherent(idAdherent);
		Seance seance = trouverSeance(idSeance);
		seance.inscrire(adherent);
		try {
			inscriptionDAO.ajouter(idAdherent, idSeance);
		} catch (SQLException e) {
			seance.desinscrire(adherent);
			throw e;
		}
	}

	/**
	 * Désinscrit un adhérent d'une séance à partir de leurs id, en mémoire et en
	 * base.
	 */
	public void desinscrire(int idAdherent, int idSeance) throws SQLException {
		Adherent adherent = trouverAdherent(idAdherent);
		Seance seance = trouverSeance(idSeance);
		seance.desinscrire(adherent);
		try {
			inscriptionDAO.supprimer(idAdherent, idSeance);
		} catch (SQLException e) {
			seance.inscrire(adherent);
			throw e;
		}
	}

	/**
	 * Affiche les adhérents inscrits à une séance.
	 */
	public void afficherInscrits(int idSeance) {
		Seance seance = trouverSeance(idSeance);
		seance.afficherInscrits();
	}
}