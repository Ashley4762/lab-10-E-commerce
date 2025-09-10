package DecoratorPattern;
import FactoryMethodPattern.*;
import datamodels.order;

public class InsuranceDecorator extends ShipmentDecorator{
    private final order order;
    public InsuranceDecorator(Shipment wrappedShipment, order order) {
        super(wrappedShipment);
        this.order = order;
    }
    public String getInfo(){
        return super.getInfo() + " + Insurance";
    }
    public double getCost(){
        return super.getCost() + order.getTotalPrice() * 10 / 100.0;
    }
    
}