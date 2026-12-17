package day55LinkedHashset.day55;

import java.util.HashSet;
import java.util.Set;

public class Driver2 {

    static void main(String[] args) {

        Customer cust = new Customer("vipul","prakash","prakvip@gmail.com");
        Customer cust1 = new Customer("jatin","singh","jatin@gmail.com");
        Customer cust2 = new Customer("jatin","singh","jatin@gmail.com");

        Customer cust3 = new Customer("sooraj","singh","sooraj1@gmail.com");

        System.out.println(cust1.equals(cust2) + " " + cust1.hashCode() + " " + cust2.hashCode());

        Set<Customer> set = new HashSet<>();

        set.add(cust);
        set.add(cust1);
        set.add(cust2);
        set.add(cust3);

        System.out.println("Set has : " + set.size());
    }
}
