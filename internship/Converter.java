import java.util.*;
public class Converter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Map<String, Double> rates = new HashMap<>();
        rates.put("USD", 1.0);
        rates.put("INR", 83.0);
        rates.put("EUR", 0.92);
        System.out.print("Enter base currency (USD/INR/EUR): ");
        String base = sc.next().toUpperCase();
        System.out.print("Enter target currency (USD/INR/EUR): ");
        String target = sc.next().toUpperCase();
        System.out.print("Enter amount: ");
        double amount = sc.nextDouble();
        if (rates.containsKey(base) && rates.containsKey(target)) {
            double converted = (amount / rates.get(base)) * rates.get(target);
            System.out.printf("\n💱 %.2f %s = %.2f %s\n", amount, base, converted, target);
        } else {
            System.out.println("Invalid currency code.");
        }
        sc.close();
    }
}
