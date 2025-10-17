package org.example;

import java.util.*;
import java.util.concurrent.CopyOnWriteArrayList;

/**
 * Hanterar lagring och hämtning av produktdata.
 * Repositoryt är utformat för att vara trådsäkert (thread-safe).
 */
public class ProductRepository {

    // Använder CopyOnWriteArrayList för trådsäkerhet.
    private final List<Product> products = new CopyOnWriteArrayList<>();

    /**
     * Lägger till en ny produkt i repositoryt.
     *
     * @param product Produktobjektet som ska sparas. Får inte vara null.
     * @throws NullPointerException Om 'product' är null.
     */
    public void addProduct(Product product) {
        // Robusthet: Säkerställer att inparametern inte är null.
        Objects.requireNonNull(product, "Produktobjektet får inte vara null.");

        products.add(product);
    }

    // Returnerar alla produkter
    public List<Product> findAllProducts() {
        // Returnerar en oföränderlig kopia för att skydda det interna tillståndet.
        return List.copyOf(products);
    }

    /**
     * Söker efter och returnerar en produkt baserat på dess unika ID.
     *
     * @param id Produktens unika identifierare. Får inte vara null.
     * @return Produktobjektet som matchar ID:t.
     * @throws ProductNotFoundException Om produkten med det angivna ID:t inte kunde hittas.
     * @throws NullPointerException Om 'id' är null.
     */
    public Product findProductById(String id) throws ProductNotFoundException {
        // Robusthet: Säkerställer att ID:t inte är null.
        Objects.requireNonNull(id, "Produkt-ID får inte vara null.");

        return products.stream()
                .filter(p -> p.id().equals(id))
                .findFirst()
                .orElseThrow(() -> new ProductNotFoundException("Produkt med ID " + id + " kunde inte hittas."));
    }
}