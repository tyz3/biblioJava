/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package assuranceauto;

/**
 *
 * @author Thibaut
 */
public class AssuranceAuto {
    public static void main(String[] args) throws Exception {
        int age, anneePermis, nbAccidents, anciennete;

        System.out.print("Entrez l'âge du conducteur : ");
        age = lireEntier();
        if (age < 17) {
            System.out.println("Le conducteur doit avoir au moins 17 ans.");
            return;
        }

        System.out.print("Depuis combien d'années le conducteur a-t-il son permis ? ");
        anneePermis = lireEntier();
        if (anneePermis < 0) {
            System.out.println("Le nombre d'années de permis doit être positif ou nul.");
            return;
        }

        System.out.print("Nombre d'accidents responsables : ");
        nbAccidents = lireEntier();
        if (nbAccidents < 0) {
            System.out.println("Le nombre d'accidents doit être positif ou nul.");
            return;
        }

        System.out.print("Ancienneté dans la compagnie (en années) : ");
        anciennete = lireEntier();
        if (anciennete < 0) {
            System.out.println("L'ancienneté doit être positive ou nulle.");
            return;
        }

        int points = 0;
        if (age >= 25) points += 1;
        if (anneePermis >= 2) points += 1;
        points -= nbAccidents;

        if (points < 0) {
            System.out.println("Refus d'assurance");
            return;
        }

        if (anciennete >= 1) points += 1;

        String tarif;
        if (points == 0) tarif = "bleu";
        else if (points == 1) tarif = "vert";
        else if (points == 2) tarif = "orange";
        else tarif = "rouge";

        System.out.println("La famille de tarif appliquée est : " + tarif);
    }

    static int lireEntier() throws Exception {
        int valeur = 0;
        int compteur;
        boolean negatif = false;

        compteur = System.in.read();
        while (compteur == '\n' || compteur == '\r' || compteur == ' ') compteur = System.in.read();

        if (compteur == '-') {
            negatif = true;
            compteur = System.in.read();
        }

        while (compteur >= '0' && compteur <= '9') {
            valeur = valeur * 10 + (compteur - '0');
            compteur = System.in.read();
        }

        return negatif ? -valeur : valeur;
    }
}
