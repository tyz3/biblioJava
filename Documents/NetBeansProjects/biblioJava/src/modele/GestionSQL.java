/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modele;

/**
 *
 * @author Thibaut
 */
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class GestionSQL {

    private static final String URL = "jdbc:mysql://localhost:3306/bibliothèque";
    private static final String USER = "root";
    private static final String PASSWORD = ""; // mets ton mot de passe si tu en as un

    public static Connection getConnection() {
        try {
            Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("Connexion réussie à MySQL !");
            return connection;
        } catch (SQLException e) {
            System.out.println("Erreur connexion MySQL : " + e.getMessage());
            return null;
        }
    }
}

