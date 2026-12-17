package day57.LinkedHashSetandTreeset;

import java.util.Set;
import java.util.TreeSet;

public class Driver
{

    static void main(String[] args) {

        Order od1 = new Order("101","electronics - samsuuuuuuuunnnnnnnnnggggggggg",150);
        Order od8= new Order("101","electronics  - iphone",2_00_000);
        Order od9 = new Order("101","electronics - tablet",2000);

        Order od2 = new Order("102","books",2000);
        Order od3 = new Order("103","fruits",100);
        Order od4 = new Order("104","clothing",3000);
        Order od5 = new Order("110","grocery",1000);
        Order od6 = new Order("105","10-Min-Delivery",200);

        Set<Order> order = new TreeSet<>();
        order.add(od1);
        order.add(od8);
        order.add(od9);
        order.add(od4);
        order.add(od5);
        order.add(od6);
        order.add(od2);
        order.add(od3);
        for(Order od : order)
        {
            System.out.println(od.orderId +" " + od.orderCategory);
        }



    }

}
