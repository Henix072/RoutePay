/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Main;

/**
 *
 * @author rinx
 */
import java.util.HashMap;
import java.util.Map;

public class FareCalculator {
    public static final double BASE_FARE = 12.0;
    public static final double ADDITIONAL_FARE = 5.0;
    public static final int KM_STEP = 5;

    private static final Map<String, Double> DISTANCES = new HashMap<>();

    // Same key no matter which town comes first
    private static String key(String a, String b) {
        return a.compareTo(b) < 0 ? a + "|" + b : b + "|" + a;
    }

    private static void add(String a, String b, double km) {
        DISTANCES.put(key(a, b), km);
    }

    static {
        // Cavite City (your real distances)
        add("Rosario", "Cavite City", 11);
        add("Noveleta", "Cavite City", 8.3);
        add("Kawit", "Cavite City", 11.5);
        add("Bacoor", "Cavite City", 16);
        add("Zapote", "Cavite City", 27);
        add("Naic", "Cavite City", 26);
        add("Tanza", "Cavite City", 15.2);

        // Zapote (your real distances)
        add("Rosario", "Zapote", 17.7);
        add("Bacoor", "Zapote", 7.4);
        add("Kawit", "Zapote", 10.6);
        add("Noveleta", "Zapote", 14.6);
        add("Tanza", "Zapote", 26.1);
        add("Naic", "Zapote", 36.1);

        // Noveleta (your real distances)
        add("Noveleta", "Naic", 22.2);
        add("Noveleta", "Tanza", 13.1);
        add("Noveleta", "Rosario", 3.1);
        add("Noveleta", "Kawit", 3.6);
        add("Noveleta", "Bacoor", 12.9);

        // Calculated from the Zapote distances (replace if you have real ones)
        add("Rosario", "Kawit", 7.1);
        add("Rosario", "Bacoor", 10.3);
        add("Rosario", "Tanza", 8.4);
        add("Rosario", "Naic", 18.4);
        add("Kawit", "Bacoor", 3.2);
        add("Kawit", "Tanza", 15.5);
        add("Kawit", "Naic", 25.5);
        add("Bacoor", "Tanza", 18.7);
        add("Bacoor", "Naic", 28.7);
        add("Tanza", "Naic", 10.0);
    }

    public static double getDistance(String from, String to) {
        if (from.equals(to)) {
            return 0;
        }
        return DISTANCES.get(key(from, to));
    }

    // 12 pesos + 5 pesos for every full 5 km
    public static double getBaseFare(double distanceKm) {
        int steps = (int) (distanceKm / KM_STEP);
        return BASE_FARE + (steps * ADDITIONAL_FARE);
    }

    public static double getDiscountRate(String discountType) {
        switch (discountType) {
            case "Student":
            case "PWD":
            case "Senior Citizen":
                return 0.20;
            default:
                return 0.0;
        }
    }
}
