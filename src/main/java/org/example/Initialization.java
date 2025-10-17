package org.example;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

/**
 * Huvudklass som ansvarar för initialisering och körning av butiksanalysprogrammet.
 * * Innehåller den statiska metoden {@link #runProgram()}, som skapar repositories,
 * genererar testdata och demonstrerar {@link SalesAnalysisService}-funktionerna.
 */
public class Initialization {

    private static final Logger logger = LoggerFactory.getLogger(Initialization.class);

    // Private konstruktor för att förhindra instansiering av utility-klass.
    private Initialization() {
        // En utility-klass ska inte instansieras.
    }

    /**
     * Kör programlogiken.
     * * Initialiserar alla tjänster och repositories, skapar testprodukter och ordrar,
     * kör analysfunktioner och hanterar förväntade undantag.
     */
    public static void runProgram() {
        logger.info("Butiksanalys startar...");

        // Initialisering av tjänster och datalager
        ProductRepository productRepository = new ProductRepository();
        OrderRepository orderRepository = new OrderRepository();
        SalesAnalysisService analysisService = new SalesAnalysisService();

        // Skapande av testdata (produkter)
        logger.info("Skapar och sparar testprodukter.");
        Product p1 = new Product("p1", "Kaffe", "Dryck", 25.00);
        Product p2 = new Product("p2", "Bulle", "Bageri", 15.00);
        Product p3 = new Product("p3", "Godis Påse", "Godis", 30.00);
        Product p4 = new Product("p4", "Chips", "Godis", 38.00);
        Product p5 = new Product("p5", "Mazarin", "Bageri", 20.00);

        productRepository.addProduct(p1);
        productRepository.addProduct(p2);
        productRepository.addProduct(p3);
        productRepository.addProduct(p4);
        productRepository.addProduct(p5);

        // Skapande av testdata (ordrar) och hantering av förväntade fel
        try {
            logger.info("Skapar och sparar testordrar.");
            Order o1 = new Order("o1", List.of(p1, p2, p3), "Bosse");
            Order o2 = new Order("o2", List.of(p1, p4), "Gurran");
            Order o3 = new Order("o3", List.of(p2, p5, p1), "Bengt");

            orderRepository.addOrder(o1);
            orderRepository.addOrder(o2);
            orderRepository.addOrder(o3);

            logger.info("Testar att lägga till en tom order...");
            Order o4_tomOrder = new Order("o4", List.of(), "Tomas");
            orderRepository.addOrder(o4_tomOrder);

        } catch (EmptyOrderException e) {
            // Fångar det förväntade affärslogik undantaget
            logger.warn("Kunde inte lägga till order: {}", e.getMessage());
        }

        // --- Demonstrerar SalesAnalysisService funktioner ---

        logger.info("--- Produkter i 'Bageriet' (Sorterat efter pris) ---");
        List<Product> bageriProdukter = analysisService.findProductsByCategoryAndSortByPrice(
                productRepository.findAllProducts(), "Bageri"
        );
        bageriProdukter.forEach(p -> logger.info(p.toString()));

        logger.info("--- Bosses totala ordervärde ---");
        List<Order> bossesOrdrar = orderRepository.findOrdersByCustomer("Bosse");
        double bossesTotal = analysisService.calculateTotalOrderValue(bossesOrdrar);
        logger.info("Bosses total: {} kr", String.format("%.2f", bossesTotal));

        logger.info("--- Top 3 mest sålda produkter ---");
        List<Product> toppProdukter = analysisService.findTopThreeMostPurchasedProducts(
                orderRepository.findAllOrders()
        );
        toppProdukter.forEach(p -> logger.info(p.name()));

        // --- Demonstrerar felhantering (ProductNotFoundException) ---

        logger.info("--- Testar att hitta en produkt som inte finns ---");
        try {
            Product p = productRepository.findProductById("p99");
            logger.info("hittade produkt: {}", p.name());
        } catch (ProductNotFoundException e) {
            // Fångar undantaget för saknad resurs
            logger.error("FEL: {}", e.getMessage());
        }

        logger.info("Butiksanalys klar.");
    }
}