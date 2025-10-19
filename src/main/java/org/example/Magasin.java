package org.example;

public class Magasin {
    private int identifiant;
    private String adresse;
    private final int capaciteMax = 5;
    private Produit[] produits;
    private int nombreProduitsActuels;

    public Magasin(int identifiant, String adresse) {
        this.identifiant = identifiant;
        this.adresse = adresse;
        this.produits = new Produit[capaciteMax];
        this.nombreProduitsActuels = 0;
    }

    //  GETTERS

    public int getIdentifiant() {
        return identifiant;
    }

    public String getAdresse() {
        return adresse;
    }

    public int getNombreProduitsActuels() {
        return nombreProduitsActuels;
    }

    // METHODES

    /*Méthode pour chercher un produit*/
    public boolean chercherProduit(Produit produit) {
        for (int i = 0; i < nombreProduitsActuels; i++) {
            if (produits[i].comparer(produit)) {
                return true;
            }
        }
        return false;
    }

    /* Méthode ajouterProduit modifiée Ajoute un produit seulement s'il n'existe pas déjà*/
    public boolean ajouterProduit(Produit produit) {
        // Vérifier si le produit existe déjà
        if (chercherProduit(produit)) {
            System.out.println(" Le produit existe déjà dans le magasin !");
            return false;
        }

        // Vérifier la capacité
        if (nombreProduitsActuels < capaciteMax) {
            produits[nombreProduitsActuels] = produit;
            nombreProduitsActuels++;
            System.out.println(" Produit ajouté avec succès !");
            return true;
        } else {
            System.out.println(" Capacité maximale atteinte !");
            return false;
        }
    }

    /* Méthode pour supprimer un produit*/
    public boolean supprimerProduit(Produit produit) {
        for (int i = 0; i < nombreProduitsActuels; i++) {
            if (produits[i].comparer(produit)) {
                // Décaler les éléments pour combler le vide
                for (int j = i; j < nombreProduitsActuels - 1; j++) {
                    produits[j] = produits[j + 1];
                }
                produits[nombreProduitsActuels - 1] = null;
                nombreProduitsActuels--;
                System.out.println(" Produit supprimé avec succès !");
                return true;
            }
        }
        System.out.println(" Produit non trouvé dans le magasin !");
        return false;
    }

    /*Méthode statique pour comparer deux magasins*/
    public static Magasin magasinAvecPlusProduits(Magasin magasin1, Magasin magasin2) {
        if (magasin1.nombreProduitsActuels > magasin2.nombreProduitsActuels) {
            return magasin1;
        } else if (magasin2.nombreProduitsActuels > magasin1.nombreProduitsActuels) {
            return magasin2;
        } else {
            System.out.println("Les deux magasins ont le même nombre de produits.");
            return magasin1; // Retourne arbitrairement le premier en cas d'égalité
        }
    }

    // METHODE D'AFFICHAGE

    public void afficherCaracteristiques() {
        System.out.println("\n=== MAGASIN ID: " + identifiant + " ===");
        System.out.println("Adresse: " + adresse);
        System.out.println("Produits: " + nombreProduitsActuels + "/" + capaciteMax);

        if (nombreProduitsActuels > 0) {
            System.out.println("Liste des produits:");
            for (int i = 0; i < nombreProduitsActuels; i++) {
                produits[i].afficher();
            }
        }
    }
}