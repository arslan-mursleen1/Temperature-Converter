package temp;
 import java.util.Scanner;
public class TemperatureConverter {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("=== Temperature Converter ===");
        System.out.println("Units: C = Celsius, F = Fahrenheit, K = Kelvin");
        System.out.println("Type 'exit' to quit.\n");
        while (true) {
            System.out.print("Enter temperature value (or 'exit' to quit): ");
            String valueInput = scanner.nextLine().trim();
            if (valueInput.equalsIgnoreCase("exit")) {
                System.out.println("Goodbye!");
                break;
            }
            if (!isValidDouble(valueInput)) {
                System.out.println("Error: Invalid temperature value. Please enter a numeric value.\n");
                continue;
            }
            double temperature = Double.parseDouble(valueInput);
            System.out.print("Enter unit type (C, F, K): ");
            String unitInput = scanner.nextLine().trim().toUpperCase();
            if (!isValidUnit(unitInput)) {
                System.out.println("Error: Invalid unit type. Please enter C, F, or K.\n");
                continue;   }
            displayConversions(temperature, unitInput);
        }
        scanner.close();
    }
    // Validation Methods 
    static boolean isValidDouble(String input) {
        try {
            Double.parseDouble(input);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }  }
    static boolean isValidUnit(String unit) {
        return unit.equals("C") || unit.equals("F") || unit.equals("K");
    }
    // Conversion Methods
    static double celsiusToFahrenheit(double c) {
        return (c * 9.0 / 5.0) + 32;
    }
    static double celsiusToKelvin(double c) {
        return c + 273.15;
    }
    static double fahrenheitToCelsius(double f) {
        return (f - 32) * 5.0 / 9.0;
    }
    static double fahrenheitToKelvin(double f) {
        return fahrenheitToCelsius(f) + 273.15;
    }
    static double kelvinToCelsius(double k) {
        return k - 273.15;  }
    static double kelvinToFahrenheit(double k) {
        return celsiusToFahrenheit(kelvinToCelsius(k));  }
    // Display Result 
    static void displayConversions(double temp, String unit) {
        System.out.println("\n--- Conversion Results ---");
        switch (unit) {
            case "C":
                System.out.printf("  %.2f°C  =  %.2f°F  =  %.2fK%n",
                        temp, celsiusToFahrenheit(temp), celsiusToKelvin(temp));
                break;
            case "F":
                System.out.printf("  %.2f°F  =  %.2f°C  =  %.2fK%n",
                        temp, fahrenheitToCelsius(temp), fahrenheitToKelvin(temp));
                break;
            case "K":
                System.out.printf("  %.2fK  =  %.2f°C  =  %.2f°F%n",
                        temp, kelvinToCelsius(temp), kelvinToFahrenheit(temp));
                break;  }   System.out.println();
    } }
