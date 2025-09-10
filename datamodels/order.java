package datamodels;
import java.util.List;

public record order(String orderId,List<Product> products, String customerEmaill) {
        public double getTotalPrice(){
            double total = 0;
            for (Product p : products){
                total += p.price();
            }
            return total;
        }
}