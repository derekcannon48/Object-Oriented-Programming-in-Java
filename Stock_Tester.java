/**
 * Tests the Stock class.
 * 
 * @author Derek G Cannon
 * @version 9/5/2023
 */
public class Tester
{
    /**
     * main() method
     */
    public static void main(String[] args)
    {
        Stock apple = new Stock("AAPL", 184.12);
        apple.changePrice(25.0);    // Apple up 25.0%!

        System.out.println(apple.getSymbol() + " now at: " +
                                                  apple.getPrice());

        Stock oracle = new Stock("ORCL", 120.65);
        oracle.changePrice(-15.0);    // Oracle down 15.0%!

        System.out.println(oracle.getSymbol() + " now at: " +
                                                  oracle.getPrice());
    }
}

