import java.util.HashMap;
import java.util.Scanner;
class Stock {
    String symbol;
    double price;

    public Stock(String symbol, double price) {
        this.symbol = symbol;
        this.price = price;
    }
}

class User {
    double balance = 10000; 
    HashMap<String, Integer> portfolio = new HashMap<>();

    public void buyStock(Stock stock, int qty) {
        double cost = stock.price * qty;
        if (cost <= balance) {
            balance -= cost;
            portfolio.put(stock.symbol,
                portfolio.getOrDefault(stock.symbol, 0) + qty);
            System.out.println("Bought " + qty + " shares of " + stock.symbol);
        } else {
            System.out.println("Not enough balance!");
        }
    }

    public void sellStock(Stock stock, int qty) {
        int owned = portfolio.getOrDefault(stock.symbol, 0);
        if (qty <= owned) {
            balance += stock.price * qty;
            portfolio.put(stock.symbol, owned - qty);
            System.out.println("Sold " + qty + " shares of " + stock.symbol);
        } else {
            System.out.println("Not enough shares to sell!");
        }
    }

    public void showPortfolio() {
        System.out.println("Portfolio: " + portfolio);
        System.out.println("Balance: $" + balance);
    }
}
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Stock aapl = new Stock("AAPL", 180);
        Stock tsla = new Stock("TSLA", 250);

        User user = new User();

        while (true) {
            System.out.println("\n1. Buy\n2. Sell\n3. View Portfolio\n4. Exit");
            int choice = sc.nextInt();

            if (choice == 4) {
                break;
            }

            System.out.print("Enter stock (AAPL/TSLA): ");
            String symbol = sc.next().toUpperCase();
            Stock selected = symbol.equals("AAPL") ? aapl : tsla;

            System.out.print("Quantity: ");
            int qty = sc.nextInt();

            if (choice == 1) {
                user.buyStock(selected, qty);
            } else if (choice == 2) {
                user.sellStock(selected, qty);
            } else if (choice == 3) {
                user.showPortfolio();
            }
        }

        sc.close();
    }
}