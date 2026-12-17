package day57.LinkedHashSetandTreeset;

public class Order implements Comparable<Order>
{
    public String orderId;
    public String orderCategory;
    int price;

    public Order(String orderId, String orderCategory, int price) {
        this.orderId = orderId;
        this.orderCategory = orderCategory;
        this.price = price;
    }

    @Override
    public int compareTo(Order ord)
    {
        System.out.println("orderCategory(new) : " + this.orderCategory + " vs (existing) : " + ord.orderCategory);
        System.out.println("result : " + this.orderCategory.compareTo(ord.orderCategory));
        return this.orderId.compareTo(ord.orderId);

    }

}
