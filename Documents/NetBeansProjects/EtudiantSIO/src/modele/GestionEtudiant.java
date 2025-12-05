/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modele;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

/**
 *
 * @author Thibaut
 */
public class GestionEtudiant {
  

 // Méthode pour récupérer l'ensemble des Etudiants par specialite
 // pour alimenter le TableVie
public static ObservableList<Etudiant> listeEtudiants(String specialite)
 {
     ObservableList<Etudiant> lesEtudiants = FXCollections.observableArrayList();
     Etudiant unEtudiant;
     Connection conn;
     Statement stmt;
     ResultSet rs;
     String pilote = "com.mysql.cj.jdbc.Driver";
     String url = new
     String("jdbc:mysql://localhost/etudiantsio?useSSL=FALSE&characterEncoding=UTF8");
     String req;
 // Sélection des étudiants de la base etudiant
 try
 {
     Class.forName(pilote);
     conn = DriverManager.getConnection(url,"root","");
     stmt = conn.createStatement();
     if (specialite == null)
     {
         req = "Select * from etudiant";
     }
     else
     {
         req = "Select * from etudiant where specialite = '" + specialite + "'";
     }

     rs = stmt.executeQuery(req);
     while (rs.next())
     {
         unEtudiant = new Etudiant(rs.getString("nom"), rs.getString("prenom"),
                 rs.getString("specialite"), rs.getString("regime"));
         lesEtudiants.add(unEtudiant);
     }
 
     stmt.close();
     conn.close();
     return lesEtudiants;
 }
 catch (Exception e)
 {
     System.out.println("Erreur Requete SQL listeEtudiants - " + e.getMessage());
     return null;
 }
 }
 // Méthode pour récupérer les différentes spécialités des Etudiants SIO
 // pour renseigner le ComboBox

public static ObservableList<String> lesSpecialites()
 {
 ObservableList<String> lesSpes = FXCollections.observableArrayList();
 Connection conn;
 Statement stmt;
 ResultSet rs;
String pilote = "com.mysql.cj.jdbc.Driver";
String url = new
String("jdbc:mysql://localhost/etudiantsio?useSSL=FALSE&characterEncoding=UTF8");
 String req;
 // Sélection des différentes spécialités
 try
{
 Class.forName(pilote);
 conn = DriverManager.getConnection(url,"root","");
 stmt = conn.createStatement();
 req = "Select distinct specialite from etudiant";
 rs = stmt.executeQuery(req);
 while (rs.next())
 {
 lesSpes.add(rs.getString("specialite"));
 }
 stmt.close();
 conn.close();
 return lesSpes;
 }
 catch (Exception e)
 {
 System.out.println("Erreur Requete SQL listeSpecialites - " + e.getMessage());
 return null;
 
 }}

 // Méthode pour insérer ou modifier les Etudiants dans la table Etudiant
 public static void EnregistrerEtudiant(String etat, String pnom, String pprenom, String
pspecialite, String pregime)
 {
     
     
 
    Connection conn;
 Statement stmt;
 ResultSet rs;
 String pilote = "com.mysql.cj.jdbc.Driver";
 String url = new
String("jdbc:mysql://localhost/etudiantsio?useSSL=FALSE&characterEncoding=UTF8");
 String req;
 try
 {
 Class.forName(pilote);
 conn = DriverManager.getConnection(url,"root","");
 stmt = conn.createStatement();
 if (etat.equals("Modif"))
 {
 req = "update etudiant set specialite = '" + pspecialite + "', regime = '" +
pregime +"'";
 req += " where nom = '" + pnom + "' and prenom = '" + pprenom + "'";
 }
 else
 {
 req = "insert into etudiant values('" + pnom + "', '" + pprenom + "', '" +
pspecialite + "', '" + pregime + "')";
 }
 int nbLigne = stmt.executeUpdate(req);

 stmt.close();
 conn.close();
 }
 catch (Exception e)
 {
 System.out.println("Erreur Requete SQL mise à jour Etudiant - " +
e.getMessage());
 }
 
}

}


