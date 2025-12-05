  /*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package factorielle;

/**
 *
 * @author Thibaut
 */

public class Factorielle {
    public static double factorielle(int n) {
        double resultat = 1;
        for (int i = 1; i <= n; i++) {
            resultat *= i;
        }
        return resultat;
    }

    public static void main(String[] args) {
   
            System.out.println("Entrez un nombre entre 1 et 10: ");
            int nb = rep.Readline();


      
        System.out.println("Factorielle de " + nb + " = " + factorielle(nb));
    }


