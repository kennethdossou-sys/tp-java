package org.example;

import org.io.FileIO;
import org.services.ProductService;
import org.services.StoreService;
import org.exception.StockException;

public class App {
    public static void main(String[] args) throws StockException {
        // Si les fichiers sont vides on charge les données de test
        FileIO.loadAll();
        if (StoreService.getInstance().getAllStores().isEmpty()) {
            chargerDonneesTest();
            FileIO.saveAll(); // On sauvegarde directement les données de test
        }
        new Menu().start();
    }

    private static void chargerDonneesTest() throws StockException {
        ProductService ps = ProductService.getInstance();
        StoreService   ss = StoreService.getInstance();

        // Boutique 1 — TechShop
        ss.createStore("TechShop", "Dakar Plateau");
        ps.createProduct("Laptop",      1500.0, 10);
        ps.createProduct("Smartphone",   800.0,  5);
        ps.createProduct("Tablette",     600.0,  8);
        ps.createProduct("Ecouteurs",     50.0, 20);
        ps.createProduct("Clavier",       75.0, 15);
        ps.createProduct("Souris",        30.0, 25);
        ps.createProduct("Moniteur",     400.0,  4);
        ps.createProduct("Disque Dur",   120.0,  7);
        ps.createProduct("Webcam",        90.0,  6);
        ps.createProduct("Laptop",       1200.0, 3); // même nom, prix différent

        for (int i = 1; i <= 10; i++)
            ss.addProductToStore(0, ps.findById(i));

        // Boutique 2 — MobilStore
        ss.createStore("MobilStore", "Almadies");
        ps.createProduct("Smartphone",   750.0,  8); // même nom, prix différent
        ps.createProduct("Tablette",     550.0,  5); // même nom, prix différent
        ps.createProduct("Chargeur",      25.0, 30);
        ps.createProduct("Coque",         15.0, 50);
        ps.createProduct("Ecouteurs",     45.0, 12); // même nom, prix différent
        ps.createProduct("Powerbank",     60.0, 10);
        ps.createProduct("Câble USB",     10.0, 40);
        ps.createProduct("Montre",       200.0,  6);
        ps.createProduct("Laptop",       1350.0,  2); // même nom, prix différent
        ps.createProduct("Moniteur",     380.0,   3); // même nom, prix différent

        for (int i = 11; i <= 20; i++)
            ss.addProductToStore(1, ps.findById(i));

        System.out.println("Données de test chargées.");
    }
} 