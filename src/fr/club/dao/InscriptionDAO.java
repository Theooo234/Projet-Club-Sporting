package fr.club.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * Regroupe toutes les requêtes SQL de la table inscription, qui relie les
 * adhérents aux séances.
 */
public class InscriptionDAO {

	private final Connection connexion;

	/**
	 * Crée le DAO avec la connexion à la base.
	 */
	public InscriptionDAO(Connection connexion) {
		this.connexion = connexion;
	}

	/**
	 * Enregistre l'inscription d'un adhérent à une séance.
	 */
	public void ajouter(int adherentId, int seanceId) throws SQLException {
		String sql = "INSERT INTO inscription (adherent_id, seance_id) VALUES (?, ?)";
		try (PreparedStatement ps = connexion.prepareStatement(sql)) {
			ps.setInt(1, adherentId);
			ps.setInt(2, seanceId);
			ps.executeUpdate();
		}
	}

	/**
	 * Supprime l'inscription d'un adhérent à une séance.
	 */
	public void supprimer(int adherentId, int seanceId) throws SQLException {
		String sql = "DELETE FROM inscription WHERE adherent_id = ? AND seance_id = ?";
		try (PreparedStatement ps = connexion.prepareStatement(sql)) {
			ps.setInt(1, adherentId);
			ps.setInt(2, seanceId);
			ps.executeUpdate();
		}
	}

	/**
	 * Retourne le nombre d'inscrits à une séance.
	 */
	public int compterInscrits(int seanceId) throws SQLException {
		String sql = "SELECT COUNT(*) FROM inscription WHERE seance_id = ?";
		try (PreparedStatement ps = connexion.prepareStatement(sql)) {
			ps.setInt(1, seanceId);
			try (ResultSet rs = ps.executeQuery()) {
				if (rs.next()) {
					return rs.getInt(1);
				}
			}
		}
		return 0;
	}

	/**
	 * Retourne les id des adhérents inscrits à une séance.
	 */
	public List<Integer> trouverAdherentsDeSeance(int seanceId) throws SQLException {
		List<Integer> ids = new ArrayList<>();
		String sql = "SELECT adherent_id FROM inscription WHERE seance_id = ?";
		try (PreparedStatement ps = connexion.prepareStatement(sql)) {
			ps.setInt(1, seanceId);
			try (ResultSet rs = ps.executeQuery()) {
				while (rs.next()) {
					ids.add(rs.getInt("adherent_id"));
				}
			}
		}
		return ids;
	}
}