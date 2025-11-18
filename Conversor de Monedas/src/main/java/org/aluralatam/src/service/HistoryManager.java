package org.aluralatam.src.service;


import org.aluralatam.src.model.ConversionResult;
import java.util.ArrayList;
import java.util.List;

public class HistoryManager {

    private final List<ConversionResult> history = new ArrayList<>();

    public void add(ConversionResult result) {
        history.add(result);
    }

    public void showHistory() {
        if (history.isEmpty()) {
            System.out.println("No hay historial.");
            return;
        }
        System.out.println("\n--- HISTORIAL ---");
        history.forEach(r -> System.out.println(r.getInfo()));
    }
}
