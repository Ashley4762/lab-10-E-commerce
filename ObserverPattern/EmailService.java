package ObserverPattern;

import datamodels.order;

public class EmailService implements OrderObserver{

    @Override
    public void update(order order) {
        System.out.println("[Email Service] Confirmation email sent to " + order.customerEmaill() + " for order : " + order.orderId());
    }

    
    
}