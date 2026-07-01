import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DatabaseManager {
    
    // Le fichier SQLite s'appellera carnet_lecture.db et se créera à la racine du projet
    private static final String URL = "jdbc:sqlite:./carnet_lecture.db";

    // Établir une connexion avec la base de données
   // Établir une connexion avec la base de données
    public static Connection connecter() throws SQLException {
        try {
            // Force Java à charger et enregistrer le pilote SQLite
            Class.forName("org.sqlite.JDBC");
        } catch (ClassNotFoundException e) {
            System.out.println("Le pilote SQLite JAR n'est pas détecté par VS Code ! " + e.getMessage());
        }
        return DriverManager.getConnection(URL);
    }

    // Crée la table automatique au lancement si elle n'existe pas encore
    public static void initialiserBase() {
        String sql = "CREATE TABLE IF NOT EXISTS livres ("
                + " id INTEGER PRIMARY KEY AUTOINCREMENT,"
                + " titre TEXT NOT NULL,"
                + " auteur TEXT,"
                + " genre TEXT,"
                + " nb_pages INTEGER,"
                + " note REAL,"
                + " commentaire TEXT,"
                + " temps_lecture REAL"
                + ");";

        try (Connection conn = connecter(); Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
        } catch (SQLException e) {
            System.out.println("Erreur d'initialisation de la BDD : " + e.getMessage());
        }
    }

    // Insérer un nouveau livre
    public static void sauvegarderLivre(Livre livre) {
        String sql = "INSERT INTO livres(titre, auteur, genre, nb_pages, note, commentaire, temps_lecture) VALUES(?,?,?,?,?,?,?)";

        try (Connection conn = connecter(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, livre.getTitre());
            pstmt.setString(2, livre.getAuteur());
            pstmt.setString(3, livre.getGenre());
            pstmt.setInt(4, livre.getNb_pages()); // Utilise le getter qu'on va ajouter à Livre.java
            pstmt.setDouble(5, livre.getCritique().getNote());
            pstmt.setString(6, livre.getCritique().getCommentaire());
            pstmt.setDouble(7, livre.getCritique().getTemps());
            
            pstmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Erreur lors de la sauvegarde du livre : " + e.getMessage());
        }
    }

    // Charger tous les livres stockés
    public static List<Livre> chargerLivres() {
        List<Livre> liste = new ArrayList<>();
        String sql = "SELECT * FROM livres";

        try (Connection conn = connecter(); Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Critique critique = new Critique(
                    rs.getDouble("note"),
                    rs.getString("commentaire"),
                    rs.getDouble("temps_lecture")
                );
                Livre livre = new Livre(
                    rs.getString("titre"),
                    rs.getString("auteur"),
                    rs.getString("genre"),
                    rs.getInt("nb_pages"),
                    critique
                );
                liste.add(livre);
            }
        } catch (SQLException e) {
            System.out.println("Erreur lors du chargement des livres : " + e.getMessage());
        }
        return liste;
    }
}
