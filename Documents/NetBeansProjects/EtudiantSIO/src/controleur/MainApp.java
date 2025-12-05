package controleur;
import java.io.IOException;
import javafx.application.Application;
import javafx.collections.ObservableList;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;
import modele.Etudiant;

public class MainApp extends Application
{
    private static ObservableList<Etudiant> mesEtudiants;
 private static Etudiant monEtudiantSelectionne;
 private static String etat;
    

    public static void setMonEtudiantSelectionne(Etudiant monEtudiant)
{
monEtudiantSelectionne = monEtudiant;
}
public static Etudiant getMonEtudiantSelectionne()
{
return monEtudiantSelectionne;
}
// Getter et Setter pour l'état (insertion ou modification Etudiant)
public static void setEtat(String petat)
{
etat = petat;
}
public static String getEtat()
{
return etat;
}
// Getter et Setter pour le tableView (fenetre FenFXML_Coordo)
public static void setMesEtudiants(ObservableList<Etudiant> pmesEtudiants)
{
mesEtudiants = pmesEtudiants;
}
public static ObservableList<Etudiant> getMesEtudiants()
{
return mesEtudiants;
}
 private Stage primaryStage;
 private BorderPane rootLayout;
 
 @Override
 public void start(Stage primaryStage)
 {
 this.primaryStage = primaryStage;
 this.primaryStage.setTitle("Coordonnees etudiants SIO");
 try
 {
 // Chargement du layout racine à partir du fichier fxml file
 FXMLLoader loader = new
FXMLLoader(MainApp.class.getResource("/vue/FenFXML_NoeudRacine.fxml"));
 rootLayout = (BorderPane) loader.load();
 Scene scene = new Scene(rootLayout);
 primaryStage.setScene(scene);
 primaryStage.show();
 }
 catch (IOException e)
 {
 // Exception qui intervient si le fichier fxml file n'a pas pu être chargé
 e.printStackTrace();
 }
 affichageCoordonneesSIO();
 }
 
public Stage getPrimaryStage()
 {
 return primaryStage;
 }
 /**
 * Ouvre la scene d'affichage des etudiants.
 */
 public void affichageCoordonneesSIO()
 {
 try
 {
 // Charge le fichier fxml (FenFXML_Coordo) et le place au centre du layout principal
 FXMLLoader loader = new
FXMLLoader(MainApp.class.getResource("/vue/FenFXML_Coordo.fxml"));
 AnchorPane overviewPage = (AnchorPane) loader.load();
 rootLayout.setCenter(overviewPage);
 }
 catch (IOException e)
 {
 // Exception qui intervient si le fichier fxml file n'a pas pu être chargé
 e.printStackTrace();
 }
 }
 public static void main(String[] args)
 {
 launch(args);
 }
 
 
}