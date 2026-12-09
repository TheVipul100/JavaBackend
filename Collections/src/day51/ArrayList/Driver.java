package day51.ArrayList;

import java.util.ArrayList;
import java.util.Scanner;

public class Driver {

    static void main(String[] args) {
        ArrayList<String> list = new ArrayList<>();
        System.out.print("enter the size: ");
        Scanner sc = new Scanner(System.in);
        int total =  sc.nextInt();
        sc.nextLine();
        System.out.println("Enter the elements: ");
        for(int i=0;i<total;i++)
        {
            list.add(sc.nextLine());
        }
        int amount = 100;
//        list.add("chandigarh");
//        list.add("delhi");
//
//        list.add("chennai");
//
//        list.add("jaipur");
//
//        list.add("pune");
//        list.add("gurgaon");
//        list.add("noida");
//        list.add("coimbatore");
//        list.add("mysore");

        list.remove(2);
        list.add(2,"shimla");

        System.out.print(list.get(2)  + " ");
        System.out.println(amount);


        /*

 *1. The Scanner.nextInt() + nextLine() Bug

*When you type 3 and press Enter, sc.nextInt() reads only the 3 and leaves the invisible "Enter" key (\n)
 sitting in the input buffer. When your loop starts, the very first sc.nextLine() immediately eats that leftover
  newline as an empty string (""), leaving you with only 2 actual inputs!
*Fix: Add a dummy sc.nextLine(); right after sc.nextInt() to clear the buffer.
        * */




/*
* size : 9
* modCount :11 --->>>>no. of operations which inc. or dec.
*
*
* scanning(keyword) -->>going through each ele.
*
* qs. interview -->> why or in which scenario u r going to use arrayList --->>  when you have requirement of random read.
* when not to use focus on thissssss ->>>> inserting in between somewhere
* */




        /*
        *
                       Capacity (10)	                                                        Size (Current Count)
What it      :  The length of the hidden internal array Java        |       The actual number of elements currently stored in the list.
*                 creates in memory to hold your items.

* How it grows   : Automatically expands in the background when you   |    Increases by 1 each time you call add(), and decreases by 1 when you call remove().
*                       add more than 10 items.
*
*Controls Bounds?: No. You cannot access unused capacity slots directly. |    Yes. All index checks (get, set, remove, add(index, element)) validate strictly against size.
        * */
    }
}
