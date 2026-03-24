import java.util.*;


public class Main {
    public static void main(String[] args) throws Exception {

        Scanner sc = new Scanner(System.in);

        // Market stocks
        ArrayList<Stock> market = new ArrayList<>();
        market.add(new Stock("TCS", 3500));
        market.add(new Stock("INFY", 1500));
        market.add(new Stock("RELIANCE", 2800));

        User user = new User("Trader");
        user.loadFromFile();

        while (true) {
            System.out.println("\n1.View Market");
            System.out.println("2.Buy Stock");
            System.out.println("3.Sell Stock");
            System.out.println("4.View Portfolio");
            System.out.println("5.Save & Exit");

int choice = sc.nextInt();


switch (choice) {
    case 1 -> {
        for (Stock s : market) s.display();
    }

    case 2 -> {
        System.out.print("Enter symbol: ");
        String sym = sc.next().trim();

        System.out.print("Enter quantity: ");
        int qty = sc.nextInt();

        boolean found = false;

        for (Stock s : market) {
            if (s.symbol.equalsIgnoreCase(sym)) {
                user.buy(s, qty);
                found = true;
                break;
            }
        }

        if (!found) System.out.println("Stock not found!");
    }

    case 3 -> {
        System.out.print("Enter name of product: ");
        String sym2 = sc.next().trim();

        System.out.print("Enter quantity: ");
        int qty2 = sc.nextInt();

        boolean found2 = false;

        for (Stock s : market) {
            if (s.symbol.equalsIgnoreCase(sym2)) {
                user.sell(s, qty2);
                found2 = true;
                break;
            }
        }

        if (!found2) System.out.println("Stock not found!");
    }

    case 4 -> user.showPortfolio();

    case 5 -> {
        user.saveToFile();
        System.out.println("Saved. Goodbye!");
    }
}
        }
    }
}