package controleur;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

public class MainApp extends Application {

    @Override
    public void start(Stage primaryStage) {
        try {
            // Charge le FXML de la fenêtre d'inscription
            FXMLLoader loader = new FXMLLoader(getClass().getResource("inscriptionFXML.fxml"));
            AnchorPane rootLayout = loader.load();

            // Crée la scène et affiche la fenêtre
            Scene scene = new Scene(rootLayout);
            primaryStage.setTitle("Inscription");
            primaryStage.setScene(scene);
            primaryStage.show();

        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Erreur chargement fenetre principale : " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
