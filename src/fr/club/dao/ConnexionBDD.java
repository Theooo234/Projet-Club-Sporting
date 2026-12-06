package fr.club.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * Gère la connexion à la base de données SQLite et la création des tables.
 */
public class ConnexionBDD {

	private static final String URL = "jdbc:sqlite:club.db";
	private static Connection connexion;

	/**
	 * Retourne la connexion à la base. Elle est ouverte une seule fois, puis
	 * réutilisée par tous les DAO.
	 */
	public static Connection getConnexion() throws SQLException {
		if (connexion == null || connexion.isClosed()) {
			connexion = DriverManager.getConnection(URL);
			try (Statement statement = connexion.createStatement()) {
				statement.execute("PRAGMA foreign_keys = ON");
			}
		}
		return connexion;
	}

	/**
	 * Crée les tables si elles n'existent pas encore.
	 */
	public static void creerTables() throws SQLException {
		String[] requetes = {
				"CREATE TABLE IF NOT EXISTS adherent (" + "id INTEGER PRIMARY KEY AUTOINCREMENT, "
						+ "nom TEXT NOT NULL, " + "prenom TEXT NOT NULL)",

				"CREATE TABLE IF NOT EXISTS activite (" + "id INTEGER PRIMARY KEY AUTOINCREMENT, "
						+ "nom TEXT NOT NULL, " + "description TEXT, " + "type TEXT NOT NULL, " + "nb_joueurs INTEGER, "
						+ "materiel TEXT)",

				"CREATE TABLE IF NOT EXISTS seance (" + "id INTEGER PRIMARY KEY AUTOINCREMENT, "
						+ "activite_id INTEGER NOT NULL REFERENCES activite(id), " + "horaire TEXT NOT NULL, "
						+ "capacite_max INTEGER NOT NULL)",

				"CREATE TABLE IF NOT EXISTS inscription (" + "adherent_id INTEGER NOT NULL REFERENCES adherent(id), "
						+ "seance_id INTEGER NOT NULL REFERENCES seance(id), "
						+ "PRIMARY KEY (adherent_id, seance_id))" };

		try (Statement statement = getConnexion().createStatement()) {
			for (String sql : requetes) {
				statement.execute(sql);
			}
		}
	}

	/**
	 * Ferme la connexion à la fin de l'application.
	 */
	public static void fermer() {
		try {
			if (connexion != null && !connexion.isClosed()) {
				connexion.close();
			}
		} catch (SQLException e) {
			System.out.println("Erreur à la fermeture de la base : " + e.getMessage());
		}
	}
}