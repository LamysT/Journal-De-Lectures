import java.util.HashMap;
import java.util.List;

public class Main {
    public static void main(String[] args){

        // Initialiser la base de données
        DatabaseManager.initialiserBase();
        
        // Créer la bibliothèque et CHARGER les livres déjà sauvegardés dedans
        Bibliotheque bibli = new Bibliotheque();
        
        // On récupère les livres enregistrés dans la base de données
        List<Livre> livresStockes = DatabaseManager.chargerLivres();
        for (Livre l : livresStockes) {
            bibli.ajouterLivre(l);
        }

        // Si la bibliothèque est vide (première fois), on ajoute tes exemples
        if (bibli.getMesBouquins().isEmpty()) {
            Critique critique1 = new Critique(4.5, "Incroyable!Hâte de lire le tome 2", 4.0);
            Livre livre1 = new Livre("The Cruel Prince", "Holly Black", "fiction fantasy", 544, critique1);
            DatabaseManager.sauvegarderLivre(livre1); // On le sauvegarde dans le fichier .db
            bibli.ajouterLivre(livre1);

            Critique critique2 = new Critique(1, "Ew.Pas ton meilleur travail Victor", 13.5);
            Livre livre2 = new Livre("Les Contemplations", "Victor Hugo", "poésie", 496, critique2);
            DatabaseManager.sauvegarderLivre(livre2);
            bibli.ajouterLivre(livre2);

            Critique critique3 = new Critique(4.5, "Le Mariage Parfait mais pas trop", 15);
            Livre livre3 = new Livre("Le Mariage Parfait ", "Jennifer Lawrence", "poésie", 496, critique3); 
            DatabaseManager.sauvegarderLivre(livre3);
            bibli.ajouterLivre(livre3);
        }

        // Tri et affichage console
        bibli.trierParNote(bibli.getMesBouquins());
        bibli.afficherTouteLaBibliotheque();

        //Calcul du genre le plus lu (sécurisé)
        HashMap<String, Integer> listeGenres = new HashMap<>();
        for(Livre l : bibli.getMesBouquins()){
            String genreActuel = l.getGenre();
            if(genreActuel != null) {
                listeGenres.put(genreActuel, listeGenres.getOrDefault(genreActuel, 0) + 1);
            }
        }

        // lance et affiche l'interface graphique
        InterfaceBiblioLectures fenetre = new InterfaceBiblioLectures();
        fenetre.setVisible(true);
    }
}