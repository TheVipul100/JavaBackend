package LinkedList.day52;

import java.util.LinkedList;

public class Driver2
{
    static void main(String[] args) {

        LinkedList<String> list = new LinkedList<>();
        list.add("Banglore");
        list.add("Chennai");

        list.add("Hyderabad");
        list.add("Mysore");
        list.add("Delhi");

        list.add(1,"Chandigarh");
        // t.c:  O(1) + O(n)=O(N) adding in the "middle" of the DLL -- as we need to traverse the LL to reach
        // to the point then insert
       /* interview
       both have t.c of O(n) then which one to choose reading element through indexing then arrayList and if want to modify the data then LL
        */
        // shifting will be more expensive than finding


        list.removeLast();
        list.addLast("Vizag");


        System.out.println(list);



    }
}
