package org.example;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/**
 * Hanterar lagring och hämtning av orderdata.
 * Denna repository är utformad för att vara trådsäker (thread-safe) för samtidig åtkomst.
 */
public class OrderRepository {
    private static final Logger logger = LoggerFactory.getLogger(OrderRepository.class);

    // Använder CopyOnWriteArrayList för trådsäkerhet.
    private final List<Order> allOrders = new CopyOnWriteArrayList<>();

    // Använder ConcurrentHashMap för trådsäker hantering av kundordrar.
    private final Map<String, List<Order>> ordersByCustomers = new ConcurrentHashMap<>();

    /**
     * Lägger till en ny order i repositoryt.
     *
     * @param order Orderobjektet som ska sparas. Får inte vara null.
     * @throws EmptyOrderException Om ordern inte innehåller några produkter.
     * @throws NullPointerException Om 'order' är null.
     */
    public void addOrder(Order order) throws EmptyOrderException {
        // Robusthet: Kontrollerar att inparametern inte är null
        Objects.requireNonNull(order, "Orderobjektet får inte vara null.");

        if (order.products() == null || order.products().isEmpty()) {
            logger.error("Försöker lägga till en tom order för kund: {}", order.customerName());
            throw new EmptyOrderException("En order måste innehålla minst en produkt.");
        }

        allOrders.add(order);

        // Använder computeIfAbsent för atomisk hantering.
        ordersByCustomers.computeIfAbsent(order.customerName(), k -> new ArrayList<>()).add(order);

        logger.info("Ny order {} tillagd för kund: {}", order.orderId(), order.customerName());
    }

    public List<Order> findAllOrders() {
        // Returnerar en oföränderlig kopia för att skydda det interna tillståndet.
        return List.copyOf(allOrders);
    }

    /**
     * Söker efter och returnerar alla ordrar som gjorts av en specifik kund.
     *
     * @param customerName Namnet på kunden vars ordrar ska hämtas. Får inte vara null.
     * @return En lista av kundens ordrar, eller en tom lista om kunden inte hittas.
     * @throws NullPointerException Om 'customerName' är null.
     */
    public List<Order> findOrdersByCustomer(String customerName) {
        // Robusthet: Kontrollerar att kundnamnet inte är null.
        Objects.requireNonNull(customerName, "Kundnamnet får inte vara null.");

        // Returnerar en ny ArrayList-kopia av resultatet.
        return new ArrayList<>(ordersByCustomers.getOrDefault(customerName, Collections.emptyList()));
    }
}