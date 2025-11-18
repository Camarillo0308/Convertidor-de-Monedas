package org.aluralatam.src;

import org.aluralatam.src.api.ExchangeRateAPI;
import org.aluralatam.src.config.ConfigManager;
import org.aluralatam.src.service.*;
import org.aluralatam.src.ui.Menu;

public class Main {

    public static void main(String[] args) {

        ConfigManager config = new ConfigManager();
        ExchangeRateAPI api = new ExchangeRateAPI();

        CurrencyConverter converter = new CurrencyConverter(api);
        CurrencyFormatter formatter = new CurrencyFormatter(config.getDecimalPlaces());
        HistoryManager history = new HistoryManager();

        Menu menu = new Menu(converter, formatter, history);
        menu.show();
    }
}