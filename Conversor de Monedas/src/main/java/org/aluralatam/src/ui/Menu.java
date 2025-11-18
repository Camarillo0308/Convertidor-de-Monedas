package org.aluralatam.src.ui;

import org.aluralatam.src.service.*;
import org.aluralatam.src.model.ConversionResult;

public class Menu {

    private final CurrencyConverter converter;
    private final CurrencyFormatter formatter;
    private final HistoryManager history;
    private final InputHandler input;

    public Menu(CurrencyConverter converter, CurrencyFormatter formatter, HistoryManager history) {
        this.converter = converter;
        this.formatter = formatter;
        this.history = history;
        this.input = new InputHandler();
    }

    public void show() {
        int option;

        do {
            System.out.println("\n=== CONVERSOR DE MONEDAS ===");
            System.out.println("1. Convertir");
            System.out.println("2. Ver historial");
            System.out.println("3. Salir");
            option = input.readOption();

            switch (option) {
                case 1 -> startConversion();
                case 2 -> history.showHistory();
                case 3 -> System.out.println("Saliendo...");
                default -> System.out.println("Opción inválida.");
            }

        } while (option != 3);
    }

    private void startConversion() {
        String from = input.readCurrency("Moneda origen (ARS, BOB, BRL, CLP, COP): ");
        String to = input.readCurrency("Moneda destino: ");
        double amount = input.readAmount();

        ConversionResult result = converter.convert(from, to, amount);

        if (result != null) {

            // ✔ Formatear SOLO los valores numéricos
            String amountFormatted = formatter.format(result.getAmount());
            String convertedFormatted = formatter.format(result.getResult());

            System.out.println("\nResultado:");
            System.out.println(amountFormatted + " " + from +
                    " = " + convertedFormatted + " " + to);

            history.add(result);
        }
    }
}
