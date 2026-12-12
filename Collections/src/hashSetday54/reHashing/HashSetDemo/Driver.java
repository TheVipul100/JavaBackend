package hashSetday54.reHashing.SirClass;

import java.util.HashSet;

public class Driver
{
   /*
   * 2 different concepts
   *
   * 1. resizing
   * 2. rehashing
   *
   * lF
   * tH:
   *
   * we can change the lF as well 0.75% best to avoid the collision at maxChance otherwise we can set the Lf
   *
   * resizing :  is basically increasing the size or the capacity of the HashSet
   * rehashing : is as resizing takes place,to decrease the chance of collision we go with rehashing as we change the input, output also changes.
   * */
    static void main(String[] args) {
        HashSet<String> set = new HashSet<>(20);
        set.add("BLR1");
        set.add("BLR2");
        set.add("BLR3");
        set.add("BLR4");

        set.add("BLR5");
        set.add("BLR6");
        set.add("BLR7");
        set.add("BLR8");

        set.add("BLR9");
        set.add("BLR10");
        set.add("BLR11");
        set.add("BLR12");
        System.out.println(" before rehashing"+ set);  // threshold is 12 with load factor :75%
  // here in this case hash collision has happened for BLR10 and that is stored as a next reference within the bucket having an existing element
        // i.e; element.next->
        set.add("BLR13");
        System.out.println("after rehashing: " + set);  // now threshold becomes 24 as soon as 13 element is added to the Set
        // after rehashing takes place the BLR10 appears at index 2

        /*
        * Why it matters (the trade-off)
Load factor	Memory	Collisions	Lookup speed	Resizes
Lower (e.g. 0.5)	More wasted space	Fewer	Faster	More frequent
Higher (e.g. 0.9)	Less space	More	Slower	Less frequent

0.75 is a good balance between time and space cost.
        * */

    }
}
