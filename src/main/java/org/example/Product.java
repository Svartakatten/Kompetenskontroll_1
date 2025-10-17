package org.example;

/**
 * Representerar en produkt som är tillgänglig i systemet.
 * --
 * Denna record innehåller grundläggande information om produkten, såsom
 * dess unika identifierare, namn, kategori och pris.
 *
 * @param id Produktens unika identifierare (ID).
 * @param name Produktens fullständiga namn.
 * @param category Produktens klassificeringskategori.
 * @param price Produktens pris (som ett double-värde).
 */
public record Product(
        String id,
        String name,
        String category,
        double price
) {}