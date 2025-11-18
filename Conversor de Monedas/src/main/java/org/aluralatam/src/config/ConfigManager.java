package org.aluralatam.src.config;

import java.util.Properties;
import java.io.InputStream;

public class ConfigManager {

    private String apiKey;
    private String baseCurrency = "USD";
    private int decimalPlaces = 2;

    public ConfigManager() {
        loadConfig();
    }

    private void loadConfig() {
        try (InputStream input = getClass().getResourceAsStream("/config.properties")) {
            Properties props = new Properties();
            props.load(input);

            apiKey = props.getProperty("api.key");
            baseCurrency = props.getProperty("base.currency", "USD");
            decimalPlaces = Integer.parseInt(props.getProperty("decimal.places", "2"));
        } catch (Exception e) {
            System.out.println("No se pudo cargar config.properties. Usando valores por defecto.");
        }
    }

    public String getApiKey() { return apiKey; }
    public String getBaseCurrency() { return baseCurrency; }
    public int getDecimalPlaces() { return decimalPlaces; }
}
