import java.util.*;


class Stock {
    String symbol;
    double price;

    Stock(String symbol, double price) {
        this.symbol = symbol;
        this.price = price;
    }
}


class Portfolio {
    Map<String, Integer> holdings = new HashMap<>();
    double balance = 10000.00; 

    void buy(Stock stock, int qty) {
        double cost = stock.price * qty;
        if (balance >= cost) {
            balance -= cost;
            holdings.put(stock.symbol, holdings.getOrDefault(stock.symbol, 0) + qty);
            System.out.println("Bought " + qty + " of " + stock.symbol);
        } else {
            System.out.println("Insufficient funds!");
        }
    }
}

public class Main {
    public static void main(String[] args) {
        List<Stock> market = Arrays.asList(
            new Stock("AAPL", 150.0),
            new Stock("GOOG", 2800.0),
            new Stock("TSLA", 700.0)
        );

        Portfolio userPortfolio = new Portfolio();
        Scanner scanner = new Scanner(System.in);

        
        System.out.println("--- Welcome to JavaTrade ---");
        market.forEach(s -> System.out.println(s.symbol + ": $" + s.price));
        
        System.out.print("Enter symbol to buy: ");
        String sym = scanner.next();
        
        market.stream().filter(s -> s.symbol.equalsIgnoreCase(sym)).findFirst().ifPresent(s -> {
            userPortfolio.buy(s, 1);
        });

        System.out.printf("Current Balance: $%.2f%n", userPortfolio.balance);
        scanner.close();
    }
}