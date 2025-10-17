package org.example;

/**
 * Undantag som kastas när en sökning efter en produkt i repositoryt misslyckas
 * "eftersom ingen produkt med det angivna ID:t kunde hittas."
 * --
 * Detta undantag signalerar att den begärda resursen inte existerar i datalagret.
 */
public class ProductNotFoundException extends Exception {

    /**
     * Skapar ett nytt ProductNotFoundException med ett specifikt felmeddelande.
     *
     * @param message 'Det detaljerade meddelandet som beskriver vilken produkt som saknas.
     */
    public ProductNotFoundException(String message) {
        super(message);
    }
}