package fr.club.test;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import fr.club.dao.ConnexionBDD;

public class TestConnexion {

	public static void main(String[] args) {
		try {
			ConnexionBDD.creerTables();
			System.out.println("Connexion réussie, tables créées.");

			Connection connexion = ConnexionBDD.getConnexion();
			String sql = "SELECT name FROM sqlite_master WHERE type = 'table'";
			try (Statement statement = connexion.createStatement(); ResultSet resultat = statement.executeQuery(sql)) {
				while (resultat.next()) {
					System.out.println("- " + resultat.getString("name"));
				}
			}
		} catch (SQLException e) {
			System.out.println("Erreur JDBC : " + e.getMessage());
		} finally {
			ConnexionBDD.fermer();
		}
	}
}