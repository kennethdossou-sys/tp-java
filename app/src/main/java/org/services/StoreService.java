package org.services;

import java.util.ArrayList;
import java.util.List;

import org.product.Product;
import org.exception.StockException;
import org.store.Store;

public class StoreService {

    private static StoreService instance;
    private final List<Store> stores = new ArrayList<>();

    private StoreService() {}

    public static StoreService getInstance() {
        if (instance == null) instance = new StoreService();
        return instance;
    }

    public void createStore(String name, String address) {
        stores.add(new Store(name, address));
        System.out.println(" Boutique \"" + name + "\" créée avec succès.");
    }

    public void updateStore(int index, String name, String address) {
        Store s = getStore(index);
        if (s == null) { System.out.println("Boutique introuvable."); return; }
        s.setName(name);
        s.setAddresse(address);
        System.out.println(" Boutique mise à jour.");
    }

    public void deleteStore(int index) {
        if (index < 0 || index >= stores.size()) {
            System.out.println("Boutique introuvable.");
            return;
        }
        String name = stores.get(index).getName();
        stores.remove(index);
        System.out.println("✔ Boutique \"" + name + "\" supprimée.");
    }

    public void removeProductFromAllStores(long productId) {
        for (Store s : stores)
            s.getProducts().removeIf(p -> p.getId() == productId);
        System.out.println("✔ Produit retiré de toutes les boutiques.");
    }

    public void addIfAbsent(Store s) {
        boolean existe = stores.stream().anyMatch(e -> e.getName().equals(s.getName()));
        if (!existe) stores.add(s);
    }

    public List<Store> getAllStores() { return stores; }

    public Store getStore(int index) {
        if (index < 0 || index >= stores.size()) return null;
        return stores.get(index);
    }

    public void addProductToStore(int storeIndex, Product p) {
        Store s = getStore(storeIndex);
        if (s != null) s.addProduct(p);
    }

    public void buyProduct(int storeIndex, long productId, int quantity) throws StockException {
        Store s = getStore(storeIndex);
        if (s == null) throw new StockException("Boutique introuvable.");
        s.buyProduct((int) productId, quantity);
    }
}