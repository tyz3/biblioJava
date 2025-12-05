package controleur;
import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Scene;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import modele.Etudiant;
import modele.GestionEtudiant;

public class FenFXML_Coordo_Controleur implements Initializable
{
// ObservableList est une collection permettant ici de "stocker" les étudiants
ObservableList<Etudiant> lesEtudiants;
@FXML
private ComboBox cmb_specialite;
@FXML
private TableView<Etudiant> tvEtudiants; // Même nom que le TableView de l'interface graphique
@FXML
private TableColumn<Etudiant, String> colonneNom; // Même nom que la colonne du TableView
@FXML
private TableColumn<Etudiant, String> colonnePrenom; // Même nom que la colonne du TableView
@FXML
private TableColumn<Etudiant, String> colonneRegime; // Même nom que la colonne du TableView


 Stage deuxiemeStage; 

@Override


public void initialize(URL url, ResourceBundle rb)
{
// Alimente le ComboBox
ObservableList<String> lesSpecialites = GestionEtudiant.lesSpecialites();
cmb_specialite.setItems(lesSpecialites);
// Ajoute les données de la collection de données au TableView
lesEtudiants = GestionEtudiant.listeEtudiants(null);
tvEtudiants.setItems(lesEtudiants);
// Initialise le TableView tvEtudiants
colonneNom.setCellValueFactory(new PropertyValueFactory<Etudiant, String>("nom"));
colonnePrenom.setCellValueFactory(new PropertyValueFactory<Etudiant, String>("prenom"));
colonneRegime.setCellValueFactory(new PropertyValueFactory<Etudiant, String>("regime"));
// Pour redimensionner les colonnes automatiquement
tvEtudiants.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
}
@FXML
public void handleChangeItemTvEtudiant()
 {
 // Récupération de l'item sélectionné
 Etudiant monEtudiant = tvEtudiants.getSelectionModel().getSelectedItem();
 // "Stockage" de l'Etudiant sélectionné dans la classe MainApp
 MainApp.setMonEtudiantSelectionne(monEtudiant);
 // On précise au "MainApp" que l'on effectue une modification
 MainApp.setEtat("Modif");

 // Création de la fenêtre de confirmation
 try
 {
 deuxiemeStage = new Stage();
 deuxiemeStage.setTitle("Modification des infos");
 FXMLLoader loader = new
FXMLLoader(MainApp.class.getResource("/vue/FenFXML_modification.fxml"));

 AnchorPane rootLayout = (AnchorPane) loader.load();
 Scene scene = new Scene(rootLayout);
 deuxiemeStage.setScene(scene);
 deuxiemeStage.show();
 }
 catch (IOException e)
 {
 System.out.println("Erreur chargement seconde fenetre : " + e.getMessage());
 } 
 } 

public void handleChoixSpecialite() // Méthode qui se déclenchera au clic sur le ComboBox
{
// Récupération de l'item sélectionné dans le ComboBox
String maSpecialite = (String) cmb_specialite.getSelectionModel().getSelectedItem();
// Ajoute les données de la collection de données au TableView
lesEtudiants = GestionEtudiant.listeEtudiants(maSpecialite);
tvEtudiants.setItems(lesEtudiants);
}
// Methode appelée sur le click sur le bouton Supprimer
@FXML
private void handleSupprimerEtudiant()
{
int indexSelectionne = tvEtudiants.getSelectionModel().getSelectedIndex();
tvEtudiants.getItems().remove(indexSelectionne);
// Récupération de la collection d'Etudiant du TableView
ObservableList<Etudiant> lesEtudiants = tvEtudiants.getItems();
// "Stockage" de la liste d'Etudiant dans la classe MainApp
MainApp.setMesEtudiants(lesEtudiants);
}

@FXML
public void handleInserer()
{
MainApp.setEtat("Inser");
// Création de la fenêtre de confirmation
try
{
deuxiemeStage = new Stage();
deuxiemeStage.setTitle("Modification/Insertion des infos");
FXMLLoader loader = new FXMLLoader(MainApp.class.getResource("/vue/FenFXML_modification.fxml"));
AnchorPane rootLayout = (AnchorPane) loader.load();
Scene scene = new Scene(rootLayout);
deuxiemeStage.setScene(scene);
deuxiemeStage.show();
}
catch (IOException e)
{
System.out.println("Erreur chargement seconde fenetre : " + e.getMessage());
}
}
}