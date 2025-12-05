import modele.*;
import java.io.*;
public class NewMain
{
    public static void main(String[] args) throws IOException
    {
        String nom;
        float noteOrale, noteEcrit;
        Eleve[] t = new Eleve[3];
        for(int i=0; i < 3; i++)
        {
            nom = Entree.chaine("Saisir le nom de l'eleve " + i + " : ");
            noteOrale = Entree.flottant("Saisir sa note orale : ");
            noteEcrit = Entree.flottant("Saisir sa note orale : ");
            t[i] = new Eleve();
            t[i].initial(nom, noteEcrit, noteOrale);
        }
        System.out.println("Vous avez créé 3 élèves :");
        for(int i=0; i < 3; i++)
        {
            t[i].affich();
        }
    }
    
}
