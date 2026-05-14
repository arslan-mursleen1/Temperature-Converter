package temp;

public class TemperatureConverter {

    // Validation Methods
    boolean isValidDouble(String input) {
        try {
            Double.parseDouble(input);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    boolean isValidUnit(String unit) {
        return unit.equals("C") || unit.equals("F") || unit.equals("K");
    }

    // Conversion Methods
    double celsiusToFahrenheit(double c) {
        return (c * 9.0 / 5.0) + 32;
    }

    double celsiusToKelvin(double c) {
        return c + 273.15;
    }

    double fahrenheitToCelsius(double f) {
        return (f - 32) * 5.0 / 9.0;
    }

    double fahrenheitToKelvin(double f) {
        return fahrenheitToCelsius(f) + 273.15;
    }

    double kelvinToCelsius(double k) {
        return k - 273.15;
    }

    double kelvinToFahrenheit(double k) {
        return celsiusToFahrenheit(kelvinToCelsius(k));
    }

    // Display Results
    void displayConversions(double temp, String unit) {

        System.out.println("\n--- Conversion Results ---");

        switch (unit) {
            case "C":
                System.out.println("  " + temp + "°C = "
                        + celsiusToFahrenheit(temp) + "°F = "
                        + celsiusToKelvin(temp) + "K");
                break;

            case "F":
                System.out.println("  " + temp + "°F = "
                        + fahrenheitToCelsius(temp) + "°C = "
                        + fahrenheitToKelvin(temp) + "K");
                break;

            case "K":
                System.out.println("  " + temp + "K = "
                        + kelvinToCelsius(temp) + "°C = "
                        + kelvinToFahrenheit(temp) + "°F");
                break;
        }

        System.out.println();
    }
}
