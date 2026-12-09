package day51.ArrayList;

import java.util.ArrayList;
import java.util.Scanner;

public class Driver1 {
    static void main(String[] args) {
        ArrayList<String> list = new ArrayList<>();

        list.add("chandigarh");
        list.add("delhi");

        list.add("chennai");

        list.add("jaipur");

        list.add("pune");
        list.add("gurgaon");
        list.add("noida");
        list.add("coimbatore");
        list.add("mysore");

        list.remove(4);
        list.add(4, "shimla");

        list.add(1,"hyderbad");
        list.remove(9);
    }
}