/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package modele;

/**
 *
 * @author Thibaut
 */
import java.io.*;
// Classe Entree permettant la saisie et la conversion de données saisies au clavier.
     


// Classe Entree permettant la saisie et la conversion de donnÃ©es saisies au clavier.
     

public class Entree 
{
	static BufferedReader rep = new BufferedReader(new InputStreamReader(System.in));

	public static float flottant(String msg) throws IOException  
	{
		System.out.println(msg);
		try 
		{
			float valeur = Float.parseFloat(rep.readLine());
			return valeur;
		}
		catch (NumberFormatException e)
		{
			return Entree.flottant ("Zone absente ou type incorrect, essayez a nouveau");
			
		}	
		
	}

	public static double reeldouble (String msg)  throws IOException
	{
		System.out.println(msg);
		try 
		{
			double valeur = Double.parseDouble(rep.readLine());
			return valeur;
		}
		catch (NumberFormatException e)
		{
			return Entree.reeldouble ("Zone absente ou type incorrect, essayez a nouveau");
			
		}		
	}		
	
	public static String chaine(String msg) throws IOException
 	{
		System.out.println(msg);
		String valeur = rep.readLine();
		return valeur;
	}
        
        public static float entier(String msg) throws IOException  
	{
		System.out.println(msg);
		try 
		{
			int valeur = Integer.parseInt(rep.readLine());
			return valeur;
		}
		catch (NumberFormatException e)
		{
			return Entree.flottant ("Zone absente ou type incorrect, essayez a nouveau");
			
                }
	}
        public static char car(String msg) throws IOException  
	{
		System.out.println(msg);
		try 
		{
                    
                    char valeur = rep.readLine().charAt(0);
                    return valeur;
		}
		catch (IndexOutOfBoundsException e)
		{
			return Entree.car("Vous n'avez saisi aucun caractere");
			
                }
	}
}
