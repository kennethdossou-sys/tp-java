package org.example;

import java.util.List;
import java.util.Scanner;

import org.controller.ManageStoreController;
import org.io.FileIO;
import org.services.ProductService;
import org.services.StoreService;
import org.product.Product;
import org.store.Store;
import org.exception.StockException;



public class Menu {

    private final Scanner scanner             = new Scanner(System.in);
    private final StoreService storeService   = StoreService.getInstance();
    private final ProductService productService = ProductService.getInstance();

    public void start() {
        int choix;
        do {
            System.out.println("\n╔══════════════════════════════╗");
            System.out.println("║       MENU PRINCIPAL         ║");
            System.out.println("╠══════════════════════════════╣");
            System.out.println("║  1. Gérer les boutiques      ║");
            System.out.println("║  2. Gérer les produits       ║");
            System.out.println("║  3. Rechercher un produit    ║");
            System.out.println("║  0. Quitter                  ║");
            System.out.println("╚══════════════════════════════╝");
            System.out.print("Votre choix : ");
            choix = lireInt();
            switch (choix) {
                case 1 -> menuBoutiques();
                case 2 -> menuProduits();
                case 3 -> rechercherProduitController();
                case 0 -> {
                    FileIO.saveAll();
                    System.out.println("Au revoir !");
                }
                default -> System.out.println("Choix invalide.");
            }
        } while (choix != 0);
    }

    // ============================================================
    //  MENU BOUTIQUES
    // ============================================================

    private void menuBoutiques() {
        int choix;
        do {
            System.out.println("\n--- MENU BOUTIQUES ---");
            System.out.println("1. Créer une boutique");
            System.out.println("2. Lister les boutiques");
            System.out.println("3. Voir les produits d'une boutique");
            System.out.println("4. Ajouter un produit à une boutique");
            System.out.println("5. Acheter un produit");
            System.out.println("6. Stock total d'une boutique");
            System.out.println("7. Modifier une boutique");
            System.out.println("8. Supprimer une boutique");
            System.out.println("0. Retour");
            System.out.print("Votre choix : ");
            choix = lireInt();
            switch (choix) {
                case 1 -> creerBoutique();
                case 2 -> listerBoutiques();
                case 3 -> voirProduitsBoutique();
                case 4 -> ajouterProduitBoutique();
                case 5 -> acheterProduit();
                case 6 -> stockTotal();
                case 7 -> modifierBoutique();
                case 8 -> supprimerBoutique();
                case 0 -> {}
                default -> System.out.println("Choix invalide.");
            }
        } while (choix != 0);
    }

    private void creerBoutique() {
        System.out.print("Nom : "); String nom = scanner.next();
        System.out.print("Adresse : "); String adr = scanner.next();
        storeService.createStore(nom, adr);
    }

    private void listerBoutiques() {
        List<Store> stores = storeService.getAllStores();
        if (stores.isEmpty()) { System.out.println("Aucune boutique."); return; }
        System.out.println("\n-- Liste des boutiques --");
        for (int i = 0; i < stores.size(); i++)
            System.out.println("[" + i + "] " + stores.get(i).getName()
                    + " - " + stores.get(i).getAddresse());
    }

    private void voirProduitsBoutique() {
        listerBoutiques();
        if (storeService.getAllStores().isEmpty()) return;
        System.out.print("Indice boutique : "); int idx = lireInt();
        Store s = storeService.getStore(idx);
        if (s == null) { System.out.println("Boutique introuvable."); return; }
        if (s.getProducts().isEmpty()) { System.out.println("Aucun produit."); return; }
        System.out.println("\n-- Produits de " + s.getName() + " --");
        s.getProducts().forEach(p -> { p.afficher(); System.out.println("  ---"); });
    }

    private void ajouterProduitBoutique() {
        listerBoutiques();
        if (storeService.getAllStores().isEmpty()) return;
        System.out.print("Indice boutique : "); int idx = lireInt();
        Store s = storeService.getStore(idx);
        if (s == null) { System.out.println("Boutique introuvable."); return; }
        listerProduits();
        if (productService.getAllProducts().isEmpty()) return;
        System.out.print("ID produit à ajouter : "); long pid = lireLong();
        Product p = productService.findById(pid);
        if (p == null) { System.out.println("Produit introuvable."); return; }
        boolean dejaPresent = s.getProducts().stream()
                .anyMatch(existing -> existing.getId() == pid);
        if (dejaPresent) { System.out.println("Produit déjà dans cette boutique."); return; }
        storeService.addProductToStore(idx, p);
        System.out.println("✔ \"" + p.getName() + "\" ajouté à " + s.getName());
    }

    private void acheterProduit() {
        listerBoutiques();
        if (storeService.getAllStores().isEmpty()) return;
        System.out.print("Indice boutique : "); int idx = lireInt();
        System.out.print("ID produit : "); long pid = lireLong();
        System.out.print("Quantité : "); int qty = lireInt();
        try { storeService.buyProduct(idx, pid, qty); }
        catch (StockException e) { System.out.println("Erreur : " + e.getMessage()); }
    }

    private void stockTotal() {
        listerBoutiques();
        if (storeService.getAllStores().isEmpty()) return;
        System.out.print("Indice boutique : "); int idx = lireInt();
        Store s = storeService.getStore(idx);
        if (s != null) System.out.println("Stock total : " + s.getTotalStock());
    }

    private void modifierBoutique() {
        listerBoutiques();
        if (storeService.getAllStores().isEmpty()) return;
        System.out.print("Indice boutique à modifier : "); int idx = lireInt();
        System.out.print("Nouveau nom : "); String nom = scanner.next();
        System.out.print("Nouvelle adresse : "); String adr = scanner.next();
        storeService.updateStore(idx, nom, adr);
    }

    private void supprimerBoutique() {
        listerBoutiques();
        if (storeService.getAllStores().isEmpty()) return;
        System.out.print("Indice boutique à supprimer : "); int idx = lireInt();
        storeService.deleteStore(idx);
    }


    //  MENU PRODUITS

    private void menuProduits() {
        int choix;
        do {
            System.out.println("\n--- MENU PRODUITS ---");
            System.out.println("1. Créer un produit");
            System.out.println("2. Lister tous les produits");
            System.out.println("3. Rechercher par ID");
            System.out.println("4. Modifier un produit");
            System.out.println("5. Supprimer un produit");
            System.out.println("0. Retour");
            System.out.print("Votre choix : ");
            choix = lireInt();
            switch (choix) {
                case 1 -> creerProduit();
                case 2 -> listerProduits();
                case 3 -> rechercherProduit();
                case 4 -> modifierProduit();
                case 5 -> supprimerProduit();
                case 0 -> {}
                default -> System.out.println("Choix invalide.");
            }
        } while (choix != 0);
    }

    private void creerProduit() {
        System.out.print("Nom : "); String nom = scanner.next();
        System.out.print("Prix : "); double prix = lireDouble();
        System.out.print("Stock : "); int stock = lireInt();
        try { productService.createProduct(nom, prix, stock); }
        catch (StockException e) { System.out.println("Erreur : " + e.getMessage()); }
    }

    private void listerProduits() {
        List<Product> prods = productService.getAllProducts();
        if (prods.isEmpty()) { System.out.println("Aucun produit."); return; }
        System.out.println("\n-- Liste des produits --");
        prods.forEach(p -> { p.afficher(); System.out.println("  ---"); });
    }

    private void rechercherProduit() {
        System.out.print("ID : "); long id = lireLong();
        Product p = productService.findById(id);
        if (p == null) System.out.println("Introuvable.");
        else p.afficher();
    }

    private void modifierProduit() {
        listerProduits();
        if (productService.getAllProducts().isEmpty()) return;
        System.out.print("ID produit à modifier : "); long id = lireLong();
        System.out.print("Nouveau nom : "); String nom = scanner.next();
        System.out.print("Nouveau prix : "); double prix = lireDouble();
        System.out.print("Nouveau stock : "); int stock = lireInt();
        try { productService.updateProduct(id, nom, prix, stock); }
        catch (StockException e) { System.out.println("Erreur : " + e.getMessage()); }
    }

    private void supprimerProduit() {
        listerProduits();
        if (productService.getAllProducts().isEmpty()) return;
        System.out.print("ID produit à supprimer : "); long id = lireLong();
        productService.deleteProduct(id);
    }

    
    //  RECHERCHE CONTROLLER

    private void rechercherProduitController() {
        System.out.print("Nom du produit recherché : "); String nom = scanner.next();
        System.out.print("Prix maximum (FCFA) : "); double prixMax = lireDouble();
        ManageStoreController.findCheapest(nom, prixMax);
    }

  
    //  SAISIE SÉCURISÉE

    private int lireInt() {
        while (!scanner.hasNextInt()) { System.out.print("Entier attendu : "); scanner.next(); }
        return scanner.nextInt();
    }

    private long lireLong() {
        while (!scanner.hasNextLong()) { System.out.print("Nombre attendu : "); scanner.next(); }
        return scanner.nextLong();
    }

    private double lireDouble() {
        while (!scanner.hasNextDouble()) { System.out.print("Décimal attendu : "); scanner.next(); }
        return scanner.nextDouble();
    }
}