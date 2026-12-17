package day56TreeSet;

import java.util.Set;
import java.util.TreeSet;

/*
* interview question
* what if we try to add custom objects to treeset instead of string which has compareTo method already overridden
* */

class Customer implements Comparable<Customer>{
    String city;
    Customer(String city)
    {
        this.city=city;
    }

    @Override
    public int compareTo(Customer other)
    {
//        return 0; // forcing all objects to be same....duplicates
        return this.city.compareTo(other.city);
    }

    public String toString()
   {
       return city ;
   }

//   public boolean equals(Object obj)
//   {
//       Customer cus = (Customer) obj;
//       return cus.city.equals(this.city);
    // when  compare an object with null then it throws null pointer exception that means the treeset cannot add null
//   }

}
public class Driver
{
    static void main(String[] args) {
        Set<Customer> link = new TreeSet<>();
        link.add(new Customer("delhi"));
        link.add(new Customer("deelhi"));
        link.add(new Customer("kerala"));
        link.add(new Customer("vizag"));
        link.add(new Customer("gurgaon"));
        link.add(new Customer("noida"));
        link.add(new Customer("chennai"));
//        link.add(null); --->>> tree set doesn't allow null values
        //no duplicates but still ordered and uniqueness
        link.add(new Customer("delhi"));
        link.add(new Customer("kerala"));
        link.add(new Customer("vizag"));
        link.add(new Customer("gurgaon"));
        link.add(new Customer("noida"));
        link.add(new Customer("chennai"));
        System.out.println(link);

 /*to add any custom objects to the treeset ,those objects must be comparable so that we can compare the two objects.
 *
 * */
    }
}

// the T.C will always be O(log n) // for add(), remove() and contains().

// how does treeset gets to know if the elements are duplicate
// it uses compareTo() method and if the compareTo method returns zero then it means its duplicates , where after comparison A==B results in 0 that means elements are duplicates
// if that methods returns -1 -ve , then first one is smaller
// if that methods returns 1 +ve, then first one is larger

/*
* You don't need to cast anything. The ClassCastException comes from the TreeSet itself, not from your code.

Why it happens

TreeSet keeps its elements sorted. To sort, it must compare objects, so when you call add(),
* it internally does something like this:  ((Comparable) key).compareTo(otherKey);

* interface -->> comparable -- compareTo()
  compareTo() does the job return type is int
*
* Your Customer class doesn't implement Comparable, so Java can't cast it to Comparable. That's the exact message: "Customer cannot be cast to java.lang.Comparable".

It fails on the first add() (see addEntryToEmptyMap in the stack trace), because TreeMap checks comparability even for the first element.
* */

/*
* A string needs to be compared with B string for sorting as treeSet doesnt implement hashing
* A -> greater than B - > -1
* B -> greater than A - > 1
* A = B both are same - > 0
*
*
* "Banglore"
* "Baanglore" this will be shown first
* */