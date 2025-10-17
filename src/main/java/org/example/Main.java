package org.example;

/**
 * Huvudklass (entry point) för butiksanalysapplikationen.
 * <p>
 * Denna klass initierar programkörningen genom att anropa {@link Initialization#runProgram()}.
 */
public class Main {

    /**
     * Huvudmetoden för programmet.
     * <p>
     * Denna metod körs när programmet startas och delegerar omedelbart exekveringen
     * till {@code Initialization.runProgram()}.
     *
     * @param args Kommandoradsargument (används ej).
     */
    public static void main(String[] args) {

        Initialization.runProgram();

    }
}