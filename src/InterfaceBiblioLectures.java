import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.io.File;
import javax.imageio.ImageIO;



public class InterfaceBiblioLectures extends JFrame {
    private CardLayout gestionnairePages=new CardLayout();
    private JPanel conteneurPrincipal=new JPanel(gestionnairePages);
    
    private JPanel panneauContenu =new JPanel(new GridLayout(0,1));

    JTextField champTitre= new JTextField();
    JTextField champAuteur= new JTextField();
    JTextField champNbrPages= new JTextField();
    JTextField champGenre=new JTextField();
    JTextField champNote= new JTextField();
    JTextField champCommentaire= new JTextField();
    JTextField champTemps=new JTextField();

    private Bibliotheque monMoteurDeCalcul= new Bibliotheque(); //car utilisé pour tri et genre préf




    //liste pour stocker les livres:
    private ArrayList<Livre> maListeDeLivres= new ArrayList<>();

    public InterfaceBiblioLectures(){ //prépare la fenêtre et ajoute le conteneur
        this.setTitle("Ma bibliothèque");
        this.setSize(750,450);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.add(conteneurPrincipal);
        
        //database
        for (Livre l : DatabaseManager.chargerLivres()) {
        maListeDeLivres.add(l);
        monMoteurDeCalcul.ajouterLivre(l);
        }

        JPanel pageAccueil=creerPageAccueil();//pas besoin de new JPanel car la méthode renvoie déjà un JPanel
        conteneurPrincipal.add(pageAccueil,"Accueil");
        
        JPanel pageMenu=creerPageMenu();
        conteneurPrincipal.add(pageMenu,"MENU");

        JPanel pageAjout=creerPageAjout();
        conteneurPrincipal.add(pageAjout,"FORMULAIRE");

        JPanel pageListe=creerPageListe();
        conteneurPrincipal.add(pageListe,"LISTE");
        
        this.setVisible(true); //fait en sorte que la JFrame se montre et ne reste pas cachée dans la mémoire
    
    }
    
    private JPanel creerPageAccueil(){ 
        PanneauImage panneau= new PanneauImage("Bibliothèque.jpg");//ici on utilise PanneauImage qui hérite de JPanel au lieu de JPanel
        panneau.setLayout(new BoxLayout(panneau,BoxLayout.Y_AXIS));
        panneau.add(Box.createVerticalStrut(300));
        JButton entrer= new JButton("La lecture peut reprendre...");
        entrer.setBackground(new Color(230,200,190));
        entrer.setAlignmentX(Component.CENTER_ALIGNMENT);
        entrer.addActionListener(e -> gestionnairePages.show(conteneurPrincipal,"MENU"));// Le bouton surveille le clic e : quand on appuie, le gestionnaire (Layout) cherche dans le conteneurPrincipal la page qui possède l'étiquette "MENU" pour l'afficher à la place de l'actuelle
        //pour l'esthétique du bouton
        entrer.setFocusPainted(false); 
        entrer.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createRaisedBevelBorder(),
            BorderFactory.createEmptyBorder(5,15,5,15)));
        panneau.add(entrer);
        return panneau;
    }

    private JPanel creerPageMenu(){
        JPanel panneauMenu=new JPanel(new GridLayout(3,1,10,10));
        JButton ajout= new JButton("Ajouter un nouveau livre");
        styliserBoutons(ajout,new Color(215,190,205));
        panneauMenu.add(ajout);
        ajout.addActionListener(e->gestionnairePages.show(conteneurPrincipal,"FORMULAIRE"));
        
        JButton liste= new JButton("Consulter mes lectures");
        styliserBoutons(liste,new Color(215,190,205));
        panneauMenu.add(liste);
        liste.addActionListener(e->{majPageListe();gestionnairePages.show(conteneurPrincipal,"LISTE");});
        
        JButton quitter= new JButton("Quitter ma collection");
        styliserBoutons(quitter,new Color(230,200,190));
        panneauMenu.add(quitter);
        quitter.addActionListener(e->System.exit(0));
        
        return panneauMenu;
    }
    private JPanel creerPageAjout(){
        JPanel panneauAjout= new JPanel(new GridLayout(9,2));
       
        JLabel titre= new JLabel("Titre du livre:");
        panneauAjout.add(titre);
        panneauAjout.add(champTitre);
        
        JLabel auteur= new JLabel("Auteur du livre:");
        panneauAjout.add(auteur);
        panneauAjout.add(champAuteur); //déjà créé plus haut

        
        JLabel genre= new JLabel("Genre du livre:");
        panneauAjout.add(genre);
        panneauAjout.add(champGenre);
        
        JLabel nbrPages= new JLabel("Nombre de pages du livre:");
        panneauAjout.add(nbrPages);
        panneauAjout.add(champNbrPages);

        panneauAjout.add(new JLabel("Note (de 1 à 5) :"));
        panneauAjout.add(champNote);

        panneauAjout.add(new JLabel("Ton avis :"));
        panneauAjout.add(champCommentaire);

        panneauAjout.add(new JLabel("Temps de lecture (en heures) :"));
        panneauAjout.add(champTemps);

        JButton boutonRetour= new JButton("Retour");
        panneauAjout.add(boutonRetour);
        styliserBoutons(boutonRetour,new Color(215,200,225));
        boutonRetour.addActionListener(e->gestionnairePages.show(conteneurPrincipal,"MENU"));
        
        JButton enregistrer= new JButton("Enregistrer");
        panneauAjout.add(enregistrer);
        styliserBoutons(enregistrer,new Color(215,200,225));
        enregistrer.addActionListener(e->{
            String t= champTitre.getText(); //crée variable de texte t qui va prendre ce qu'il y a dans le champ titre
            String a= champAuteur.getText();
            String g=champGenre.getText();

            double noteSaisie= Double.parseDouble(champNote.getText());
            double tempsSaisi=Double.parseDouble(champTemps.getText());
            int np=Integer.parseInt(champNbrPages.getText());// on transforme le texte du champ en un vrai chiffre
            
            Critique maCritique=new Critique(noteSaisie,champCommentaire.getText(),tempsSaisi);
            //ajouter un try{ catch pour éviter problemes avec les nombres à entrer
            
            Livre nouveauLivre= new Livre(t,a,g,np,maCritique);
            maListeDeLivres.add(nouveauLivre); //on ajoute le nouveau livre dans notre liste
            monMoteurDeCalcul.ajouterLivre(nouveauLivre);//on l'ajoute dans cette bibliothèque pour calculs(de tri par exemple)
           
            // sécurise le livre dans la bdd
            DatabaseManager.sauvegarderLivre(nouveauLivre);

            System.out.println("Nouveau livre enregistré avec succès: "+nouveauLivre.getTitre());
            champTitre.setText(""); //nettoyage automatique du formulaire pour que l'utilisateur puisse directement saisir le livre suivant
            champAuteur.setText("");
            champGenre.setText("");
            champNbrPages.setText("");
            champNote.setText("");
            champCommentaire.setText("");
            champTemps.setText("");});
        
        return panneauAjout;
    }
    
    private JPanel creerPageListe(){
        JPanel panneauListe= new JPanel(new BorderLayout());
        JLabel titre= new JLabel("Mes lectures",SwingConstants.CENTER);//titre centré
        //titre est ajouté dans panneauOptions

        panneauListe.add(panneauContenu,BorderLayout.CENTER);
        JButton boutonRetour= new JButton("Retour au menu");
        styliserBoutons(boutonRetour,new Color(230,200,190));
        boutonRetour.addActionListener(e->gestionnairePages.show(conteneurPrincipal,"MENU"));
        panneauListe.add(boutonRetour,BorderLayout.SOUTH);
        
        JPanel panneauOptions= new JPanel(new GridLayout(2,1));
        panneauOptions.add(titre);
        JButton tri=new JButton("Trier par note");
        styliserBoutons(tri,new Color(230,200,190));
        tri.addActionListener(e->{monMoteurDeCalcul.trierParNote(maListeDeLivres);
            majPageListe();});
        panneauOptions.add(tri);
        panneauListe.add(panneauOptions,BorderLayout.NORTH);

        return panneauListe;
       


    }
    private void majPageListe(){
        panneauContenu.removeAll(); //vide le panneau central
        for(Livre l: maListeDeLivres){ //regarde chaque livre de la liste et l'ajoute au panneau
            JLabel infosLivre=new JLabel(l.getTitre()+" écrit par "+l.getAuteur());
            panneauContenu.add(infosLivre);
        }
        //on rafraîchit l'affichage
        panneauContenu.revalidate();
        panneauContenu.repaint();
    }
    
    //pour l'image du panneau d'accueil
    class PanneauImage extends JPanel{
        private Image img;
        public PanneauImage (String nom){
         try { img=ImageIO.read(new File(nom)); }
         catch(Exception e){}
        }
        @Override
        protected void paintComponent(Graphics g){
            super.paintComponent(g);
            if(img!=null){
                g.drawImage(img,0,0,getWidth(),getHeight(),this);
            }
        }
    }

    private void styliserBoutons(JButton bouton,Color couleurBouton){
        bouton.setFont(new Font("Times",Font.BOLD,14));
        bouton.setBackground(couleurBouton);
        bouton.setFocusPainted(false);
        bouton.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createRaisedBevelBorder(),
            BorderFactory.createEmptyBorder(5,15,5,15)));

    }
}
