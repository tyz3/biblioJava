package modele;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Thibaut
 */
public class bateau_a_moteur  implements Veh_a_moteur, Veh_flottant {
    
    private int puissFiscale, puissReelle;
    private float conso, tirantEau;
    
    public bateau_a_moteur (int puisFiscale, int puissRelle, float conso, float tirantEau)
    {
        this.conso = conso;
        this.puissFiscale = puissFiscale;
        this.puissReelle = puissReelle;
        this.tirantEau = tirantEau;
    }
    
    public int rendPuissance(int i)
    {
        if (i==puissFiscale)
            return puissFiscale;
        else
            return puissReelle;
    }

    
    public float rendConso()
    {
        return conso;

    }

    public float rendTirantEau()
    {
        return tirantEau;
    }


    public void affich()
    {
        System.out.println ("Puissance fiscale : " + rendPuissance(1));      
        System.out.println ("Puissance réelle : " + rendPuissance(2));
        System.out.println ("Consommation : " + conso);    
        System.out.println ("Tirant d'eau : " + tirantEau);   

            }

}
