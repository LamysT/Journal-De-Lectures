public class Livre{
    private String titre;
    private String auteur;
    private String genre;
    private int nb_pages;
    private Critique critique; /*mis pour faire le lien entre les classes,1 livre<->1 seule critique */

    public Livre(String title,String author,String genre,int nb_pages,Critique critique){
        this.titre=title;
        this.auteur=author;
        this.genre=genre;
        this.nb_pages=nb_pages;
        this.critique=critique; 

    }

    public void afficherLivre(){
        System.out.println("Tu as lu "+this.titre+" par "+this.auteur);
        System.out.println("Genre du livre lu: "+this.genre);
        System.out.println("Nombre de pages lues: "+this.nb_pages);/*rajouter un(bravo!) */
    }
    
    //getter pour obtenir le titre du livre dans la classe Bibliotheque
    public String getTitre(){
        return this.titre;
    }
    public String getAuteur(){
        return this.auteur;
    }
    public double getNote(){
        return this.critique.getNote(); //on appelle le getter getNote de la classe Critique
    }
    public String getGenre(){
        return this.genre;
    }
    public Critique getCritique(){
        return this.critique;
    }
    public int getNb_pages() {
        return this.nb_pages;
    }

}