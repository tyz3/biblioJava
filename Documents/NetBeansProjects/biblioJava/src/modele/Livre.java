/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modele;

/**
 *
 * @author Thibaut
 */
public class Livre {

    private int idLivre;
    private String titre;
    private String auteur;
    private String description;
    private String categorie;
    private String isbn;
    private int quantiteTotale;
    private int quantiteDisponible;

    public Livre() {}

    public Livre(int idLivre, String titre, String auteur, String description,
                 String categorie, String isbn, int quantiteTotale, int quantiteDisponible) {
        this.idLivre = idLivre;
        this.titre = titre;
        this.auteur = auteur;
        this.description = description;
        this.categorie = categorie;
        this.isbn = isbn;
        this.quantiteTotale = quantiteTotale;
        this.quantiteDisponible = quantiteDisponible;
    }

    public int getIdLivre() { return idLivre; }
    public void setIdLivre(int idLivre) { this.idLivre = idLivre; }

    public String getTitre() { return titre; }
    public void setTitre(String titre) { this.titre = titre; }

    public String getAuteur() { return auteur; }
    public void setAuteur(String auteur) { this.auteur = auteur; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getCategorie() { return categorie; }
    public void setCategorie(String categorie) { this.categorie = categorie; }

    public String getIsbn() { return isbn; }
    public void setIsbn(String isbn) { this.isbn = isbn; }

    public int getQuantiteTotale() { return quantiteTotale; }
    public void setQuantiteTotale(int quantiteTotale) { this.quantiteTotale = quantiteTotale; }

    public int getQuantiteDisponible() { return quantiteDisponible; }
    public void setQuantiteDisponible(int quantiteDisponible) { this.quantiteDisponible = quantiteDisponible; }

    @Override
    public String toString() {
        return "Livre{" +
                "idLivre=" + idLivre +
                ", titre='" + titre + '\'' +
                ", auteur='" + auteur + '\'' +
                ", description='" + description + '\'' +
                ", categorie='" + categorie + '\'' +
                ", isbn='" + isbn + '\'' +
                ", quantiteTotale=" + quantiteTotale +
                ", quantiteDisponible=" + quantiteDisponible +
                '}';
    }
}

