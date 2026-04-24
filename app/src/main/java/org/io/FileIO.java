package org.io;

import org.product.Product;
import org.store.Store;
import org.services.ProductService;
import org.services.StoreService;

import java.util.List;

public class FileIO {

    public static void saveAll() {
        System.out.println("Sauvegarde en cours...");
        StoreIO.write(StoreService.getInstance().getAllStores());
        ProductIO.write(ProductService.getInstance().getAllProducts());
        System.out.println(" Sauvegarde complète.");
    }

    public static void loadAll() {
        System.out.println("Chargement en cours...");
        // Boutiques en premier — ProductIO en a besoin pour lier les produits
        List<Store> stores = StoreIO.read();
        stores.forEach(s -> StoreService.getInstance().addIfAbsent(s));

        // Produits ensuite — se lient automatiquement à leurs boutiques
        List<Product> products = ProductIO.read();
        products.forEach(p -> ProductService.getInstance().addIfAbsent(p));

        System.out.println(" Chargement complet.");
    }
}