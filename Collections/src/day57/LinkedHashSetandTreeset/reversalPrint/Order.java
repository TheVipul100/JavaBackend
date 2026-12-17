package day57.LinkedHashSetandTreeset.reversalPrint;

public class Order implements Comparable<Order> {
    String orderId;
    String orderCategory;
    int price;

    public Order(String orderId, String orderCategory, int price) {
        this.orderId = orderId;
        this.orderCategory = orderCategory;
        this.price = price;
    }

    //Inside compareTo (natural ordering) in ascending order

//    @Override
//    public int compareTo(Order o)
//    {
//        int r = this.orderId.compareTo(o.orderId);   // attribute 1  returning 0 ie; duplicates then
//        if (r != 0) return r;                        // decided, stop here
//        return Integer.compare(this.price, o.price); // attribute 2 (tie-breaker)
//    }
    @Override
    public int compareTo(Order ord) {
        System.out.println("Comparing: " + this.orderId
                + " with " + ord.orderId);
        int result = ord.orderId.compareTo(this.orderId);
        System.out.println("Result: " + result);
        return result;
        //        return Integer.MIN_VALUE;
    }
}
