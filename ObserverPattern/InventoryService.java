package ObserverPattern;

import datamodels.order;

public class InventoryService implements OrderObserver {
    public void update(order order){
        System.out.println("Inventory updated for order " + order.orderId());
    }

   
}