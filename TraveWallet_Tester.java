
/**
 * Tests TravelWallets.
 * 
 * @author Derek G Cannon
 * @version 9/12/2023
 */
public class Tester
{
    public static void main(String[] args)
    {
        // Tom visits Bali.  Local currency is the Indonesian rupiah (Rp)
        TravelWallet tom = new TravelWallet(15338.85);      // 1 US$ buys 15338.85 Rp

        tom.spendLocal(2500.0);          // spend 2500.0 Rp
        tom.exchangeDollarsToLocal(75.0); // exchange $75.0 to rupiah
        
        // print the total amount of all of the money in the wallet, in US$
        System.out.println("Tom has US$" + tom.totalAmountInDollars());

        // Kay visits Hungary.  Local currency is the forint (Ft)
        TravelWallet kay = new TravelWallet(363.75);      // 1 US$ buys 363.75 Ft
        
        kay.spendLocal(7500.0);          // spend 7500.0 Ft
        kay.exchangeDollarsToLocal(25.0); // exchange $25.0 to forints
        
        // print the total amount of all of the money in the wallet, in US$
        System.out.println("Kay has US$" + kay.totalAmountInDollars());
    }
}
