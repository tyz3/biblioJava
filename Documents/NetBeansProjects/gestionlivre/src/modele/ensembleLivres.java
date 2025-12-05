/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modele;

import java.util.ArrayList;

/**
 *
 * @author Thibaut
 */
public class ensembleLivres {
    private ArrayList<livre> livre;

    public ensembleLivres() {  
        livre = new ArrayList<>();

    } 
    public int existe(String code)
    {
        for (livre livre : livre) 
        {
        if (livre.getCode().equals(code)) 
        {
            return   code;
        }
    }
    return -1;
                
    }
    
    public int rechTitre(String code)
    {
        
    }
    
}
