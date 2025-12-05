package controleur;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import modele.*;
public class FenFXML_modificationControleur implements Initializable
{
@FXML
private TextField txtNom;
@FXML
private TextField txtPrenom;
@FXML
private TextField txtSpecialite;
@FXML
private TextField txtRegime;
@FXML
private Button btnEnregistrer;
@Override
public void initialize(URL url, ResourceBundle rb)
{
String etat = MainApp.getEtat();
if (etat.equals("Modif"))
{
// Récupération de l'Etudiant sélectionné dans le TableView tvEtudiants
Etudiant monEtudiant = MainApp.getMonEtudiantSelectionne();
// Chargement des informations de l'Etudiant sélectionné dans les textField appropriés
txtNom.setText(monEtudiant.getNom());
txtPrenom.setText(monEtudiant.getPrenom());
txtSpecialite.setText(monEtudiant.getSpecialite());
txtRegime.setText(monEtudiant.getRegime());
}
else
{
txtNom.setEditable(true);
txtPrenom.setEditable(true);
}
}
@FXML
public void handleEnregistrer()
{
String etat = MainApp.getEtat();
GestionEtudiant.EnregistrerEtudiant(etat, txtNom.getText(), txtPrenom.getText(), txtSpecialite.getText(), txtRegime.getText());
Stage stage = (Stage) btnEnregistrer.getScene().getWindow();
stage.close();
}
}