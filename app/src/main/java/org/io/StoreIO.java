package org.io;

import org.store.Store;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class StoreIO {

    private static final String FILE_PATH = "data/stores.txt";

    private static File getOrCreateFile() {
        File file = new File(FILE_PATH);
        if (!file.exists()) {
            try {
                file.getParentFile().mkdirs();
                file.createNewFile();
                System.out.println("  → Fichier stores.txt créé.");
            } catch (IOException e) {
                System.out.println("Erreur création fichier boutiques : " + e.getMessage());
            }
        }
        return file;
    }

    public static void write(List<Store> stores) {
        File file = getOrCreateFile();
        try (BufferedWriter w = new BufferedWriter(new FileWriter(file))) {
            for (Store s : stores) {
                // Format : nom|adresse
                w.write(s.getName() + "|" + s.getAddresse());
                w.newLine();
            }
            System.out.println("  → " + stores.size() + " boutique(s) sauvegardée(s).");
        } catch (IOException e) {
            System.out.println("Erreur écriture boutiques : " + e.getMessage());
        }
    }

    public static List<Store> read() {
        File file = getOrCreateFile();
        List<Store> stores = new ArrayList<>();
        try (BufferedReader r = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = r.readLine()) != null) {
                if (line.isBlank()) continue;
                String[] parts = line.split("\\|");
                if (parts.length < 2) continue;
                stores.add(new Store(parts[0].trim(), parts[1].trim()));
            }
            System.out.println("  → " + stores.size() + " boutique(s) chargée(s).");
        } catch (IOException e) {
            System.out.println("Erreur lecture boutiques : " + e.getMessage());
        }
        return stores;
    }
}