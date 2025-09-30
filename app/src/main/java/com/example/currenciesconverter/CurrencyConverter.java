package com.example.currenciesconverter;
public class CurrencyConverter {
    // Фиксированные курсы валют (на примере)
    private static final double USD_TO_EUR = 0.92;
    private static final double USD_TO_RUB = 95.0;
    private static final double EUR_TO_USD = 1.09;
    private static final double EUR_TO_RUB = 103.0;
    private static final double RUB_TO_USD = 0.0105;
    private static final double RUB_TO_EUR = 0.0097;

    public static double convert(double amount, String fromCurrency, String toCurrency) {

        if (fromCurrency.equals(toCurrency)) {
            return amount;
        }

        if (fromCurrency.equals("Доллар")) {
            switch (toCurrency) {
                case "Евро":
                    return amount * USD_TO_EUR;
                case "Рубль":
                    return amount * USD_TO_RUB;
            }
        }

        else if (fromCurrency.equals("Евро")) {
            switch (toCurrency) {
                case "Доллар":
                    return amount * EUR_TO_USD;
                case "Рубль":
                    return amount * EUR_TO_RUB;
            }
        }

        else if (fromCurrency.equals("Рубль")) {
            switch (toCurrency) {
                case "Доллар":
                    return amount * RUB_TO_USD;
                case "Евро":
                    return amount * RUB_TO_EUR;
            }
        }

        return 0; // Если что-то пошло не так
    }
}
