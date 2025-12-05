package modele;

public class Eleve
{
    String nom;
    float noteE;
    float noteO;    
    static int nbEleves;

    public static int getNbEleves()
    {
        return nbEleves;
    }
    public Eleve comparMoyenne(Eleve e1)
    {
        if (e1.moyenne() > this.moyenne())
        {
            return e1;
        }
        else
        {
            return this;
        }
    }
    
    public Eleve meilleur(Eleve[] tabEleves)
    {
        Eleve leMeilleur = tabEleves[0];
        for (int i=1; i < tabEleves.length; i++)
        {
            if (leMeilleur.moyenne() < tabEleves[i].moyenne())
            {
                leMeilleur = tabEleves[i];
            }
        }
        return leMeilleur;
    }
    
    public void initial(String pnom, float pnoteE, float pnoteO)
    {
        nom = pnom;
        noteE = pnoteE;
        noteO = pnoteO;
        nbEleves++;
    }

    public float moyenne()
    {
        return (((noteE * 2) + noteO)/3);
    }
    public void affich()
    {
        System.out.println("L'élève " + nom + " a une moyenne de " + moyenne());
    }
}
