package Set.day53;

import java.sql.SQLOutput;
import java.util.HashSet;


/*
* hashcode overridden : chance of duplicacy at a particular index
* equals method overriden : chance of duplicacy across index/buckets
* */

public class hashSet {

    static void main(String[] args) {
        String element = "Chandigarh";
        String element1= "Chandigarh";  // according to the index formula i got 7 as the index but in hashtable i got 8

        int hash = element.hashCode();
        int hash2= element1.hashCode();
        System.out.println(hash + "  ......  " + hash2);
//

        //>> consider 0 for +ve and 1 for -ve the first bit (signed i.e; decides your number) and
        // >>> ignores it (unsigned bit) it takes 00 to fill the left side
//        // bitwise AND operator to calculate the hashcode for an obj.  hash & (N-1) i.e; 16 ---> 0 to 15th --> 220088185
//


//        int index = hash & 15;   // till java 7 bitwise AND operator
//        System.out.println(index);



        int spreadHash = hash ^ (hash >>> 16);  // introduced calc. using Xor  16 here is the hexaDecimal 16-bits calc. atlast 4  bits
//
        int index = spreadHash & 15;  // modification before calc. index they calc. spreadHash
//
//        // till java 7 it was hash & 15 that used to give index 8  but after java 7 used spreadHash to get 9th as an index
//
        System.out.println(index);
//
//        /*
//        * default capacity : 16 that doubles everytime size*2+2;
//        * */
        HashSet<String> set = new HashSet<String>(16);  // is unordered to maintain uniqueness done using hashing that gives O(1)

        set.add("banglore");
        set.add("Chandigarh");
//        set.add(null);

        set.add("AHEMDABAD");
        set.add("banglore");
        set.add("delhi");


        set.add(null);

        System.out.println(set);

    }
}
