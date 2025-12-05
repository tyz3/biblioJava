 /*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMain.java to edit this template
 */
package controleur;

import java.io.IOException;
import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

/**
 *
 * @author Thibaut
 */
public class MainApp extends Application
{
    
    @Override
    public void start(Stage primaryStage)
    {
        // Ouverture de la fenêtre principale
        try
        {
            Stage premiereStage = new Stage();
            premiereStage.setTitle("Modification des infos");
            FXMLLoader loader = new FXMLLoader(MainApp.class.getResource("/vue/FXMLPrincipale.fxml"));

            AnchorPane rootLayout = (AnchorPane) loader.load();
            Scene scene = new Scene(rootLayout);
            premiereStage.setScene(scene);
            premiereStage.show();
        }
        catch (IOException e)
        {
            System.out.println("Erreur chargement de la fenetre : " + e.getMessage());
        } 
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        launch(args);
    }
    
}
