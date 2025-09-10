package ObserverPattern;
import datamodels.*;
import java.util.ArrayList;
import java.util.List;

public class OrderProcessor {
    private final List<OrderObserver> observers = new ArrayList<>();

    public void register(OrderObserver observer){
        observers.add(observer);
    }
    public void unregister(OrderObserver observer){
        observers.remove(observer);
    }
    private void notifyObserver(order order){
        for (OrderObserver observer : observers){
            observer.update(order);
        }
    }
    public void processOrder(order order){
        System.out.println("\nProcessing order " + order.orderId() + "...");

        System.out.println("Order Processed successfully.");

        notifyObserver(order);
    }
}