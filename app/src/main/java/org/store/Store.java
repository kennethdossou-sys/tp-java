package org.store;

import org.product.Product;
import org.exception.StockException;

import java.io.Serializable;
import java.util.ArrayList;

public class Store implements Serializable {
    private static final long serialVersionUID = 1L;
    private String name;
    private String addresse;
    private final ArrayList<Product> products;

    public Store() { products = new ArrayList<>(); }

    public Store(String name, String addresse) {
        this.name = name;
        this.addresse = addresse;
        products = new ArrayList<>();
    }

    public String getName() { return name; }
    public String getAddresse() { return addresse; }
    public void setName(String name) { this.name = name; }
    public void setAddresse(String addresse) { this.addresse = addresse; }
    public ArrayList<Product> getProducts() { return products; }

    public void addProduct(Product p) { products.add(p); }

    public void buyProduct(int productId, int quantity) throws StockException {
        if (quantity <= 0)
            throw new StockException("La quantité doit être supérieure à zéro.");
        for (Product p : products) {
            if (p.getId() == productId) {
                if (p.getStock() < quantity)
                    throw new StockException("Pas assez de stock pour : " + p.getName());
                p.setStock(p.getStock() - quantity);
                System.out.println("✔ Achat réussi : " + quantity + " x " + p.getName());
                return;
            }
        }
        System.out.println("Aucun produit trouvé avec l'ID : " + productId);
    }

    public int getTotalStock() {
        int total = 0;
        for (Product p : products) total += p.getStock();
        return total;
    }

    public void afficher() {
        System.out.println("  Nom      : " + name);
        System.out.println("  Adresse  : " + addresse);
        System.out.println("  Produits : " + products.size());
    }

}