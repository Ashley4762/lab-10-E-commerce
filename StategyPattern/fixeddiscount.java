package StategyPattern;
import datamodels.order;
public class fixeddiscount implements discountstrategy{
    private final double amount;

    public fixeddiscount(double amount){
        this.amount = amount;
    }
    @Override
    public double applydiscount(order order) {
        return Math.max(0,order.getTotalPrice() - amount);
    }
    
}