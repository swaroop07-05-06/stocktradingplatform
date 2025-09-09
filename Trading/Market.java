package Trading;
import java.util.HashMap;
import java.util.Map;

/**
 * Simulates the stock market, containing a list of available stocks.
 */
public class Market {
    private final Map<String, Stock> stocks = new HashMap<>();

    public Market() {
        // Initialize with some sample stocks
        stocks.put("GOOGL", new Stock("GOOGL", "Alphabet Inc.", 135.00));
        stocks.put("AAPL", new Stock("AAPL", "Apple Inc.", 170.50));
        stocks.put("MSFT", new Stock("MSFT", "Microsoft Corp.", 330.00));
        stocks.put("TSLA", new Stock("TSLA", "Tesla, Inc.", 245.00));
        stocks.put("AMZN", new Stock("AMZN", "Amazon.com, Inc.", 130.00));
    }

    public Stock getStock(String symbol) {
        return stocks.get(symbol.toUpperCase());
    }

    public void displayMarket() {
        System.out.println("\n--- 📈 Current Market Prices ---");
        System.out.printf("%-10s %-20s %-10s\n", "Symbol", "Company", "Price");
        System.out.println("--------------------------------------------");
        for (Stock stock : stocks.values()) {
            System.out.printf("%-10s %-20s $%-10.2f\n", stock.getSymbol(), stock.getName(), stock.getCurrentPrice());
        }
        System.out.println("--------------------------------------------");
    }

    public void updateMarket() {
        for (Stock stock : stocks.values()) {
            stock.updatePrice();
        }
        System.out.println("\nMarket prices have been updated for the new day.");
    }
}