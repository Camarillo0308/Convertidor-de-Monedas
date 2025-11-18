package org.aluralatam.src.service;


import java.text.DecimalFormat;

public class CurrencyFormatter {

    private final DecimalFormat formatter;

    public CurrencyFormatter(int decimals) {
        StringBuilder pattern = new StringBuilder("0.");
        pattern.append("0".repeat(Math.max(0, decimals)));
        this.formatter = new DecimalFormat(pattern.toString());
    }

    public String format(double value) {
        return formatter.format(value);
    }
}