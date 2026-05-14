package temp;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        TemperatureConverter converter = new TemperatureConverter(); //  OBJECT 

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

            if (!converter.isValidDouble(valueInput)) {
                System.out.println("Error: Invalid temperature value. Please enter a numeric value.\n");
                continue;
            }

            double temperature = Double.parseDouble(valueInput);

            System.out.print("Enter unit type (C, F, K): ");
            String unitInput = scanner.nextLine().trim().toUpperCase();

            if (!converter.isValidUnit(unitInput)) {
                System.out.println("Error: Invalid unit type. Please enter C, F, or K.\n");
                continue;
            }

            converter.displayConversions(temperature, unitInput);
        }

        scanner.close();
    }
}
