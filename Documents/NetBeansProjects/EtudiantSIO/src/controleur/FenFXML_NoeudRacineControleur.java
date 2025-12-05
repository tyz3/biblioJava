/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package controleur;

import java.net.URL;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.util.ResourceBundle;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import modele.Etudiant;

/**
 * FXML Controller class
 *
 * @author Thibaut
 */
public class FenFXML_NoeudRacineControleur implements Initializable {

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }    
    
    @FXML
private void handleEnregistrer() // Methode événement sur le menu "sauvegarder"
{
try
{
ObservableList ol = MainApp.getMesEtudiants();
if (ol != null)
{
String pilote = "com.mysql.cj.jdbc.Driver";
String url = new String("jdbc:mysql://localhost/etudiant?useSSL=FALSE&characterEncoding=UTF8");
Connection conn;
Etudiant unEtudiant;
String reqInser;
Class.forName(pilote);
conn = DriverManager.getConnection(url,"root","");
Statement stmt = conn.createStatement();
// Effacement de l'existant sur la table etudiant
int nbLignes = stmt.executeUpdate("delete from etudiant");
for (int i = 0; i < ol.size(); i++)
{
unEtudiant = (Etudiant) ol.get(i);
reqInser = "Insert into etudiant values('" + unEtudiant.getNom() + "', '" + unEtudiant.getPrenom() + "'";
reqInser += ", '" + unEtudiant.getSpecialite() + "', '" + unEtudiant.getRegime() + "')";
nbLignes = stmt.executeUpdate(reqInser);
}
stmt.close();
}
}
catch(Exception e)
    {
System.out.println("Erreur requete de sauvegarde : " + e.getMessage());
}
}
@FXML
private void handleFermer() // Methode événement sur le menu "Fermer"
{
System.exit(0);
}
}

