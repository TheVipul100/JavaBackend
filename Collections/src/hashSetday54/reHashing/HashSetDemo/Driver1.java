package hashSetday54.reHashing.SirClass;

import java.util.HashSet;
import java.util.Set;

public class Driver1 {

    static void main(String[] args) {

  // here they are meaningfully equal as the content are same hashcode are also different so in hashtable the buckets will be different
        //but by Object class equals method it compares the reference
        Employee e1 = new Employee("Career");
        Employee e2 = new Employee("Career");

        System.out.println(e1.equals(e2));  // false
        System.out.println(e1.hashCode() + " " + e2.hashCode());  // two different obj;


        /*
        * two different obj.
        * equals  ---- > true
        * hashcode ----> 149928006 713338599 breaking 1st rule both should be overridden then only contract is maintained
        * */


        Set<Employee> set = new HashSet<>();
        set.add(e1);
        set.add(e2);

        System.out.println(set.size());  //2
        /*
        * ideally the objects should be same as the content are same but they r different so
        * we need to override to make it equal if u feel objects r equal then u make it equal java won't make it
        * */
    }
}

class Employee
{
    String name;

    public Employee(String name)
    {
        this.name = name;
    }

    @Override
  public boolean equals(Object o)  // what's being passed here is Object o = new Employeee();
    {                              // if Employeee is passed then no need to downcast
      Employee e2 = (Employee) o;  // internally the o here is an Employeeee.....
      boolean result = e2.name.equals(this.name); // comparing the name here and both are same then objects are same.
      return result;

      // but here we r breaking the rule
        // 1-->that if two objects are meaningfully same then hashcode must be same but here
        // 2-->
        //
        // hashcodes r diff. so need to override hashcode
    }

    @Override
    public int hashCode() {
        int hash = this.name.hashCode();
        return hash;
    }

     /*
     *  true
     *  2011231134 2011231134
     *  1 --> the size also changes once we override the hashCode() as now only one obj. is there as they have the same
     *  hashcode so unique only one is stored
     * */
}
