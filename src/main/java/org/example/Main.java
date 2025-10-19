package org.example;
import java.util.Scanner;

public class Main {
    private static Scanner sc= new Scanner(System.in);
    private static Produit[] produits = new Produit[10];
    private static int nombreProduits = 0;
    private static Magasin[] magasins = new Magasin[10];
    private static int nombreMagasins = 0;

    public static void main(String[] args) {
        System.out.println("=== PROSIT 3 - AMÉLIORATIONS GESTION MAGASINS ===");
        System.out.println("=== logonedigital-itsolutions ===\n");
        System.out.println(" Résolution des problèmes de redondance et nouvelles fonctionnalités");

        // Créer quelques données de test
        initialiserDonneesTest();

        int choix;

        do {
            afficherMenu();
            System.out.print("Votre choix : ");
            choix = sc.nextInt();
            sc.nextLine();

            switch (choix) {
                case 1:
                    testerComparaisonProduits();
                    break;
                case 2:
                    chercherProduitDansMagasin();
                    break;
                case 3:
                    ajouterProduitSansDoublon();
                    break;
                case 4:
                    supprimerProduit();
                    break;
                case 5:
                    comparerMagasins();
                    break;
                case 6:
                    afficherStatistiques();
                    break;
                case 7:
                    creerProduit();
                    break;
                case 8:
                    creerMagasin();
                    break;
                case 0:
                    System.out.println("Merci d'avoir utilisé le programme Prosit 3 !");
                    break;
                default:
                    System.out.println(" Choix invalide !");
            }

            System.out.println();
        } while (choix != 0);
    }

    private static void afficherMenu() {
        System.out.println("=== MENU AMÉLIORATIONS ===");
        System.out.println("1. Tester la comparaison de produits");
        System.out.println("2. Chercher un produit dans un magasin");
        System.out.println("3. Ajouter produit (sans doublon)");
        System.out.println("4. Supprimer un produit d'un magasin");
        System.out.println("5. Comparer deux magasins");
        System.out.println("6. Afficher les statistiques");
        System.out.println("7. Créer un nouveau produit");
        System.out.println("8. Créer un nouveau magasin");
        System.out.println("0. Quitter");

    }

    /*Initialise quelques données de test*/
    private static void initialiserDonneesTest() {
        // Créer quelques produits
        produits[nombreProduits++] = new Produit(101, "Lait", "Delice", 0.700);
        produits[nombreProduits++] = new Produit(102, "Yaourt", "Vitalait", 1.500);
        produits[nombreProduits++] = new Produit(103, "Fromage", "President", 8.900);
        produits[nombreProduits++] = new Produit(104, "Jus", "Fruity", 2.300);

        // Créer quelques magasins
        magasins[nombreMagasins++] = new Magasin(1, "123 Avenue Habib Bourguiba, Tunis");
        magasins[nombreMagasins++] = new Magasin(2, "456 Rue de la Liberté, Sfax");

        // Ajouter quelques produits aux magasins
        magasins[0].ajouterProduit(produits[0]);
        magasins[0].ajouterProduit(produits[1]);
        magasins[1].ajouterProduit(produits[2]);

        System.out.println(" Données de test initialisées !");
    }

    /*Tester les méthodes de comparaison*/
    private static void testerComparaisonProduits() {
        if (nombreProduits < 2) {
            System.out.println(" Créez au moins 2 produits pour tester.");
            return;
        }

        System.out.println("\n=== TEST COMPARAISON DE PRODUITS ===");

        // Afficher les produits disponibles
        System.out.println("Produits disponibles:");
        for (int i = 0; i < nombreProduits; i++) {
            System.out.println((i + 1) + ". " + produits[i].getLibelle() + " (ID: " + produits[i].getIdentifiant() + ")");
        }

        System.out.print("Choisir le premier produit (numéro) : ");
        int choix1 = sc.nextInt() - 1;
        System.out.print("Choisir le deuxième produit (numéro) : ");
        int choix2 = sc.nextInt() - 1;

        if (choix1 < 0 || choix1 >= nombreProduits || choix2 < 0 || choix2 >= nombreProduits) {
            System.out.println(" Choix invalide !");
            return;
        }

        Produit p1 = produits[choix1];
        Produit p2 = produits[choix2];

        // Test méthode d'instance avec un paramètre
        boolean result1 = p1.comparer(p2);
        System.out.println("\n1. Méthode instance (p1.comparer(p2)) : " + result1);

        // Test méthode statique avec deux paramètres
        boolean result2 = Produit.comparer(p1, p2);
        System.out.println("2. Méthode statique (Produit.comparer(p1, p2)) : " + result2);

        if (result1 && result2) {
            System.out.println(" Les deux produits sont identiques !");
        } else {
            System.out.println(" Les produits sont différents !");
        }
    }

    /*Question 2 : Chercher un produit dans un magasin*/
    private static void chercherProduitDansMagasin() {
        if (nombreMagasins == 0 || nombreProduits == 0) {
            System.out.println(" Créez d'abord des magasins et des produits.");
            return;
        }

        System.out.println("\n=== RECHERCHE DE PRODUIT ===");

        // Choisir un magasin
        System.out.println("Magasins disponibles:");
        for (int i = 0; i < nombreMagasins; i++) {
            System.out.println((i + 1) + ". Magasin " + magasins[i].getIdentifiant() + " - " + magasins[i].getAdresse());
        }
        System.out.print("Choisir un magasin (numéro) : ");
        int choixMagasin = sc.nextInt() - 1;

        if (choixMagasin < 0 || choixMagasin >= nombreMagasins) {
            System.out.println(" Magasin invalide !");
            return;
        }

        // Choisir un produit
        System.out.println("Produits disponibles:");
        for (int i = 0; i < nombreProduits; i++) {
            System.out.println((i + 1) + ". " + produits[i].getLibelle() + " (ID: " + produits[i].getIdentifiant() + ")");
        }
        System.out.print("Choisir un produit à rechercher (numéro) : ");
        int choixProduit = sc.nextInt() - 1;

        if (choixProduit < 0 || choixProduit >= nombreProduits) {
            System.out.println(" Produit invalide !");
            return;
        }

        // Rechercher le produit
        boolean trouve = magasins[choixMagasin].chercherProduit(produits[choixProduit]);
        System.out.println(" Résultat de la recherche : " + (trouve ? "PRODUIT TROUVÉ " : "PRODUIT NON TROUVÉ !!!!"));
    }

    /* Question 3 : Ajouter un produit sans doublon*/
    private static void ajouterProduitSansDoublon() {
        if (nombreMagasins == 0 || nombreProduits == 0) {
            System.out.println(" Créez d'abord des magasins et des produits.");
            return;
        }

        System.out.println("\n=== AJOUT SANS DOUBLON ===");

        // Choisir un magasin
        System.out.println("Magasins disponibles:");
        for (int i = 0; i < nombreMagasins; i++) {
            System.out.println((i + 1) + ". Magasin " + magasins[i].getIdentifiant());
        }
        System.out.print("Choisir un magasin (numéro) : ");
        int choixMagasin = sc.nextInt() - 1;

        if (choixMagasin < 0 || choixMagasin >= nombreMagasins) {
            System.out.println(" Magasin invalide !");
            return;
        }

        // Choisir un produit
        System.out.println("Produits disponibles:");
        for (int i = 0; i < nombreProduits; i++) {
            System.out.println((i + 1) + ". " + produits[i].getLibelle() + " (ID: " + produits[i].getIdentifiant() + ")");
        }
        System.out.print("Choisir un produit à ajouter (numéro) : ");
        int choixProduit = sc.nextInt() - 1;

        if (choixProduit < 0 || choixProduit >= nombreProduits) {
            System.out.println(" Produit invalide !");
            return;
        }

        // Ajouter le produit (la méthode gère déjà les doublons)
        magasins[choixMagasin].ajouterProduit(produits[choixProduit]);
    }

    /*Supprimer un produit d'un magasin*/
    private static void supprimerProduit() {
        if (nombreMagasins == 0 || nombreProduits == 0) {
            System.out.println(" Créez d'abord des magasins et des produits.");
            return;
        }

        System.out.println("\n=== SUPPRESSION DE PRODUIT ===");

        // Choisir un magasin
        System.out.println("Magasins disponibles:");
        for (int i = 0; i < nombreMagasins; i++) {
            System.out.println((i + 1) + ". Magasin " + magasins[i].getIdentifiant());
        }
        System.out.print("Choisir un magasin (numéro) : ");
        int choixMagasin = sc.nextInt() - 1;

        if (choixMagasin < 0 || choixMagasin >= nombreMagasins) {
            System.out.println(" Magasin invalide !");
            return;
        }

        // Choisir un produit
        System.out.println("Produits disponibles:");
        for (int i = 0; i < nombreProduits; i++) {
            System.out.println((i + 1) + ". " + produits[i].getLibelle() + " (ID: " + produits[i].getIdentifiant() + ")");
        }
        System.out.print("Choisir un produit à supprimer (numéro) : ");
        int choixProduit = sc.nextInt() - 1;

        if (choixProduit < 0 || choixProduit >= nombreProduits) {
            System.out.println(" Produit invalide !");
            return;
        }

        // Supprimer le produit
        magasins[choixMagasin].supprimerProduit(produits[choixProduit]);
    }

    /*Comparer deux magasins*/
    private static void comparerMagasins() {
        if (nombreMagasins < 2) {
            System.out.println(" Créez au moins 2 magasins pour comparer.");
            return;
        }

        System.out.println("\n=== COMPARAISON DE MAGASINS ===");

        System.out.println("Magasins disponibles:");
        for (int i = 0; i < nombreMagasins; i++) {
            System.out.println((i + 1) + ". Magasin " + magasins[i].getIdentifiant() +
                    " - Produits: " + magasins[i].getNombreProduitsActuels());
        }

        System.out.print("Choisir le premier magasin (numéro) : ");
        int choix1 = sc.nextInt() -1;
        System.out.print("Choisir le deuxième magasin (numéro) : ");
        int choix2 = sc.nextInt() - 1;

        if (choix1 < 0 || choix1 >= nombreMagasins || choix2 < 0 || choix2 >= nombreMagasins) {
            System.out.println("Choix invalide !");
            return;
        }

        Magasin m1 = magasins[choix1];
        Magasin m2 = magasins[choix2];

        Magasin magasinAvecPlus = Magasin.magasinAvecPlusProduits(m1, m2);

        System.out.println("\n RÉSULTAT DE LA COMPARAISON :");
        System.out.println("Le magasin avec le plus de produits est :");
        magasinAvecPlus.afficherCaracteristiques();
    }

    /*Affiche les statistiques générales*/
    private static void afficherStatistiques() {
        System.out.println("\n=== STATISTIQUES GÉNÉRALES ===");
        System.out.println(" Nombre total de produits créés : " + Produit.getNombreTotalProduits());
        System.out.println(" Nombre de magasins : " + nombreMagasins);

        for (int i = 0; i < nombreMagasins; i++) {
            System.out.println("   - Magasin " + magasins[i].getIdentifiant() +
                    " : " + magasins[i].getNombreProduitsActuels() + " produits");
        }
    }

    /*Crée un nouveau produit*/
    private static void creerProduit() {
        System.out.println("\n=== CRÉATION D'UN PRODUIT ===");

        System.out.print("ID du produit : ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Libellé : ");
        String libelle = sc.nextLine();

        System.out.print("Marque : ");
        String marque = sc.nextLine();

        System.out.print("Prix : ");
        double prix = sc.nextDouble();

        Produit nouveauProduit = new Produit(id, libelle, marque, prix);
        produits[nombreProduits] = nouveauProduit;
        nombreProduits++;

        System.out.println(" Produit créé avec succès !");
    }

    /*Crée un nouveau magasin*/
    private static void creerMagasin() {
        System.out.println("\n=== CRÉATION D'UN MAGASIN ===");

        System.out.print("ID du magasin : ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Adresse du magasin : ");
        String adresse = sc.nextLine();

        Magasin nouveauMagasin = new Magasin(id, adresse);
        magasins[nombreMagasins] = nouveauMagasin;
        nombreMagasins++;

        System.out.println(" Magasin créé avec succès !");
    }
}