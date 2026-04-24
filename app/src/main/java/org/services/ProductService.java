package org.services;

import org.product.Product;
import org.exception.StockException;

import java.util.ArrayList;
import java.util.List;

public class ProductService {

    private static ProductService instance;
    private final List<Product> products = new ArrayList<>();

    private ProductService() {}

    public static ProductService getInstance() {
        if (instance == null) instance = new ProductService();
        return instance;
    }

    public void createProduct(String name, double price, int stock) throws StockException {
        products.add(new Product(name, price, stock));
        System.out.println("✔ Produit \"" + name + "\" créé avec succès.");
    }

    public void updateProduct(long id, String name, double price, int stock) throws StockException {
        Product p = findById(id);
        if (p == null) { System.out.println("Produit introuvable."); return; }
        p.setName(name);
        p.setPrice(price);
        p.setStock(stock);
        System.out.println("✔ Produit mis à jour.");
    }

    public void deleteProduct(long id) {
        // Retirer de toutes les boutiques d'abord
        StoreService.getInstance().removeProductFromAllStores(id);
        boolean removed = products.removeIf(p -> p.getId() == id);
        if (removed) System.out.println("✔ Produit supprimé.");
        else System.out.println("Aucun produit trouvé avec l'ID : " + id);
    }

    public void addIfAbsent(Product p) {
        boolean existe = products.stream().anyMatch(e -> e.getId() == p.getId());
        if (!existe) products.add(p);
    }

    public List<Product> getAllProducts() { return products; }

    public Product findById(long id) {
        for (Product p : products)
            if (p.getId() == id) return p;
        return null;
    }
}