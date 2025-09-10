package StategyPattern;

import datamodels.*;

public class OrderCalculator {
    public double calculateFinalPrice(order oder , discountstrategy strategy){
        return strategy.applydiscount(oder);
    }
}