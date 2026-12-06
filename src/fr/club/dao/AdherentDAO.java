package fr.club.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import fr.club.modele.Adherent;

/**
 * Regroupe toutes les requêtes SQL de la table adherent.
 */
public class AdherentDAO {

	private final Connection connexion;

	/**
	 * Crée le DAO avec la connexion à la base.
	 */
	public AdherentDAO(Connection connexion) {
		this.connexion = connexion;
	}

	/**
	 * Enregistre un adhérent dans la base et le retourne avec l'id généré par la
	 * base.
	 */
	public Adherent ajouter(Adherent adherent) throws SQLException {
		String sql = "INSERT INTO adherent (nom, prenom) VALUES (?, ?)";
		try (PreparedStatement ps = connexion.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
			ps.setString(1, adherent.getNom());
			ps.setString(2, adherent.getPrenom());
			ps.executeUpdate();

			try (ResultSet cles = ps.getGeneratedKeys()) {
				if (cles.next()) {
					int idGenere = cles.getInt(1);
					return new Adherent(idGenere, adherent.getNom(), adherent.getPrenom());
				}
			}
		}
		throw new SQLException("L'id de l'adhérent n'a pas été généré");
	}

	/**
	 * Retourne l'adhérent qui a cet id, ou null s'il n'existe pas.
	 */
	public Adherent trouverParId(int id) throws SQLException {
		String sql = "SELECT id, nom, prenom FROM adherent WHERE id = ?";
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
	 * Retourne tous les adhérents de la base.
	 */
	public List<Adherent> trouverTous() throws SQLException {
		List<Adherent> adherents = new ArrayList<>();
		String sql = "SELECT id, nom, prenom FROM adherent ORDER BY id";
		try (PreparedStatement ps = connexion.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
			while (rs.next()) {
				adherents.add(convertir(rs));
			}
		}
		return adherents;
	}

	/**
	 * Transforme la ligne courante du ResultSet en objet Adherent.
	 */
	private Adherent convertir(ResultSet rs) throws SQLException {
		return new Adherent(rs.getInt("id"), rs.getString("nom"), rs.getString("prenom"));
	}
}