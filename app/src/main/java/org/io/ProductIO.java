package org.io;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.product.Product;
import org.exception.StockException;
import org.store.Store;
import org.services.StoreService;

public class ProductIO {

    private static final String FILE_PATH = "data/products.txt";

    private static File getOrCreateFile() {
        File file = new File(FILE_PATH);
        if (!file.exists()) {
            try {
                file.getParentFile().mkdirs();
                file.createNewFile();
                System.out.println("  → Fichier products.txt créé.");
            } catch (IOException e) {
                System.out.println("Erreur création fichier produits : " + e.getMessage());
            }
        }
        return file;
    }

    public static void write(List<Product> products) {
        File file = getOrCreateFile();
        try (BufferedWriter w = new BufferedWriter(new FileWriter(file))) {
            // On parcourt les boutiques pour savoir dans quelle boutique est chaque produit
            for (Store s : StoreService.getInstance().getAllStores()) {
                for (Product p : s.getProducts()) {
                    // Format : id|nom|prix|stock|nomBoutique
                    w.write(p.getId() + "|" + p.getName() + "|" + p.getPrice()
                            + "|" + p.getStock() + "|" + s.getName());
                    w.newLine();
                }
            }
            // Produits sans boutique
            for (Product p : products) {
                boolean dansUneBoutique = StoreService.getInstance().getAllStores()
                        .stream()
                        .anyMatch(s -> s.getProducts().stream()
                                .anyMatch(sp -> sp.getId() == p.getId()));
                if (!dansUneBoutique) {
                    w.write(p.getId() + "|" + p.getName() + "|" + p.getPrice()
                            + "|" + p.getStock() + "|");
                    w.newLine();
                }
            }
            System.out.println("  → Produits sauvegardés.");
        } catch (IOException e) {
            System.out.println("Erreur écriture produits : " + e.getMessage());
        }
    }

    public static List<Product> read() {
        File file = getOrCreateFile();
        List<Product> products = new ArrayList<>();
        try (BufferedReader r = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = r.readLine()) != null) {
                if (line.isBlank()) continue;
                String[] parts = line.split("\\|", -1);
                if (parts.length < 4) continue;
                long   id         = Long.parseLong(parts[0].trim());
                String name       = parts[1].trim();
                double price      = Double.parseDouble(parts[2].trim());
                int    stock      = Integer.parseInt(parts[3].trim());
                String storeName  = parts.length > 4 ? parts[4].trim() : "";

                // Constructeur FileIO — préserve l'ID sauvegardé
                Product p = new Product(id, name, price, stock);
                products.add(p);

                // Lier le produit à sa boutique si elle existe déjà en mémoire
                if (!storeName.isEmpty()) {
                    Store store = StoreService.getInstance().getAllStores()
                            .stream()
                            .filter(s -> s.getName().equals(storeName))
                            .findFirst()
                            .orElse(null);
                    if (store != null) store.addProduct(p);
                }
            }
            System.out.println("  → " + products.size() + " produit(s) chargé(s).");
        } catch (IOException | StockException e) {
            System.out.println("Erreur lecture produits : " + e.getMessage());
        }
        return products;
    }
}