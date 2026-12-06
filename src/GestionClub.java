import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Gère les adhérents, les activités, les séances et les inscriptions du club.
 * pour séparer l'affichage de la logique métier.
 */
public class GestionClub {
	private Map<Integer, Adherent> adherents = new HashMap<>();
	private List<Activite> activites = new ArrayList<>();
	private List<Seance> seances = new ArrayList<>();

	/**
	 * Ajoute un adhérent au club. Il est rangé dans la Map avec son id comme clé.
	 */
	public void ajouterAdherent(Adherent adherent) {
		if (adherent == null) {
			throw new IllegalArgumentException("Adhérent invalide");
		}
		adherents.put(adherent.getId(), adherent);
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
	 * Ajoute une activité au club.
	 */
	public void ajouterActivite(Activite activite) {
		if (activite == null) {
			throw new IllegalArgumentException("Activité invalide");
		}
		activites.add(activite);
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
	 * Ajoute une séance au club.
	 */
	public void ajouterSeance(Seance seance) {
		if (seance == null) {
			throw new IllegalArgumentException("Séance invalide");
		}
		seances.add(seance);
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
	 * Inscrit un adhérent à une séance à partir de leurs id. 
	 */
	public void inscrire(int idAdherent, int idSeance) {
		Adherent adherent = trouverAdherent(idAdherent);
		Seance seance = trouverSeance(idSeance);
		seance.inscrire(adherent);
	}

	/**
	 * Désinscrit un adhérent d'une séance à partir de leurs id.
	 */
	public void desinscrire(int idAdherent, int idSeance) {
		Adherent adherent = trouverAdherent(idAdherent);
		Seance seance = trouverSeance(idSeance);
		seance.desinscrire(adherent);
	}

	/**
	 * Affiche les adhérents inscrits à une séance.
	 */
	public void afficherInscrits(int idSeance) {
		Seance seance = trouverSeance(idSeance);
		seance.afficherInscrits();
	}
}
