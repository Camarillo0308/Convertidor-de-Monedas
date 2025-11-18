package org.aluralatam.src.model;

public class ConversionResult {

    private final String from;
    private final String to;
    private final double amount;
    private final double result;

    public ConversionResult(String from, String to, double amount, double result) {
        this.from = from;
        this.to = to;
        this.amount = amount;
        this.result = result;
    }

    // ➤ Getter para la moneda origen
    public String getFrom() {
        return from;
    }

    // ➤ Getter para la moneda destino
    public String getTo() {
        return to;
    }

    // ➤ Getter para la cantidad ingresada por el usuario
    public double getAmount() {
        return amount;
    }

    // ➤ Getter para el resultado convertido
    public double getResult() {
        return result;
    }

    // ➤ Seguimos usando tu método para historial
    public String getInfo() {
        return String.format("Convertiste %.2f %s → %.2f %s", amount, from, result, to);
    }
}
