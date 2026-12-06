package fr.club.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import fr.club.modele.Activite;
import fr.club.modele.Seance;

/**
 * Regroupe toutes les requêtes SQL de la table seance. Utilise ActiviteDAO pour
 * recréer l'activité de chaque séance.
 */
public class SeanceDAO {

	private final Connection connexion;
	private final ActiviteDAO activiteDAO;

	/**
	 * Crée le DAO avec la connexion à la base et le DAO des activités.
	 */
	public SeanceDAO(Connection connexion, ActiviteDAO activiteDAO) {
		this.connexion = connexion;
		this.activiteDAO = activiteDAO;
	}

	/**
	 * Enregistre une séance et la retourne avec l'id généré par la base. L'activité
	 * de la séance doit déjà être enregistrée dans la base.
	 */
	public Seance ajouter(Seance seance) throws SQLException {
		String sql = "INSERT INTO seance (activite_id, horaire, capacite_max) VALUES (?, ?, ?)";
		try (PreparedStatement ps = connexion.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
			ps.setInt(1, seance.getActivite().getId());
			ps.setString(2, seance.getHoraire());
			ps.setInt(3, seance.getCapaciteMax());
			ps.executeUpdate();

			try (ResultSet cles = ps.getGeneratedKeys()) {
				if (cles.next()) {
					return new Seance(cles.getInt(1), seance.getActivite(), seance.getHoraire(),
							seance.getCapaciteMax());
				}
			}
		}
		throw new SQLException("L'id de la séance n'a pas été généré");
	}

	/**
	 * Retourne la séance qui a cet id, ou null si elle n'existe pas.
	 */
	public Seance trouverParId(int id) throws SQLException {
		String sql = "SELECT id, activite_id, horaire, capacite_max FROM seance WHERE id = ?";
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
	 * Retourne toutes les séances de la base.
	 */
	public List<Seance> trouverToutes() throws SQLException {
		List<Seance> seances = new ArrayList<>();
		String sql = "SELECT id, activite_id, horaire, capacite_max FROM seance ORDER BY id";
		try (PreparedStatement ps = connexion.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
			while (rs.next()) {
				seances.add(convertir(rs));
			}
		}
		return seances;
	}

	/**
	 * Transforme la ligne courante en Seance, en allant chercher son activité.
	 */
	private Seance convertir(ResultSet rs) throws SQLException {
		Activite activite = activiteDAO.trouverParId(rs.getInt("activite_id"));
		return new Seance(rs.getInt("id"), activite, rs.getString("horaire"), rs.getInt("capacite_max"));
	}
}