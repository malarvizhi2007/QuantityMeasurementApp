package com.apps.quantitymeasurement;

public class QuantityMeasurementApp {

    // Inner class to represent Feet measurement
    public static class Feet {
        private final double value;

        // Constructor
        public Feet(double value) {
            this.value = value;
        }

        // Override equals() method
        @Override
        public boolean equals(Object obj) {

            // 1. Same reference check
            if (this == obj) return true;

            // 2. Null check
            if (obj == null) return false;

            // 3. Type check
            if (getClass() != obj.getClass()) return false;

            // 4. Value comparison
            Feet other = (Feet) obj;
            return Double.compare(this.value, other.value) == 0;
        }
    }

    // -------------------------------
    // Manual Test Methods (instead of JUnit)
    // -------------------------------

    public static void testFeetEquality_SameValue() {
        Feet f1 = new Feet(1.0);
        Feet f2 = new Feet(1.0);

        System.out.println("Same Value Test: " + f1.equals(f2)); // true
    }

    public static void testFeetEquality_DifferentValue() {
        Feet f1 = new Feet(1.0);
        Feet f2 = new Feet(2.0);

        System.out.println("Different Value Test: " + f1.equals(f2)); // false
    }

    public static void testFeetEquality_NullComparison() {
        Feet f1 = new Feet(1.0);

        System.out.println("Null Comparison Test: " + f1.equals(null)); // false
    }

    public static void testFeetEquality_DifferentClass() {
        Feet f1 = new Feet(1.0);
        String other = "1.0";

        System.out.println("Different Class Test: " + f1.equals(other)); // false
    }

    public static void testFeetEquality_SameReference() {
        Feet f1 = new Feet(1.0);

        System.out.println("Same Reference Test: " + f1.equals(f1)); // true
    }

    // -------------------------------
    // Main Method
    // -------------------------------
    public static void main(String[] args) {

        System.out.println("=== UC1: Feet Measurement Equality Tests ===\n");

        testFeetEquality_SameValue();
        testFeetEquality_DifferentValue();
        testFeetEquality_NullComparison();
        testFeetEquality_DifferentClass();
        testFeetEquality_SameReference();
    }
}