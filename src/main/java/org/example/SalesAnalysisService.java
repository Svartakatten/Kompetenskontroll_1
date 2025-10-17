package org.example;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.*;
import java.util.stream.Collectors;

/**
 * Tjänst som tillhandahåller funktioner för analys av försäljningsdata.
 */
public class SalesAnalysisService {
    private static final Logger logger = LoggerFactory.getLogger(SalesAnalysisService.class);

    /**
     * Returnerar en filtrerad lista av produkter som tillhör en given kategori,
     * sorterade i stigande ordning baserat på pris (lägst till högst).
     *
     * @param products En lista av alla tillgängliga produkter. Får inte vara null.
     * @param category Kategorinamnet att filtrera efter. Får inte vara null.
     * @return En sorterad lista av produkter som tillhör den angivna kategorin. Returnerar en tom lista om inga matchningar finns.
     * @throws NullPointerException om 'products' eller 'category' är null.
     */
    public List<Product> findProductsByCategoryAndSortByPrice(List<Product> products, String category) {
        // Defensiv programmering: Säkerställer att kritiska inparametrar inte är null.
        Objects.requireNonNull(products, "Produktlistan får inte vara null.");
        Objects.requireNonNull(category, "Kategorinamnet får inte vara null.");

        logger.debug("Filtrerar produkter för kategori: {}", category);

        return products.stream()
                .filter(p -> p.category().equals(category))
                .sorted(Comparator.comparingDouble(Product::price))
                .collect(Collectors.toUnmodifiableList());
    }

    // Beräknar det totala ekonomiska värdet genom att summera priserna för alla produkter.
    public double calculateTotalOrderValue(List<Order> customerOrders) {
        // Notera: 'customerOrders' kan vara null här, vilket är en miss i robustheten jämfört med andra metoder.
        if (customerOrders == null || customerOrders.isEmpty()) {
            return 0.0;
        }

        return customerOrders.stream()
                .flatMap(order -> order.products().stream())
                .mapToDouble(Product::price)
                .sum();
    }

    /**
     * Identifierar och returnerar de tre mest frekvent köpta produkterna från alla ordrar.
     *
     * @param allOrders En lista av alla ordrar som ska analyseras. Får inte vara null.
     * @return En lista som innehåller de tre mest köpta produkterna (eller färre om det finns färre unika produkter).
     * @throws NullPointerException om 'allOrders' är null.
     */
    public List<Product> findTopThreeMostPurchasedProducts(List<Order> allOrders) {
        // Defensiv programmering: Säkerställer att orderlistan inte är null.
        Objects.requireNonNull(allOrders, "Orderlistan får inte vara null.");

        logger.info("Tar fram de mest köpta produkterna...");

        // Steg 1: Aggregera alla produkter och räkna förekomsten av varje unik produkt.
        Map<Product, Long> productCounts = allOrders.stream()
                .flatMap(order -> order.products().stream())
                .collect(Collectors.groupingBy(
                        product -> product,
                        Collectors.counting()
                ));

        // Steg 2: Sortera efter antal, begränsa till 3, och extrahera produktnycklarna.
        return productCounts.entrySet().stream()
                .sorted(Map.Entry.<Product, Long>comparingByValue().reversed())
                .limit(3)
                .map(Map.Entry::getKey)
                .collect(Collectors.toUnmodifiableList());
    }
}