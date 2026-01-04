
/**
 * TravelWallet class contains instance variable and methods for spending
 * local currency, exchanging dollars for local currency, and displaying
 * the total value of the wallet contents in dollars.
 *
 * @author Derek G Cannon
 * @version 9/12/2023
 */
public class TravelWallet
{
    //instance variables for the TravelWallet class
    private double dollars;
    private double localCurrency;
    private double exchangeRate;

    /**
     * TravelWallet constructor
     * @param exR the given exchange rate for the country being visited
     * TravelWallet sets the instance variable established in the
     * assignment criteria.
     */
    public TravelWallet(double exR){
        exchangeRate = exR;
        dollars = 100.0;
        localCurrency = 10000.0;
    }
    
    /**
     * @param amount the amount of local currency to be spent
     * spendLocal is the method for spending local currency, also
     * reassigns the value for localCurrency.
     */
    public void spendLocal(double amount)
    {
        localCurrency = localCurrency - amount;
    }
    
    /**
     * @param dol the amount in dollars to use for exchanging currency.
     * exchangeDollarsToLocal reassigns dollars by subtracting the param
     * from dollars. localCurrency multiplies param by the exchange rate
     * and adds that value to localCurrency, also reassigning localCurrency.
     */
    public void exchangeDollarsToLocal(double dol){
        dollars = dollars - dol;
        localCurrency =  localCurrency + (exchangeRate * dol);
    }
    
    /**
     * @return the amount of USD in the wallet
     * totalAmountInDollars creates local variable totalD. totalD is 
     * assigned dollars plus the current localCurrency divided by
     * exchangeRate which provides the USD value of localCurrency.
     */
    public double totalAmountInDollars(){
        double totalD = 0;
        totalD = dollars + (localCurrency / exchangeRate);
        return totalD;
    }
}
