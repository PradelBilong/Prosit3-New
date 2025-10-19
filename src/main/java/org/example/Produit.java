package org.example;

public class Produit {
    private int identifiant;
    private String libelle;
    private String marque;
    private double prix;
    private static int nombreTotalProduits = 0;

    //  CONSTRUCTEURS

    public Produit() {
        nombreTotalProduits++;
    }

    public Produit(int identifiant, String libelle, String marque) {
        this();
        this.identifiant = identifiant;
        this.libelle = libelle;
        this.marque = marque;
    }

    public Produit(int identifiant, String libelle, String marque, double prix) {
        this(identifiant, libelle, marque);
        this.setPrix(prix);
    }

    // GETTERS ET SETTERS

    public int getIdentifiant() {
        return identifiant;
    }

    public void setIdentifiant(int identifiant) {
        this.identifiant = identifiant;
    }

    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

    public String getMarque() {
        return marque;
    }

    public void setMarque(String marque) {
        this.marque = marque;
    }

    public double getPrix() {
        return prix;
    }

    public void setPrix(double prix) {
        if (prix >= 0) {
            this.prix = prix;
        }
    }

    public static int getNombreTotalProduits() {
        return nombreTotalProduits;
    }

    // METHODES DE COMPARAISON

    /*Méthode comparer avec un seul paramètre Compare l'objet courant avec un autre produit */
    public boolean comparer(Produit autreProduit) {
        return this.identifiant == autreProduit.identifiant &&
                this.libelle.equals(autreProduit.libelle) &&
                this.prix == autreProduit.prix;
    }

    /* Méthode comparer statique avec deux paramètres Compare deux produits  en paramètre */
    public static boolean comparer(Produit p1, Produit p2) {
        return p1.identifiant == p2.identifiant &&
                p1.libelle.equals(p2.libelle) &&
                p1.prix == p2.prix;
    }

    // === METHODE D'AFFICHAGE ===

    public void afficher() {
        System.out.println("- " + libelle + " (" + marque + ") - Prix: " + prix + " DT - ID: " + identifiant);
    }
}