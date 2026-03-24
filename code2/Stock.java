public class Stock {
    String symbol;
    double price;

    public Stock(String symbol, double price) {
        this.symbol = symbol;
        this.price = price;
    }

    public void display() {
        System.out.println(symbol + " : Rs " + price);
    }
}