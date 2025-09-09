Package Trading;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

/**
 * Represents the user's portfolio, including cash and stock holdings.
 * Manages buying, selling, and persistence of portfolio data.
 */
public class Portfolio {
    private double cashBalance;
    private final Map<String, Integer> holdings = new HashMap<>(); // Stock symbol -> number of shares
    private final String filename;

    public Portfolio(double initialCash, String filename) {
        this.cashBalance = initialCash;
        this.filename = filename;
    }

    public double getCashBalance() {
        return cashBalance;
    }

    public Map<String, Integer> getHoldings() {
        return holdings;
    }

    public boolean buyStock(Stock stock, int quantity) {
        double cost = stock.getCurrentPrice() * quantity;
        if (cashBalance >= cost) {
            cashBalance -= cost;
            holdings.put(stock.getSymbol(), holdings.getOrDefault(stock.getSymbol(), 0) + quantity);
            System.out.printf("Successfully bought %d shares of %s.\n", quantity, stock.getSymbol());
            return true;
        } else {
            System.out.println("Error: Insufficient funds to complete purchase.");
            return false;
        }
    }

    public boolean sellStock(Stock stock, int quantity) {
        if (holdings.getOrDefault(stock.getSymbol(), 0) >= quantity) {
            double proceeds = stock.getCurrentPrice() * quantity;
            cashBalance += proceeds;
            holdings.put(stock.getSymbol(), holdings.get(stock.getSymbol()) - quantity);
            // Remove stock from holdings if shares are zero
            if (holdings.get(stock.getSymbol()) == 0) {
                holdings.remove(stock.getSymbol());
            }
            System.out.printf("Successfully sold %d shares of %s.\n", quantity, stock.getSymbol());
            return true;
        } else {
            System.out.println("Error: You do not own enough shares to sell.");
            return false;
        }
    }

    public double getPortfolioValue(Market market) {
        double stocksValue = 0.0;
        for (Map.Entry<String, Integer> entry : holdings.entrySet()) {
            String symbol = entry.getKey();
            int quantity = entry.getValue();
            stocksValue += market.getStock(symbol).getCurrentPrice() * quantity;
        }
        return cashBalance + stocksValue;
    }

    public void savePortfolio() {
        try (PrintWriter writer = new PrintWriter(filename)) {
            writer.println("CASH:" + cashBalance);
            for (Map.Entry<String, Integer> entry : holdings.entrySet()) {
                writer.println(entry.getKey() + ":" + entry.getValue());
            }
            System.out.println("Portfolio saved successfully.");
        } catch (FileNotFoundException e) {
            System.err.println("Error: Could not save portfolio to file: " + e.getMessage());
        }
    }

    public void loadPortfolio() {
        File file = new File(filename);
        if (!file.exists()) {
            System.out.println("No saved portfolio found. Starting with a new one.");
            return;
        }
        try (Scanner fileScanner = new Scanner(file)) {
            holdings.clear();
            while (fileScanner.hasNextLine()) {
                String[] parts = fileScanner.nextLine().split(":");
                if (parts[0].equals("CASH")) {
                    this.cashBalance = Double.parseDouble(parts[1]);
                } else {
                    this.holdings.put(parts[0], Integer.parseInt(parts[1]));
                }
            }
            System.out.println("Portfolio loaded successfully.");
        } catch (FileNotFoundException e) {
            System.err.println("Error: Could not load portfolio from file: " + e.getMessage());
        }
    }
}