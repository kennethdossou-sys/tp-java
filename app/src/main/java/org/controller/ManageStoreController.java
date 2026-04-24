package org.controller;

import java.util.ArrayList;
import java.util.List;

import org.services.StoreService;
import org.product.Product;
import org.store.Store;


public class ManageStoreController {

    // Résultat de recherche : on garde le produit ET la boutique où il se trouve
    public static class SearchResult {
        public final Product product;
        public final Store   store;

        public SearchResult(Product product, Store store) {
            this.product = product;
            this.store   = store;
        }

        public void afficher() {
            System.out.println("  Boutique : " + store.getName() + " (" + store.getAddresse() + ")");
            System.out.println("  Produit  : " + product.getName());
            System.out.println("  Prix     : " + product.getPrice() + " FCFA");
            System.out.println("  Stock    : " + product.getStock());
        }
    }

    // Filtre : cherche le produit le moins cher par nom avec un prix max
    public static SearchResult findCheapest(String name, double maxPrice) {
        List<SearchResult> matches = new ArrayList<>();

        // Parcourir toutes les boutiques et tous leurs produits
        for (Store store : StoreService.getInstance().getAllStores()) {
            for (Product p : store.getProducts()) {
                // Correspondance par nom (insensible à la casse) et stock > 0
                if (p.getName().equalsIgnoreCase(name) && p.getStock() > 0) {
                    matches.add(new SearchResult(p, store));
                }
            }
        }

        if (matches.isEmpty()) {
            System.out.println("Aucun produit \"" + name + "\" disponible dans nos boutiques.");
            return null;
        }

        // Trouver le moins cher parmi les résultats
        SearchResult cheapest = matches.get(0);
        for (SearchResult result : matches) {
            if (result.product.getPrice() < cheapest.product.getPrice()) {
                cheapest = result;
            }
        }

        // Vérifier si le moins cher est dans le budget
        if (cheapest.product.getPrice() <= maxPrice) {
            System.out.println("Meilleure offre trouvée :");
            cheapest.afficher();
            return cheapest;
        } else {
            // Pas dans le budget mais on propose quand même le moins cher
            System.out.println("Aucun \"" + name + "\" disponible à " + maxPrice + " FCFA ou moins.");
            System.out.println("Le moins cher disponible est :");
            cheapest.afficher();
            return null;
        }
    }
}