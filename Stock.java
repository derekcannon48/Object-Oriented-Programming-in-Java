
/**
 * The Stock class is designed to construct objects with instance variables
 * price and symbol. Methods include getting symbol and price for a Stock
 * object and changing value of price of Stock object by a percentage.
 *
 * @author Derek G Cannon
 * @version 9/5/2023
 */
public class Stock{
    
    //instance variables to record the symbol of company and price of stock
    private double price;
    private String symbol;
    
    /**
     * @param symb currentPrice
     * Constructor for the Stock class.
     * Sets the instance variable of the class to the parameters
     * given to the constuctor.
     */
    public Stock(String symb, double currentPrice){
        symbol = symb;
        price = currentPrice;
    }
    
    /**
     * @return a string which is the stock symbol for the company 
     * with which price belongs to.
     */
    public String getSymbol(){
        return symbol;
    }
    
    /**
     * @return the current price of the stock.
     */
    public double getPrice(){
        return price;
    }
    
    /**
     * @param byPercent
     * Method takes a parameter byPercent being the percentage to increase 
     * or decrease stock by. Local variable decimal stores the decimal 
     * equivalent of parameter byPercent. Local variable toAdd stores
     * the amount that will be added to instance variable price. Instance
     * variable price then changes by the percentage of itself.
     */
    public void changePrice(double byPercent){
        double decimal = byPercent * 0.01;
        double toAdd = price * decimal;
        price = price + toAdd;
    }
}
