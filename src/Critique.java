import javax.swing.JOptionPane;

public class Critique {
    private double note;
    private String commentaire;
    private double temps_lecture;

    public Critique(double stars,String avis,double temps_lecture){
        this.commentaire=avis;
        this.temps_lecture=temps_lecture;
        if(stars >=1 && stars<= 5){
           this.note=stars; 
        }else{
            JOptionPane.showMessageDialog( /*methode statique affichant boite de dialogue */
                null,/*fenetre liee a aucune autre,boite au centre de l'ecran */
                 "Choisis un autre nombre d'étoiles ⭐ma star ⭐ ",
                 "Cher membre du Cercle des lecteurs,une erreur s'est glissée...",
                JOptionPane.WARNING_MESSAGE /*type de message */

            );

        }
        
        
    }
     /*les getters pour récupérer les infos */
     public double getNote(){
        return this.note;
    }
    public String getCommentaire(){
        return this.commentaire;
    }
    public double getTemps(){
        return this.temps_lecture;
    }

}
