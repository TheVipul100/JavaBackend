package day57.LinkedHashSetandTreeset.practiceQuestions;


/*
* IMPLEMENTED both LinkedHashSet and TreeSet
*
* */
public class Order //implements Comparable<Order>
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
        public boolean equals(Object ord)
        {
            Order order= (Order)ord;
            return order.orderId.equals(this.orderId);
        }

        @Override
        public int hashCode()
        {
            return this.orderId.hashCode();
        }
//
    //  lets say what if orders have the same ID but different categories?

    //        @Override
//        public int compareTo(Order ord)
//        {
//            int result = this.orderId.compareTo(ord.orderId);
//            if(result == 0)
//                 return this.orderCategory.compareTo(ord.orderCategory);
//
//            return result;
//        }

}
