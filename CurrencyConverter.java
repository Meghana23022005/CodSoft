import java.util.HashMap;
import java.util.Scanner;

public class CurrencyConverter {
    // Example rates (relative to 1 USD)
    private static HashMap<String, Double> rates = new HashMap<>();
    static {
        rates.put("USD", 1.0);
        rates.put("INR", 83.0);
        rates.put("EUR", 0.93);
        rates.put("JPY", 149.0);
        // Add more as needed
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Currency selection
        System.out.println("Available currencies: " + rates.keySet());
        System.out.print("Enter base currency: ");
        String base = sc.next().toUpperCase();
        System.out.print("Enter target currency: ");
        String target = sc.next().toUpperCase();

        if(!rates.containsKey(base) || !rates.containsKey(target)) {
            System.out.println("Invalid currency code!");
            sc.close(); // Close before exiting
            return;
        }

        // Amount input
        System.out.print("Enter amount to convert: ");
        double amount = sc.nextDouble();

        // Conversion
        double inUSD = amount / rates.get(base);
        double converted = inUSD * rates.get(target);

        // Display result
        System.out.printf("Converted Amount: %.2f %s\n", converted, target);

        sc.close(); // This fixes the resource leak warning
    }
}
