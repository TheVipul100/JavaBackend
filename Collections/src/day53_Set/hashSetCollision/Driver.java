package Set.day53.hashSetCollision;

import java.util.HashSet;

public class Driver
{
    static void main(String[] args) {
        HashSet<String> set = new HashSet<>();
        set.add("BLR");
        set.add("Ahemdabad");
        set.add("Delhi");
        set.add("Cd");
        set.add("Ahemdabad");
        set.add("Ahemdabad");

        /*
        *  set.add("banglore");
        set.add("Chandigarh");
                set.add(null);

        set.add("AHEMDABAD");
        set.add("banglore");
        set.add("delhi");
        * */

        System.out.println(set);


    }
}
