package collections.day49.practice;
import java.util.*;

public class ArrayListPract {

        public static void main(String[] args) {
            Collection<String> cart = new ArrayList<>();

            ArrayList<Integer> key = new ArrayList<>();

            // ADDING
            cart.add("Phone");
            cart.add("Charger");
            cart.add("Earphones");

            key.add(32);
            key.add(3);
            key.add(2);
            key.add(322);
            key.add(10);
            key.add(89);

             key.addFirst(7);
            System.out.println(key);


            for(int i=0;i<key.size();i++)
            {
                System.out.print(key.get(i) + " ");
            }
             //          for (Integer integer : key) {
            //                System.out.print(integer + " ");
            //            }

            System.out.println();
//       Scanner  sc = new Scanner(System.in);
//       sc.nextLine();
//       sc.hasNext();

            // Iterator: the manual way to loop (and safely remove while looping)
            Iterator<Integer> it = key.iterator();
            while (it.hasNext()) {
//                Returns true if the iteration has more elements. (In other words, returns true if next would return
                                                                    // an element rather than throwing an exception.)
                int p = it.next();  // looks for the next element
                if (p < 32) it.remove();   // safe removal during loop
            }

            System.out.println("................." + key);

            System.out.println(key.isEmpty());
            System.out.println(key.size());

            key.forEach(num -> System.out.println("elements are : " +num));  //lambda expression
            key.forEach(System.out::println);  //using method reference

            try {
                System.out.println("removed element: " + key.remove(4));
            }
            catch(IndexOutOfBoundsException e)
            {
                System.out.println(e.getMessage());
                //  System.out.println(e.getCause());  // returns either the cause or if it is nonexistent then null
            }
            System.out.println("removed object " + key.remove(Integer.valueOf(322))); // returns true / false
            System.out.println("final arraylist is : " + key);  // by default key .toString()
            /*
            * The List interface has two methods named remove:
              1.remove(int index) removes by position
              2.remove(Object o) removes by value
            * */

            /*
            *
            *Integer.valueOf(1) creates an Integer object, so Java calls remove(Object o) and deletes the element
            *  whose value is 1, which sits at index 3.
            * */

            // key--->>>>>>. galat object pass kregaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa to kya he milegaaaaaaaaaaaa


            //            System.out.println(cart);              // [Phone, Charger, Earphones]
//
//            // SIZE & EMPTY CHECK
//            System.out.println(cart.size());       // 3
//            System.out.println(cart.isEmpty());    // false
//
//            // SEARCHING
//            System.out.println(cart.contains("Charger")); // true
//
//            // REMOVING
//            cart.remove("Charger");                // removes this item
//            System.out.println(cart);              // [Phone, Earphones]
//
//            // CLEARING
//            cart.clear();                          // empties the cart
//            System.out.println(cart.isEmpty());    // true
        }
    }
