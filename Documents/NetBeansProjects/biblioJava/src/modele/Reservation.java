/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modele;

/**
 *
 * @author Thibaut
 */
public class Reservation {

    private int idReservation;
    private int idUtilisateur;
    private int idLivre;
    private String dateReservation;
    private String dateExpiration;
    private String statut;

    public Reservation() {}

    public Reservation(int idReservation, int idUtilisateur, int idLivre, 
                       String dateReservation, String dateExpiration, String statut) {
        this.idReservation = idReservation;
        this.idUtilisateur = idUtilisateur;
        this.idLivre = idLivre;
        this.dateReservation = dateReservation;
        this.dateExpiration = dateExpiration;
        this.statut = statut;
    }

    public int getIdReservation() { return idReservation; }
    public void setIdReservation(int idReservation) { this.idReservation = idReservation; }

    public int getIdUtilisateur() { return idUtilisateur; }
    public void setIdUtilisateur(int idUtilisateur) { this.idUtilisateur = idUtilisateur; }

    public int getIdLivre() { return idLivre; }
    public void setIdLivre(int idLivre) { this.idLivre = idLivre; }

    public String getDateReservation() { return dateReservation; }
    public void setDateReservation(String dateReservation) { this.dateReservation = dateReservation; }

    public String getDateExpiration() { return dateExpiration; }
    public void setDateExpiration(String dateExpiration) { this.dateExpiration = dateExpiration; }

    public String getStatut() { return statut; }
    public void setStatut(String statut) { this.statut = statut; }

    @Override
    public String toString() {
        return "Reservation{" +
                "idReservation=" + idReservation +
                ", idUtilisateur=" + idUtilisateur +
                ", idLivre=" + idLivre +
                ", dateReservation='" + dateReservation + '\'' +
                ", dateExpiration='" + dateExpiration + '\'' +
                ", statut='" + statut + '\'' +
                '}';
    }
}

