package org.aluralatam.src.ui;
import java.util.Scanner;

public class InputHandler {

    private final Scanner scanner = new Scanner(System.in);

    public double readAmount() {
        while (true) {
            try {
                System.out.print("Cantidad: ");
                return Double.parseDouble(scanner.nextLine());
            } catch (Exception e) {
                System.out.println("Ingresa un número válido.");
            }
        }
    }

    public String readCurrency(String msg) {
        System.out.print(msg);
        return scanner.nextLine().trim().toUpperCase();
    }

    public int readOption() {
        try {
            System.out.print("Opción: ");
            return Integer.parseInt(scanner.nextLine());
        } catch (Exception e) {
            return -1;
        }
    }
}