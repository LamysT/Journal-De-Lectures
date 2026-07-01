import java.util.ArrayList; /*on va utiliser une liste dynamique,d'où les import */
import java.util.List;
//pour la méthode de tri
import java.util.Collections;
import java.util.Comparator;


public class Bibliotheque {
    private List<Livre> mesBouquins; /*je declare le nom d'une boîte pour stocker des livres */
    
    //constructeur
    public Bibliotheque(){ //parenthèses vide car l'objet qu'on crée est vide,pas encore de livre à lui donner
      this.mesBouquins=new ArrayList<>();

    }
    public List<Livre> getMesBouquins()
    {
        return this.mesBouquins;
    }
    
    
    //méthode d'ajout de bouquin
    public void ajouterLivre(Livre bouquin){
        this.mesBouquins.add(bouquin);
        System.out.println("Génial! Le livre"+bouquin.getTitre()+" a trouvé sa place dans ta collection!");
    }

    //méthode (avec boucle) d'affichage liste de bouquins
    public void afficherTouteLaBibliotheque(){
        for(Livre l:mesBouquins){
            l.afficherLivre();
            System.out.println(" ");
        }
    }

    //méthode pour trier les livres du plus au moins apprécié
    public void trierParNote(List<Livre>listeATrier){
        Comparator<Livre>maRegleDeTri=(livreA,livreB)->{
            return Double.compare(livreB.getCritique().getNote(), livreA.getCritique().getNote()); //fction compare les notes(ordre descendant)
        }; /*virgule car déclaration de la variable terminée */
        Collections.sort(mesBouquins,maRegleDeTri);
        int place=0;
        for(Livre l:mesBouquins){ //puisque la liste mesBouquins est à présent triée
            String titrel=l.getTitre();
            place++;
            System.out.println(place+ "-"+titrel);
        }
    }

}

