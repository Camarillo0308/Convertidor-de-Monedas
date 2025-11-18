package org.aluralatam.src.api;

import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class ExchangeRateAPI {

    private static final String API_KEY = "06b7a98c0b3eedca459c3ba0";

    /**
     * Llama al endpoint:
     * https://v6.exchangerate-api.com/v6/API_KEY/latest/{FROM}
     */
    public JSONObject requestRate(String from, String to) throws Exception {
        String apiUrl = "https://v6.exchangerate-api.com/v6/" + API_KEY + "/latest/" + from;

        URL url = new URL(apiUrl);
        HttpURLConnection connection = (HttpURLConnection) url.openConnection();
        connection.setRequestMethod("GET");

        BufferedReader reader = new BufferedReader(
                new InputStreamReader(connection.getInputStream())
        );

        StringBuilder response = new StringBuilder();
        String line;

        while ((line = reader.readLine()) != null) {
            response.append(line);
        }

        reader.close();

        // Convertimos la respuesta a JSON
        return new JSONObject(response.toString());
    }


    /**
     * Extrae la tasa: conversion_rates[to]
     */
    public double extractRate(JSONObject response, String to) {
        if (!response.has("conversion_rates")) {
            throw new RuntimeException("La API no devolvió conversion_rates");
        }

        JSONObject rates = response.getJSONObject("conversion_rates");

        if (!rates.has(to)) {
            throw new RuntimeException("La moneda destino no existe en la respuesta: " + to);
        }

        return rates.getDouble(to);
    }
}
