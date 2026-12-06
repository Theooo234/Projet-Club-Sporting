package fr.club.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

import fr.club.modele.Activite;
import fr.club.modele.ActiviteCollective;
import fr.club.modele.ActiviteIndividuelle;

/**
 * Regroupe toutes les requêtes SQL de la table activite. Une seule table sert
 * aux deux classes filles : la colonne type indique laquelle recréer.
 */
public class ActiviteDAO {

	private final Connection connexion;

	/**
	 * Crée le DAO avec la connexion à la base.
	 */
	public ActiviteDAO(Connection connexion) {
		this.connexion = connexion;
	}

	/**
	 * Enregistre une activité (collective ou individuelle) et la retourne avec l'id
	 * généré par la base.
	 */
	public Activite ajouter(Activite activite) throws SQLException {
		String sql = "INSERT INTO activite (nom, description, type, nb_joueurs, materiel) VALUES (?, ?, ?, ?, ?)";
		try (PreparedStatement ps = connexion.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
			ps.setString(1, activite.getNom());
			ps.setString(2, activite.getDescription());
			ps.setString(3, activite.getType());

			if (activite instanceof ActiviteCollective) {
				ActiviteCollective collective = (ActiviteCollective) activite;
				ps.setInt(4, collective.getNbJoueursEquipe());
				ps.setNull(5, Types.VARCHAR);
			} else {
				ActiviteIndividuelle individuelle = (ActiviteIndividuelle) activite;
				ps.setNull(4, Types.INTEGER);
				ps.setString(5, individuelle.getMateriel());
			}
			ps.executeUpdate();

			try (ResultSet cles = ps.getGeneratedKeys()) {
				if (cles.next()) {
					return trouverParId(cles.getInt(1));
				}
			}
		}
		throw new SQLException("L'id de l'activité n'a pas été généré");
	}

	/**
	 * Retourne l'activité qui a cet id, ou null si elle n'existe pas.
	 */
	public Activite trouverParId(int id) throws SQLException {
		String sql = "SELECT * FROM activite WHERE id = ?";
		try (PreparedStatement ps = connexion.prepareStatement(sql)) {
			ps.setInt(1, id);
			try (ResultSet rs = ps.executeQuery()) {
				if (rs.next()) {
					return convertir(rs);
				}
			}
		}
		return null;
	}

	/**
	 * Retourne toutes les activités de la base.
	 */
	public List<Activite> trouverToutes() throws SQLException {
		List<Activite> activites = new ArrayList<>();
		String sql = "SELECT * FROM activite ORDER BY id";
		try (PreparedStatement ps = connexion.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
			while (rs.next()) {
				activites.add(convertir(rs));
			}
		}
		return activites;
	}

	/**
	 * Transforme la ligne courante en ActiviteCollective ou ActiviteIndividuelle
	 * selon la colonne type.
	 */
	private Activite convertir(ResultSet rs) throws SQLException {
		int id = rs.getInt("id");
		String nom = rs.getString("nom");
		String description = rs.getString("description");

		if ("Collectif".equals(rs.getString("type"))) {
			return new ActiviteCollective(id, nom, description, rs.getInt("nb_joueurs"));
		} else {
			return new ActiviteIndividuelle(id, nom, description, rs.getString("materiel"));
		}
	}
}