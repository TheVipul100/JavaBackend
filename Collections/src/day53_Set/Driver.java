package Set.day53;

import java.sql.SQLOutput;

class Person
{

}
public class Driver
{
    public static void main(String[] args) {

        String city1 = "Banglore";
        String city2 = "Delhi";  //  we calculate the hashcode , on the basis of the element that generates the hashcode and in turn  gives the same index every time

        int hash1 = city1.hashCode(); // int -ve/+ve both
        int hash2 = city2.hashCode();

        System.out.println(hash1);
        System.out.println(hash2);

        /*
        * -1797434034
          65915436
          * */

        Person p = new Person();

        Person p2 = new Person();

        System.out.println("********************************");
        System.out.println(p.hashCode());
        System.out.println(p2.hashCode());
        System.out.println(p.equals(p));
    }
}
