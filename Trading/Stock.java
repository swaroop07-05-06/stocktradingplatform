Package Trading;
import java.util.Random;

/**
 * Represents a single stock in the market.
 */
public class Stock {
    private final String symbol;
    private final String name;
    private double currentPrice;
    private static final Random random = new Random();

    public Stock(String symbol, String name, double initialPrice) {
        this.symbol = symbol;
        this.name = name;
        this.currentPrice = initialPrice;
    }

    public String getSymbol() {
        return symbol;
    }

    public String getName() {
        return name;
    }

    public double getCurrentPrice() {
        return currentPrice;
    }

    /**
     * Simulates a random price change for the stock.
     * The price can fluctuate by up to 5% up or down.
     */
    public void updatePrice() {
        // Fluctuation between -5% and +5%
        double changePercent = (random.nextDouble() - 0.5) / 10.0; // range from -0.05 to +0.05
        this.currentPrice += this.currentPrice * changePercent;
    }
}