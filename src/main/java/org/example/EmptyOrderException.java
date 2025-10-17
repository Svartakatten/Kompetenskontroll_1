package org.example;

/**
 * Undantag som kastas när en operation försöker behandla en order som inte innehåller några produkter.
 * --
 * Detta undantag signalerar ett affärslogiskt fel där en order måste uppfylla minimikravet
 * "att innehålla minst en produkt."
 */
public class EmptyOrderException extends Exception {

    /**
     * Skapar ett nytt EmptyOrderException med ett specifikt felmeddelande.
     *
     * @param message 'Det detaljerade meddelandet som beskriver orsaken till undantaget.
     */
    public EmptyOrderException(String message) {
        super(message);
    }

}