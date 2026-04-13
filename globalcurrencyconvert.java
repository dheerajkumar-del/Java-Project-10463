public class globalcurrencyconvert {
    public class GlobalCurrencyConverter {

    static class ConverterEngine {
        // Static exchange rate constants (base: USD)
        static final double USD_TO_INR = 83.50;
        static final double USD_TO_EUR = 0.92;
        static final double USD_TO_GBP = 0.79;
        static final double USD_TO_JPY = 149.50;
        static final double USD_TO_AED = 3.67;

        // Static convert method - no object needed
        static double convert(double amount, String fromCurrency, String toCurrency) {
            double amountInUSD = toUSD(amount, fromCurrency);
            return fromUSD(amountInUSD, toCurrency);
        }

        static double toUSD(double amount, String currency) {
            switch (currency.toUpperCase()) {
                case "USD": return amount;
                case "INR": return amount / USD_TO_INR;
                case "EUR": return amount / USD_TO_EUR;
                case "GBP": return amount / USD_TO_GBP;
                case "JPY": return amount / USD_TO_JPY;
                case "AED": return amount / USD_TO_AED;
                default:
                    System.out.println("Unknown currency: " + currency);
                    return 0;
            }
        }

        static double fromUSD(double amount, String currency) {
            switch (currency.toUpperCase()) {
                case "USD": return amount;
                case "INR": return amount * USD_TO_INR;
                case "EUR": return amount * USD_TO_EUR;
                case "GBP": return amount * USD_TO_GBP;
                case "JPY": return amount * USD_TO_JPY;
                case "AED": return amount * USD_TO_AED;
                default:
                    System.out.println("Unknown currency: " + currency);
                    return 0;
            }
        }

        static void displayRates() {
            System.out.println("\n===== Current Exchange Rates (Base: USD) =====");
            System.out.println("1 USD = " + USD_TO_INR + " INR");
            System.out.println("1 USD = " + USD_TO_EUR + " EUR");
            System.out.println("1 USD = " + USD_TO_GBP + " GBP");
            System.out.println("1 USD = " + USD_TO_JPY + " JPY");
            System.out.println("1 USD = " + USD_TO_AED + " AED");
            System.out.println("==============================================\n");
        }
    }

    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("     GLOBAL CURRENCY CONVERTER          ");
        System.out.println("========================================");

        // Display all rates - called directly via ClassName
        ConverterEngine.displayRates();

        // Test conversions - no object instantiation needed
        System.out.println("===== Conversion Results =====\n");

        double result1 = ConverterEngine.convert(100, "USD", "INR");
        System.out.printf("100 USD = %.2f INR%n", result1);

        double result2 = ConverterEngine.convert(500, "INR", "USD");
        System.out.printf("500 INR = %.2f USD%n", result2);

        double result3 = ConverterEngine.convert(50, "EUR", "GBP");
        System.out.printf("50 EUR  = %.2f GBP%n", result3);

        double result4 = ConverterEngine.convert(1000, "JPY", "INR");
        System.out.printf("1000 JPY = %.2f INR%n", result4);

        double result5 = ConverterEngine.convert(200, "AED", "EUR");
        System.out.printf("200 AED = %.2f EUR%n", result5);

        double result6 = ConverterEngine.convert(75, "GBP", "JPY");
        System.out.printf("75 GBP  = %.2f JPY%n", result6);

        System.out.println("\n========================================");
        System.out.println("        Conversion Complete!            ");
        System.out.println("========================================");
    }
}
    
}
