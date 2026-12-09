package day51.ArrayList;

import java.util.ArrayList;

public class Driver2 {

    int calc;

    public Driver2(int i) {
       this.calc=i;
    }

    static void main(String[] args) {
        ArrayList<Integer> lis = new ArrayList<>();
        ArrayList<Integer> lis1 = new ArrayList<>(20);
        lis.add(32);

        ArrayList<Driver2> lis2 = new ArrayList<>();
//        Driver2 dri = new Driver2(400);
        lis2.add(new Driver2(400));

        System.out.println(lis2);
//        System.out.println(lis);  // toString method is already overridden
//
//       int[] arr={23,45,787};
//        System.out.println(arr);   // generates hashcode as it doesn't override toString()

//        System.out.println(Arrays.toString(arr));

    }

 @Override
    public String toString()
    {
        return String.valueOf(calc) ;
    }
    /*
    * public static String valueOf(int i) {
        return Integer.toString(i);
    }

    * */
}
