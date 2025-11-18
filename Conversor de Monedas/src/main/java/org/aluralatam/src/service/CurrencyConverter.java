package org.aluralatam.src.service;


import org.aluralatam.src.api.ExchangeRateAPI;
import org.aluralatam.src.model.ConversionResult;
import org.json.JSONObject;

public class CurrencyConverter {

    private final ExchangeRateAPI api;

    public CurrencyConverter(ExchangeRateAPI api) {
        this.api = api;
    }

    public ConversionResult convert(String from, String to, double amount) {
        try {
            JSONObject response = api.requestRate(from, to);

            double rate = api.extractRate(response, to);
            double result = amount * rate;

            return new ConversionResult(from, to, amount, result);

        } catch (Exception e) {
            System.out.println("Error al obtener la tasa de cambio: " + e.getMessage());
            return null;
        }
    }

}