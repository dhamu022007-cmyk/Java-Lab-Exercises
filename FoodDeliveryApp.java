import java.util.*;
class FoodOrder {


    public double calculateAmount(double foodPrice) {
        return foodPrice;
    }


    public double calculateAmount(double foodPrice, int quantity) {
        return foodPrice * quantity;
    }


    public double calculateAmount(double foodPrice, int quantity, double deliveryCharge) {
        return (foodPrice * quantity) + deliveryCharge;
    }


    public double calculateAmount(double foodPrice, int quantity, double deliveryCharge, double discount) {
        double subTotal = foodPrice * quantity;
        double discountAmount = subTotal * (discount / 100);
        return (subTotal - discountAmount) + deliveryCharge;
    }
}

public class FoodDeliveryApp {
    public static void main(String[] args) {
        FoodOrder order = new FoodOrder();
        Scanner in=new Scanner(System.in);

        System.out.println("--- Food Order Receipts ---");
        double bp,del,dis;
        int q;
        System.out.println("Order 1 - Enter Base Price:");
        bp=in.nextDouble();
        double amt1 = order.calculateAmount(bp);
        System.out.println("Order 1 (Base Price Only): Rs." + amt1);


        System.out.println("Order 2 - Enter Base Price:");
        bp=in.nextDouble();
        System.out.println("Order 2 - Enter Quantity:");
        q=in.nextInt();
        double amt2 = order.calculateAmount(bp,q);
        System.out.println("Order 2 (Price & Quantity): Rs." + amt2);


        System.out.println("Order 3 - Enter Base Price:");
        bp=in.nextDouble();
        System.out.println("Order 3 - Enter Quantity:");
        q=in.nextInt();
        System.out.println("Order 3 - Enter Delivery Charge:");
        del=in.nextDouble();
        double amt3 = order.calculateAmount(bp,q,del);
        System.out.println("Order 3 (With Delivery Charge): Rs." + amt3);


        System.out.println("Order 4 - Enter Base Price:");
        bp=in.nextDouble();
        System.out.println("Order 4 - Enter Quantity:");
        q=in.nextInt();
        System.out.println("Order 4 - Enter Delivery Charge:");
        del=in.nextDouble();
        System.out.println("Order 4 - Enter Discount:");
        dis=in.nextDouble();
        double amt4 = order.calculateAmount(bp,q,del,dis);
        System.out.println("Order 4 (With Delivery &  Discount): Rs." + amt4);
    }
}
