package fr.club.test;

import java.sql.Connection;
import java.sql.SQLException;

import fr.club.dao.ActiviteDAO;
import fr.club.dao.AdherentDAO;
import fr.club.dao.ConnexionBDD;
import fr.club.dao.InscriptionDAO;
import fr.club.dao.SeanceDAO;
import fr.club.modele.Activite;
import fr.club.modele.ActiviteCollective;
import fr.club.modele.ActiviteIndividuelle;
import fr.club.modele.Adherent;
import fr.club.modele.Seance;

public class TestDAO {

	public static void main(String[] args) {
		try {
			ConnexionBDD.creerTables();
			Connection connexion = ConnexionBDD.getConnexion();

			AdherentDAO adherentDAO = new AdherentDAO(connexion);
			ActiviteDAO activiteDAO = new ActiviteDAO(connexion);
			SeanceDAO seanceDAO = new SeanceDAO(connexion, activiteDAO);
			InscriptionDAO inscriptionDAO = new InscriptionDAO(connexion);

			/* Écriture */
			Adherent thomas = adherentDAO.ajouter(new Adherent("Martin", "Thomas"));
			Activite foot = activiteDAO.ajouter(new ActiviteCollective("Football", "Match du jeudi", 11));
			Activite yoga = activiteDAO.ajouter(new ActiviteIndividuelle("Yoga", "Détente", "Tapis"));
			Seance seance = seanceDAO.ajouter(new Seance(foot, "Jeudi 18h00", 22));
			inscriptionDAO.ajouter(thomas.getId(), seance.getId());

			/* Lecture */
			System.out.println("--- Adhérents en base ---");
			for (Adherent a : adherentDAO.trouverTous()) {
				System.out.println(a);
			}
			System.out.println("--- Activités en base ---");
			for (Activite a : activiteDAO.trouverToutes()) {
				System.out.println(a);
			}
			System.out.println("--- Séances en base ---");
			for (Seance s : seanceDAO.trouverToutes()) {
				System.out.println(s);
			}
			System.out.println("--- Inscrits à la séance " + seance.getId() + " ---");
			System.out.println("Nombre : " + inscriptionDAO.compterInscrits(seance.getId()));
			System.out.println("Id des adhérents : " + inscriptionDAO.trouverAdherentsDeSeance(seance.getId()));

		} catch (SQLException e) {
			System.out.println("Erreur JDBC : " + e.getMessage());
		} finally {
			ConnexionBDD.fermer();
		}
	}
}