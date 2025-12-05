package modele;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Thibaut
 */
public class livre {
    String code, titre, auteur, editeur;
    int anneePublication;
    
    public livre(String code, String titre, int anneePublication, String auteur, String editeur){
        this.code = code;
        this.titre = titre;
        this.auteur = auteur;
        this.editeur = editeur;
        this.anneePublication = anneePublication;
    }
        
    public String getCode()
        {
            return code;
        }
    
    public String getTitre()
    {
        return titre;
    }
    
    public String getEditeur()
    {
        return editeur;
    }
    
    public String getAuteur(){
        return auteur;
    }
    
    
    public int getAnneePublication()
    {
        return anneePublication;
    }
    
    public void affich()
    {
        System.out.println("Code du livre: " + code);
        System.out.println("Titre du livre : " + titre);
        System.out.println("Année de publication : " + anneePublication);
        System.out.println("Nom de l'auteur : " + auteur);
        System.out.println("Nom de l'éditeur : " + editeur);

        
    }
    
}

