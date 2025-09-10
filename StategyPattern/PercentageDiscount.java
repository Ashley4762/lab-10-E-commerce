package StategyPattern;

import datamodels.order;

public class PercentageDiscount implements discountstrategy{
    private final double precentage;

    public PercentageDiscount(double precentage){
        this.precentage = precentage;
    }
    @Override
    public double applydiscount(order order) {
        return order.getTotalPrice()* (1.0 - precentage / 100.0);
    }
}