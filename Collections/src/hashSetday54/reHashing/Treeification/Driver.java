package hashSetday54.reHashing.Treeify_Untrification;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

public class Driver
{

    static void main(String[] args) {

        Employee emp1 = new Employee(101, "vipul", 2000);
        Employee emp5 = new Employee(102, "rahul", 3000);
        Employee emp2 = new Employee(110, "kranti", 4590);
        Employee emp3 = new Employee(101, "piyush", 2000);
        Employee emp4 = new Employee(102, "vikrant", 3000);
        Employee emp6 = new Employee(101, "virav", 2000);
        Employee emp7 = new Employee(102, "raj", 3000);
        Employee emp8 = new Employee(110, "keshav", 4590);
        Employee emp9 = new Employee(101, "vipul", 2000);
        Employee emp10 = new Employee(105,"keshav",56900);

        HashSet<Employee> set = new HashSet<>(64);

//        set.add(emp1);
//        set.add(emp2);
//        set.add(emp3);
//
//        set.add(emp4);
//        set.add(emp5);
//        set.add(emp6);
//
//        set.add(emp7);
//        set.add(emp8);
//        set.add(emp9);
//        set.add(emp10);

                Employee[] emp = {emp1,emp2,emp3,emp4,emp5,emp6,emp7,emp8,emp9,emp10};
                for(int i = 0; i<10; i++)
                   set.add(emp[i]);

        set.remove(emp1);
        set.remove(emp2);
        set.remove(emp3);
        set.remove(emp4);
        set.remove(emp7);

        for (Employee e : set) {
            System.out.println("[" + e.getName() + "]");
        }

//        List<Employee> list = new ArrayList<>();

        boolean flag= false;
        for(Employee e : set)
        {
           if(e.getName().equals("rahul"))  //
           {
               flag=true;
               break;
           }
        }
        if(flag)
        System.out.println("found");
        else
            System.out.println("not found");
    }
}
