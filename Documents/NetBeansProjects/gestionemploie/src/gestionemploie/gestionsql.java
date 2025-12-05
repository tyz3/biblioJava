/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gestionemploie;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

/**
 *
 * @author Thibaut
 */
public class gestionsql {
     /**
     * @param args the command line arguments
     */
   
     public static void main (String[] args)

         {

               Connection conn;

               Statement stmt;

               ResultSet rs;

               String pilote = "com.mysql.cj.jdbc.Driver";

               String url = new String("jdbc:mysql://localhost/gesemp?useSSL=FALSE&characterEncoding=UTF8");

               try

               {

                     Class.forName(pilote);

                     conn = DriverManager.getConnection(url,"root","");

                     stmt = conn.createStatement();

                     rs = stmt.executeQuery("select * from emp");

                     while (rs.next())

                     {

                           System.out.println("numero : " + rs.getInt(1)); // ou System.out.println("numero : " + rs.getInt("empno"));

                           System.out.println("nom : " + rs.getString(2)); // ou System.out.println("nom : " + rs.getString("ename"));

                     }

                     rs.close();

                     stmt.close();

                     conn.close();

               }                       

               catch (SQLException sqle)

               {

                     System.out.println("Erreur SQL: " + sqle.getMessage());

               }

               catch (ClassNotFoundException cnfe)

               {

                     System.out.println("Erreur SQL: " + cnfe.getMessage());

               }   

         }
}
