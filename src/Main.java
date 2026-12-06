import java.util.Scanner;

/**
 * Point d'entrée de l'application. Affiche le menu, lit les choix de
 * l'utilisateur et appelle GestionClub.
 */
public class Main {

	private static Scanner scanner = new Scanner(System.in);
	private static GestionClub club = new GestionClub();

	public static void main(String[] args) {
		initialiserDonnees();

		int choix;
		do {
			afficherMenu();
			choix = lireEntier("Votre choix : ");

			try {
				switch (choix) {
				case 1:
					ajouterAdherent();
					break;
				case 2:
					club.afficherAdherents();
					break;
				case 3:
					club.afficherActivites();
					break;
				case 4:
					club.afficherSeances();
					break;
				case 5:
					club.afficherSeancesDisponibles();
					break;
				case 6:
					inscrire();
					break;
				case 7:
					desinscrire();
					break;
				case 8:
					voirInscrits();
					break;
				case 0:
					System.out.println("Au revoir !");
					break;
				default:
					System.out.println("Choix invalide");
				}
			} catch (IllegalArgumentException e) {
				System.out.println("Erreur : " + e.getMessage());
			}

		} while (choix != 0);

		scanner.close();
	}

	/**
	 * Affiche les choix du menu.
	 */
	private static void afficherMenu() {
		System.out.println();
		System.out.println("===== CLUB SPORTING =====");
		System.out.println("1. Ajouter un adhérent");
		System.out.println("2. Lister les adhérents");
		System.out.println("3. Lister les activités");
		System.out.println("4. Lister les séances");
		System.out.println("5. Voir les séances disponibles");
		System.out.println("6. Inscrire un adhérent à une séance");
		System.out.println("7. Désinscrire un adhérent d'une séance");
		System.out.println("8. Voir les inscrits d'une séance");
		System.out.println("0. Quitter");
	}

	/**
	 * Lit un nombre entier au clavier. Redemande tant que la saisie n'est pas un
	 * nombre.
	 */
	private static int lireEntier(String message) {
		while (true) {
			System.out.print(message);
			String saisie = scanner.nextLine();
			try {
				return Integer.parseInt(saisie.trim());
			} catch (NumberFormatException e) {
				System.out.println("Veuillez entrer un nombre.");
			}
		}
	}

	/**
	 * Lit une ligne de texte au clavier.
	 */
	private static String lireTexte(String message) {
		System.out.print(message);
		return scanner.nextLine().trim();
	}

	/**
	 * Demande le nom et le prénom, puis ajoute l'adhérent au club.
	 */
	private static void ajouterAdherent() {
		String nom = lireTexte("Nom : ");
		String prenom = lireTexte("Prénom : ");
		Adherent adherent = new Adherent(nom, prenom);
		club.ajouterAdherent(adherent);
		System.out.println("Adhérent ajouté : " + adherent);
	}

	/**
	 * Affiche les adhérents et les séances disponibles, puis inscrit l'adhérent
	 * choisi à la séance choisie.
	 */
	private static void inscrire() {
		club.afficherAdherents();
		int idAdherent = lireEntier("Numéro de l'adhérent : ");
		club.afficherSeancesDisponibles();
		int idSeance = lireEntier("Numéro de la séance : ");
		club.inscrire(idAdherent, idSeance);
		System.out.println("Inscription réussie !");
	}

	/**
	 * Affiche les séances et leurs inscrits, puis désinscrit l'adhérent choisi.
	 */
	private static void desinscrire() {
		club.afficherSeances();
		int idSeance = lireEntier("Numéro de la séance : ");
		club.afficherInscrits(idSeance);
		int idAdherent = lireEntier("Numéro de l'adhérent à désinscrire : ");
		club.desinscrire(idAdherent, idSeance);
		System.out.println("Désinscription réussie !");
	}

	/**
	 * Affiche les séances, puis les inscrits de la séance choisie.
	 */
	private static void voirInscrits() {
		club.afficherSeances();
		int idSeance = lireEntier("Numéro de la séance : ");
		club.afficherInscrits(idSeance);
	}

	/**
	 * Crée quelques activités, séances et adhérents de départ, pour que le menu
	 * ne soit pas vide au lancement.
	 */
	private static void initialiserDonnees() {
		Activite foot = new ActiviteCollective("Football", "Match du jeudi", 11);
		Activite basket = new ActiviteCollective("Basket", "Entraînement", 5);
		Activite yoga = new ActiviteIndividuelle("Yoga", "Détente", "Tapis");
		Activite tennis = new ActiviteIndividuelle("Tennis", "Cours débutant", "Raquette");
		club.ajouterActivite(foot);
		club.ajouterActivite(basket);
		club.ajouterActivite(yoga);
		club.ajouterActivite(tennis);

		club.ajouterSeance(new Seance(foot, "Jeudi 18h00", 22));
		club.ajouterSeance(new Seance(basket, "Mardi 19h00", 10));
		club.ajouterSeance(new Seance(yoga, "Lundi 10h00", 2));
		club.ajouterSeance(new Seance(tennis, "Samedi 14h00", 4));

		club.ajouterAdherent(new Adherent("Martin", "Thomas"));
		club.ajouterAdherent(new Adherent("Dubois", "Marie"));
		club.ajouterAdherent(new Adherent("Leroy", "Lucas"));
	}
}