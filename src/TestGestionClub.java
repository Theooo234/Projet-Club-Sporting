
public class TestGestionClub {

	public static void main(String[] args) {
		GestionClub club = new GestionClub();

		Activite foot = new ActiviteCollective("Football", "Match du jeudi", 11);
		club.ajouterAdherent(new Adherent("Martin", "Thomas"));
		club.ajouterActivite(foot);
		club.ajouterSeance(new Seance(foot, "Jeudi 18h00", 10));

		club.afficherAdherents();
		club.afficherActivites();

		club.inscrire(1, 1);
		club.afficherSeances();
		club.afficherInscrits(1);
	}

}
