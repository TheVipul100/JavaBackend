package LinkedList.day52.Practice;

import java.util.*;

public class Driver {

    static void main(String[] args)
    {
        List<Integer> list = new LinkedList<>(List.of(10, 20, 30, 20));
        list.remove(Integer.valueOf(20));
        list.remove(1);
        System.out.println(list);

//        List<Integer> list = new LinkedList<>(List.of(1, 2, 3, 4));
//        for (Integer x : list)
//        {
//            if (x == 2) list.remove(x);
            //ConcurrentModificationException when a single thread tries too modify the list and iterator is still using the
            // list then this exception occurs/
            /*
            * Iterator<Integer> it = l.iterator();
while (it.hasNext()) {   when used with an iterator gives the output
    if (it.next() % 2 == 0) it.remove();
}
System.out.println(l);

Answer: [1, 3, 5]. Removing through the iterator is safe.
            * */
//        }
//        LinkedList<String> l = new LinkedList<>(List.of("A", "B", "C"));
//        ListIterator<String> it = l.listIterator();
//        it.next();
//        it.add("X");
//        it.set("G");
//        it.next();
//        it.set("Y");
//        System.out.println(l);
//        System.out.println(it);

/*Answer: [A, X, Y, C]. next() returns A. add("X") inserts at the cursor. The next next() returns B, and set("Y")
replaces it. Follow-up: what if you call it.set(...) immediately after it.add(...)? That throws IllegalStateException.
* */

//        List<Integer> a = new LinkedList<>(List.of(1, 2, 3));
//        List<Integer> b = new ArrayList<>(List.of(1, 2, 3));
//        System.out.println(a.equals(b));

      //  Answer: true. The List contract defines equality by elements in order, regardless of implementation.

        class Node
        {
            int val;
            Node next;
            Node(int v)
            {
                val = v;
            }
        }

        Node a = new Node(1);
        a.next = new Node(2);
        a.next.next = new Node(3);
        Node b = a.next;
        a.next = null;
        System.out.println(b.val + " " + (b.next == null ? "null" : b.next.val));   // b still hold the reference of b.data =2 and b.next = a node still exists
//        doing a.next just de-links or break the link
        System.out.println(a.next);
    }
}
