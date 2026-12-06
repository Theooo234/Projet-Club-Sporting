
public class testSeance {

	public static void main(String[] args) {
		Activite foot = new ActiviteCollective("Football", "Match du jeudi", 11);
		Adherent a1 = new Adherent("Martin", "Thomas");
		Adherent a2 = new Adherent("Dubois", "Marie");
		Adherent a3 = new Adherent("Leroy", "Lucas");

		Seance s = new Seance(foot, "Jeudi 18h00", 2);

		/*
		 *  Inscire 2 personnes 
		 * */
		s.inscrire(a1);
		s.inscrire(a2);
		System.out.println(s); 
		s.afficherInscrits(); 

		/*
		 * test Seance Complete doit retourner qu'elle est complete
		 * */
		try {
			s.inscrire(a3);
		} catch (IllegalArgumentException e) {
			System.out.println(e.getMessage()); 
		}

		/*
		 * test desinscire doit retourner 1/2 pour la capacite
		 * */	
		s.desinscrire(a2);
		System.out.println(s); 

		/*
		 * test adherent deja inscit mais essayde de s'inscrire ,doit retourner deja inscrit
		 * */
		try {
			s.inscrire(a1);
		} catch (IllegalArgumentException e) {
			System.out.println(e.getMessage()); 
	}
}}
