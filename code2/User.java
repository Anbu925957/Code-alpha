import java.io.*;
import java.util.*;

public class User {
    String name;
    double balance = 10000; 
    HashMap<String, Integer> portfolio = new HashMap<>();
    ArrayList<Transaction> history = new ArrayList<>();

    public User(String name) {
        this.name = name;
    }

    public void buy(Stock stock, int qty) {
        double cost = stock.price * qty;

        if (cost > balance) {
            System.out.println("Not enough balance!");
            return;
        }

        balance -= cost;
        portfolio.put(stock.symbol,
                portfolio.getOrDefault(stock.symbol, 0) + qty);

        history.add(new Transaction("BUY", stock.symbol, qty, stock.price));
        System.out.println("Bought successfully!");
    }

    public void sell(Stock stock, int qty) {
        int owned = portfolio.getOrDefault(stock.symbol, 0);

        if (qty > owned) {
            System.out.println("Not enough shares!");
            return;
        }

        balance += stock.price * qty;
        portfolio.put(stock.symbol, owned - qty);

        history.add(new Transaction("SELL", stock.symbol, qty, stock.price));
        System.out.println("Sold successfully!");
    }

    public void showPortfolio() {
        System.out.println("\n Portfolio ");
        for (String s : portfolio.keySet()) {
            System.out.println(s + " : " + portfolio.get(s) + " shares");
        }
        System.out.println("Balance: Rs " + balance);
    }

    public void saveToFile() throws Exception {
        PrintWriter pw = new PrintWriter("portfolio.txt");
        pw.println(balance);
        for (String s : portfolio.keySet()) {
            pw.println(s + "," + portfolio.get(s));
        }
        pw.close();
    }


    public void loadFromFile() throws Exception {
        File f = new File("portfolio.txt");
        if (!f.exists()) return;

        Scanner sc = new Scanner(f);
        balance = Double.parseDouble(sc.nextLine());

        while (sc.hasNextLine()) {
            String[] data = sc.nextLine().split(",");
            portfolio.put(data[0], Integer.parseInt(data[1]));
        }
        sc.close();
    }
}