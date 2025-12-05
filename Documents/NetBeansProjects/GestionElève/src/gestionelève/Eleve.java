/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package gestionelève;

/**
 *
 * @author Thibaut
 */

public class Eleve {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
    }


    private String nom;
    private double noteOral;
    private double noteEcrit;

    private static int nbeleves = 0;

    public void initial(String nom, double noteOral, double noteEcrit) {
        this.nom = nom;
        this.noteOral = noteOral;
        this.noteEcrit = noteEcrit;
        nbeleves++; 
    } 

    private double moyenne() {
        return (2 * noteEcrit + noteOral) / 3.0;
    }

    public void affiche() {
        System.out.println("Nom : " + nom + " | Moyenne : " + moyenne());
    }

    public static int getNbeleves() {
        return nbeleves;
    }
}

    
     

    