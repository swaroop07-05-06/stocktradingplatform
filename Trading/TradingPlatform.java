package Trading;
import java.util.InputMismatchException;
import java.util.Map;
import java.util.Scanner;

/**
 * Main class for the Stock Trading Platform simulation.
 * Handles user interaction and orchestrates the application flow.
 */
public class TradingPlatform {
    private static final Market market = new Market();
    private static final Portfolio portfolio = new Portfolio(10000.00, "portfolio.txt"); // Start with $10,000
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        portfolio.loadPortfolio(); // Load existing portfolio at start
        run();
    }

    private static void run() {
        System.out.println("===== Welcome to the Stock Trading Platform =====");
        boolean exit = false;
        while (!exit) {
            printMenu();
            System.out.print("Please choose an option: ");
            try {
                int choice = scanner.nextInt();
                scanner.nextLine(); // Consume newline

                switch (choice) {
                    case 1:
                        market.displayMarket();
                        break;
                    case 2:
                        viewPortfolio();
                        break;
                    case 3:
                        buyStock();
                        break;
                    case 4:
                        sellStock();
                        break;
                    case 5:
                        market.updateMarket(); // Simulate passing of a day
                        break;
                    case 6:
                        portfolio.savePortfolio();
                        exit = true;
                        break;
                    default:
                        System.out.println("Invalid option. Please try again.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a number.");
                scanner.nextLine(); // Clear the buffer
            }
        }
        System.out.println("===== Thank you for using the platform! =====");
        scanner.close();
    }

    private static void printMenu() {
        System.out.println("\n--- Main Menu ---");
        System.out.println("1. Display Market Data");
        System.out.println("2. View Your Portfolio");
        System.out.println("3. Buy Stock");
        System.out.println("4. Sell Stock");
        System.out.println("5. Wait for Next Day (Update Market Prices)");
        System.out.println("6. Save and Exit");
    }

    private static void viewPortfolio() {
        System.out.println("\n--- 💼 Your Portfolio ---");
        System.out.printf("Cash Balance: $%.2f\n", portfolio.getCashBalance());
        System.out.println("\nHoldings:");
        if (portfolio.getHoldings().isEmpty()) {
            System.out.println("You do not own any stocks.");
        } else {
            System.out.printf("%-10s %-10s %-15s %-15s\n", "Symbol", "Shares", "Current Price", "Total Value");
            System.out.println("---------------------------------------------------------");
            for (Map.Entry<String, Integer> entry : portfolio.getHoldings().entrySet()) {
                Stock stock = market.getStock(entry.getKey());
                double totalValue = stock.getCurrentPrice() * entry.getValue();
                System.out.printf("%-10s %-10d $%-14.2f $%-14.2f\n", entry.getKey(), entry.getValue(), stock.getCurrentPrice(), totalValue);
            }
        }
        System.out.println("---------------------------------------------------------");
        System.out.printf("Total Portfolio Value: $%.2f\n", portfolio.getPortfolioValue(market));
    }

    private static void buyStock() {
        market.displayMarket();
        System.out.print("Enter the symbol of the stock to buy: ");
        String symbol = scanner.nextLine().toUpperCase();
        Stock stock = market.getStock(symbol);

        if (stock == null) {
            System.out.println("Error: Stock symbol not found.");
            return;
        }

        System.out.print("Enter number of shares to buy: ");
        try {
            int quantity = scanner.nextInt();
            scanner.nextLine(); // Consume newline
            if (quantity <= 0) {
                System.out.println("Error: Number of shares must be positive.");
                return;
            }
            portfolio.buyStock(stock, quantity);
        } catch (InputMismatchException e) {
            System.out.println("Invalid input. Please enter a valid number for shares.");
            scanner.nextLine(); // Clear buffer
        }
    }

    private static void sellStock() {
        viewPortfolio();
        if (portfolio.getHoldings().isEmpty()) return;

        System.out.print("\nEnter the symbol of the stock to sell: ");
        String symbol = scanner.nextLine().toUpperCase();
        Stock stock = market.getStock(symbol);

        if (stock == null || !portfolio.getHoldings().containsKey(symbol)) {
            System.out.println("Error: You do not own this stock.");
            return;
        }

        System.out.print("Enter number of shares to sell: ");
        try {
            int quantity = scanner.nextInt();
            scanner.nextLine(); // Consume newline
            if (quantity <= 0) {
                System.out.println("Error: Number of shares must be positive.");
                return;
            }
            portfolio.sellStock(stock, quantity);
        } catch (InputMismatchException e) {
            System.out.println("Invalid input. Please enter a valid number for shares.");
            scanner.nextLine(); // Clear buffer
        }
    }
}