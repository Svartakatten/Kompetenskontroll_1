package org.example;

import java.util.*;

/**
 * Representerar en kundorder i systemet.
 * --
 * Denna record innehåller information om en unik transaktion, de produkter som ingår,
 * och namnet på kunden som gjorde beställningen.
 *
 * @param orderId En unik identifierare för beställningen.
 * @param products En lista över de produkter som ingår i beställningen.
 * @param customerName Kundens namn.
 */
public record Order(
        String orderId,
        List<Product> products,
        String customerName
) {}