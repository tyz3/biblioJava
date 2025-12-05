/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modele;

/**
 *
 * @author Thibaut
 */
public class Pdtfab extends Produit{
    double coutMatiere, coutMaindoeuvre;

    public Pdtfab(String designation, String reference, double prixVente, double coutMatiere, double coutMaindoeuvre)
    {
        super(reference, designation, prixVente);
        this.coutMatiere = coutMatiere;
        this.coutMaindoeuvre = coutMaindoeuvre;
    }
    
    public void affiche()
    {
        super.affiche();
        System.out.println("Prix de la matière : " + coutMatiere + " euros");
        System.out.println("Prix de la main d'oeuvre : " + coutMaindoeuvre + " euros");
                
    }
    
    
}
