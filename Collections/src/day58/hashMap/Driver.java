package day58.hashMap;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;


public class Driver
{
   //storing value in key(will be unique) , value(can be duplicate) and updates the value if two same keys are there
    static void main(String[] args) {

        Set<String> set = new HashSet<>();  //hashmap
        set.add("Delhi");  // key --> delhi , value --> dummy value
        System.out.println(set);
        Map<String,String> map = new HashMap<>(); //default cap :16
        map.put("UP","Lucknow");
        map.put("Rajasthan","jaipur");
        map.put("Kerala","trivadrum");
        map.put("Tamil Nadu","chennai");
        map.put("Haryana","CG");
        map.put("Punjab","CG");
        System.out.println(map);
        System.out.println(map.get("KA"));  //returns null
        System.out.println(map.get("UP"));  // returns value for the key--> Lucknow
        // hashcode is generated on the basis of key and not value


        /*
        * interview qs.
        * 1.explain internal working of hashmap
        * 2.or how does hashmap works -->>>>>>>>>>> same ans for 1 & 2
        * 3. how does hashmap put() method works or get() method works in hashmap// same ans
        * whenever we call the get method on key we calculate the hashcode and
        * based on the hashcode it will check/identify the index where karnataka is stored
        * and then read the value
        *
        * 4-5 lines should tell
        * its is working on the hashing mechanism form sentence to answer hashcode is ok say but start with mechanism
        * assume :
        * on 7th index collision happens then it will go to that index and
        * stores in the form of linkedlist if all indexes got heavy collision then O(n)
        * if at particular index its collision then at that index is O(n)
        * */
    }
}
