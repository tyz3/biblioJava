/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package gestionlivre;

/**
 *
 * @author Thibaut
 */

import modele.*;
import java.sql.*;
import java.io.*;
public class Gestionlivre {

    


	public static void main (String [] liste) throws IOException 	 
	{
		ensembleLivres ensliv = new ensembleLivres();
		String code, titre, auteur, editeur;
		int choix, choix2, ind=0, annéePublication;
		do
		{
			System.out.println("\nMenu general :");
			System.out.println("--------------");
			System.out.println("1 : ajouter quelques livres");
			System.out.println("2 : rechercher un livre");
			System.out.println("3 : afficher tous les livres");
			System.out.println("4 : supprimer un livre a partir de son code");
			System.out.println("5 : afficher les livres d'un auteur");
			System.out.println("6 : afficher les livres d'un editeur");
			System.out.println("7 : quitter");			
			System.out.println("");
			choix = Entree.entier("\nSaisir le choix");
 			switch (choix)
 			{
 				
				case 1 :
 					code = Entree.chaine("Code : ");
					titre = Entree.chaine("Titre : ");
					anneePublication = Entree.entier("Année de publication : ");
					auteur = Entree.chaine("Auteur : ");
					editeur = Entree.chaine("Editeur : ");
					livre l = new livre (code,titre,annéePublication,editeur,auteur);
					ensliv.ajouter(l);	
                                        break;
                                case 2 :

					do
					{
						System.out.println("\n1 : chercher a partir d'un code");
						System.out.println("2 : chercher a partir d'un titre");
						System.out.println("3 : menu principal");
						System.out.println("");
						System.out.print("Votre choix : ");
						choix2 = Entree.entier("\nSaisir le choix");
						switch(choix2)
						{
							case 1:
							{
								code = Entree.chaine("\nSaisir le code du livre");
								ind=ensliv.existe(code);								                     
                              					break;
                                		    
							}
							case 2:
							{
								titre = Entree.chaine("\nSaisir le titre du livre");
								ind=ensliv.rechTitre(titre);
								break;
							}
						}
						if (ind==-1)
							System.out.println("Livre inexistant");
						else
							ensliv.obtenirLivre(ind).affich();                                        
                                        }
					while (choix2!=3);
					break;                		
				case 3 :
 					System.out.println("");
					ensliv.obtenirListe();
                                        break;
				case 4:
				{
					code = Entree.chaine("Code du livre à supprimer :");
					ind = ensliv.existe(code);
					if (ind != -1)
					{
						ensliv.supprimer(ind);
						System.out.println("Livre supprimé");
					}
					else
						System.out.println("Livre inexistant");
			
				}
				break;
				case 5:
				{
					auteur = Entree.chaine("Auteur :");
					System.out.println("");
					ensliv.obtenirListe(auteur);
				}
				break;
				case 6:
				{
					editeur = Entree.chaine("Editeur");
					System.out.println("");
					ensliv.obtenirListeE(editeur);
				}
				break;
				case 7:
				{
					System.out.print("Au revoir");
				}

                	}
                }
                while(choix!=7);
        }
}

    

