import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.*;

public class CurrencyConverter {

    // Supported currencies with symbols
    private static final Map<String, String> CURRENCY_SYMBOLS = new LinkedHashMap<>();

    static {
        CURRENCY_SYMBOLS.put("USD", "$");
        CURRENCY_SYMBOLS.put("EUR", "€");
        CURRENCY_SYMBOLS.put("GBP", "£");
        CURRENCY_SYMBOLS.put("INR", "₹");
        CURRENCY_SYMBOLS.put("JPY", "¥");
        CURRENCY_SYMBOLS.put("AUD", "A$");
        CURRENCY_SYMBOLS.put("CAD", "C$");
    }

    // Fetch live exchange rates
    private static Map<String, Double> fetchRates(String baseCurrency) {
        Map<String, Double> rates = new HashMap<>();

        try {
            String apiUrl = "https://open.er-api.com/v6/latest/" + baseCurrency;
            URL url = new URL(apiUrl);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();

            conn.setRequestMethod("GET");
            conn.setConnectTimeout(5000);
            conn.setReadTimeout(5000);

            if (conn.getResponseCode() != 200) {
                return null;
            }

            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(conn.getInputStream()));

            StringBuilder response = new StringBuilder();
            String line;

            while ((line = reader.readLine()) != null) {
                response.append(line);
            }

            reader.close();

            String json = response.toString();

            // Extract "rates" JSON manually
            int start = json.indexOf("\"rates\"");
            if (start == -1) return null;

            int open = json.indexOf("{", start);
            int close = json.indexOf("}", open);

            String ratesData = json.substring(open + 1, close);

            String[] entries = ratesData.split(",");

            for (String entry : entries) {
                String[] parts = entry.split(":");

                if (parts.length == 2) {
                    String key = parts[0].replace("\"", "").trim();
                    try {
                        double value = Double.parseDouble(parts[1].trim());
                        rates.put(key, value);
                    } catch (Exception ignored) {}
                }
            }

        } catch (Exception e) {
            return null;
        }

        return rates;
    }

    // Fallback rates (USD base)
    private static Map<String, Double> getFallbackRates(String baseCurrency) {
        Map<String, Double> usdRates = new HashMap<>();

        usdRates.put("USD", 1.0);
        usdRates.put("INR", 83.5);
        usdRates.put("EUR", 0.92);
        usdRates.put("GBP", 0.79);
        usdRates.put("JPY", 149.8);

        double baseRate = usdRates.getOrDefault(baseCurrency, 1.0);

        Map<String, Double> converted = new HashMap<>();
        for (Map.Entry<String, Double> entry : usdRates.entrySet()) {
            converted.put(entry.getKey(), entry.getValue() / baseRate);
        }

        return converted;
    }

    // Read valid currency
    private static String readCurrency(Scanner sc, String message) {
        while (true) {
            System.out.print(message);
            String input = sc.nextLine().toUpperCase();

            if (CURRENCY_SYMBOLS.containsKey(input)) {
                return input;
            }

            System.out.println("Invalid currency. Try again.");
        }
    }

    // Read valid amount
    private static double readAmount(Scanner sc) {
        while (true) {
            try {
                System.out.print("Enter amount: ");
                double amount = Double.parseDouble(sc.nextLine());

                if (amount > 0) return amount;

                System.out.println("Amount must be greater than 0.");
            } catch (Exception e) {
                System.out.println("Invalid input. Enter numeric value.");
            }
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("=== Currency Converter ===");

        while (true) {

            // Currency selection
            String base = readCurrency(sc, "Enter base currency (e.g. USD): ");
            String target = readCurrency(sc, "Enter target currency (e.g. INR): ");

            if (base.equals(target)) {
                System.out.println("Same currency selected!");
                continue;
            }

            // Amount input
            double amount = readAmount(sc);

            // Fetch rates
            Map<String, Double> rates = fetchRates(base);
            boolean live = true;

            if (rates == null || rates.isEmpty()) {
                System.out.println("Using offline rates...");
                rates = getFallbackRates(base);
                live = false;
            } else {
                System.out.println("Live rates fetched.");
            }

            // Conversion
            Double rate = rates.get(target);

            if (rate == null) {
                System.out.println("Conversion not available.");
            } else {
                double result = amount * rate;
                String symbol = CURRENCY_SYMBOLS.get(target);

                System.out.println("Converted Amount: " + symbol + " " + result);
                System.out.println(live ? "(Live Rate)" : "(Fallback Rate)");
            }

            // Continue?
            System.out.print("Convert again? (yes/no): ");
            String choice = sc.nextLine();

            if (!choice.equalsIgnoreCase("yes")) break;
        }

        sc.close();
        System.out.println("Thank you!");
    }
}