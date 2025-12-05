package modele;

public class Produit
{
    String reference, designation;
    double prixVente;
    
    public Produit(String reference, String designation, double prixVente)
    {
        this.designation = designation;
        this.reference = reference;
        this.prixVente = prixVente;
    }    
    public void affiche()
    {
        System.out.println("Référence : " + reference);
        System.out.println("Désignation : " + designation);
        System.out.println("Prix de vente : " + prixVente + " euros");
    }
}
    

