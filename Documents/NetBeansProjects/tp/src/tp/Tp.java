package tp;

import java.util.Scanner;

public class Tp {
    static String[] tabCateg = {
        "Agriculteur", "Ouvrier", "Commerçant", "Enseignant", 
        "Cadre moyen", "Cadre supérieur", "Profession libérale", 
        "Chef d'entreprise", "Artiste"
    };

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Voici les catégories :");
        for (int i = 0; i < tabCateg.length; i++) {
            System.out.println((i+1) + " - " + tabCateg[i]);
        }

        System.out.print("\nCombien de personnes ont répondu ? ");
        int nbPers = sc.nextInt();

        int[] totalParCateg = new int[9];
        int[] zeroParCateg = new int[9];
        int[] plus50ParCateg = new int[9];

        int total = 0, zero = 0, plus50 = 0;

        for (int i = 0; i < nbPers; i++) {
            int code;
            do {
                System.out.print("\nCatégorie (1-9) pour la personne " + (i+1) + " : ");
                code = sc.nextInt();
            } while (code < 1 || code > 9);

            System.out.print("Nombre de films vus cette année : ");
            int films = sc.nextInt();
            totalParCateg[code-1]++;
            total++;
            if (films == 0) {
                zeroParCateg[code-1]++;
                zero++;
            }
            if (films > 50) {
                plus50ParCateg[code-1]++;
                plus50++;
            }
        }
    }
}
            