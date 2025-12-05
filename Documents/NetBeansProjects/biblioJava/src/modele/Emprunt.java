/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modele;

/**
 *
 * @author Thibaut
 */
public class Emprunt {

    private int idEmprunt;
    private int idReservation;
    private String dateDebut;
    private String dateRetourPrevu;
    private String dateRetourEffectif;

    public Emprunt() {}

    public Emprunt(int idEmprunt, int idReservation, String dateDebut,
                   String dateRetourPrevu, String dateRetourEffectif) {
        this.idEmprunt = idEmprunt;
        this.idReservation = idReservation;
        this.dateDebut = dateDebut;
        this.dateRetourPrevu = dateRetourPrevu;
        this.dateRetourEffectif = dateRetourEffectif;
    }

    public int getIdEmprunt() { return idEmprunt; }
    public void setIdEmprunt(int idEmprunt) { this.idEmprunt = idEmprunt; }

    public int getIdReservation() { return idReservation; }
    public void setIdReservation(int idReservation) { this.idReservation = idReservation; }

    public String getDateDebut() { return dateDebut; }
    public void setDateDebut(String dateDebut) { this.dateDebut = dateDebut; }

    public String getDateRetourPrevu() { return dateRetourPrevu; }
    public void setDateRetourPrevu(String dateRetourPrevu) { this.dateRetourPrevu = dateRetourPrevu; }

    public String getDateRetourEffectif() { return dateRetourEffectif; }
    public void setDateRetourEffectif(String dateRetourEffectif) { this.dateRetourEffectif = dateRetourEffectif; }

    @Override
    public String toString() {
        return "Emprunt{" +
                "idEmprunt=" + idEmprunt +
                ", idReservation=" + idReservation +
                ", dateDebut='" + dateDebut + '\'' +
                ", dateRetourPrevu='" + dateRetourPrevu + '\'' +
                ", dateRetourEffectif='" + dateRetourEffectif + '\'' +
                '}';
    }
}

