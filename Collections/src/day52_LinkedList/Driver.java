package LinkedList.day52;

import java.util.LinkedList;

public class Driver {

    static void main(String[] args) {  // Doubly LInked List
        LinkedList <String> list = new LinkedList<>();

        list.add("Banglore");
        list.add("Chennai");
        list.add(2,"jdhbvbs");  // this doesnt mean that it goes directly to second index it goes through 0 1 then 2
        list.add("Hyderabad");
        list.add("Mysore");
        list.add("Delhi");
        list.add(null);
        list.add(null);



        list.add("Chandigarh");
        list.add("Ahemdabad");
        list.add("Ahemdabad");
        System.out.println(list);

    }
}
