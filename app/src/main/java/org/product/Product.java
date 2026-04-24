package org.product;
import org.exception.StockException;

import java.io.Serializable;
import java.util.concurrent.atomic.AtomicLong;

public class Product implements Serializable {
    private static final long serialVersionUID = 1L;
    private static final AtomicLong counter = new AtomicLong(0);
    private final long id;
    private String name;
    private double price;
    private int stock;

    public Product() {
        this.id = counter.incrementAndGet();
    }

    public Product(String name, double price, int stock) throws StockException {
        this.id = counter.incrementAndGet();
        this.name = name;
        if (price < 0) throw new StockException("Le prix ne peut pas être négatif.");
        this.price = price;
        if (stock < 0) throw new StockException("Le stock ne peut pas être négatif.");
        this.stock = stock;
    }

    // Réservé au FileIO uniquement — préserve l'ID sauvegardé
    public Product(long id, String name, double price, int stock) throws StockException {
        this.id = id;
        this.name = name;
        if (price < 0) throw new StockException("Le prix ne peut pas être négatif.");
        this.price = price;
        if (stock < 0) throw new StockException("Le stock ne peut pas être négatif.");
        this.stock = stock;
        if (id > counter.get()) counter.set(id);
    }

    public long getId() { return id; }
    public String getName() { return name; }
    public double getPrice() { return price; }
    public int getStock() { return stock; }
    public void setName(String name) { this.name = name; }

    public void setPrice(double price) throws StockException {
        if (price <= 0) throw new StockException("Le prix ne peut pas être négatif.");
        this.price = price;
    }

    public void setStock(int stock) throws StockException {
        if (stock < 0) throw new StockException("Le stock ne peut pas être négatif.");
        this.stock = stock;
    }

    public void afficher() {
        System.out.println("  ID    : " + id);
        System.out.println("  Nom   : " + name);
        System.out.println("  Prix  : " + price + " FCFA");
        System.out.println("  Stock : " + stock);
    }
}