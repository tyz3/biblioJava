/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modele;

/**
 *
 * @author Thibaut
 */
public class Pdtfab2 extends Pdtfab{
    String nomAtelier;

    public Pdtfab2(String designation, String reference, double prixVente, double coutMatiere, double coutMaindoeuvre, String nomAtelier)
    {
        super(reference, designation, prixVente, coutMatiere, coutMaindoeuvre);
        this.nomAtelier = nomAtelier;
        
    }
    
    @Override
    public void affiche()
    {
        super.affiche();
        System.out.println("Nom de l'atelier : " + nomAtelier);
 
                
    }
}

