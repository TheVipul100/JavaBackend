package day58.hashMap;


import java.util.HashMap;
import java.util.Map;

class Employee
{
    int id;
 // by making it final we can prevent this
    public Employee(int id) {
        this.id = id;
    }

    public int hashCode()
    {
        return Integer.hashCode(id);
    }
}
public class Driver1
{

    static void main(String[] args) {
        Map<Employee,String> map = new HashMap<>();
        Employee emp = new Employee(101);
        map.put(emp,"vipul");

        emp.id = 203;

        System.out.println(map.get(emp));

        System.out.println(map.size());    // 1

        emp.id = 101;

        System.out.println(map.get(emp));
    }

}


/*
*
* This experiment demonstrates three things:
- Changing a key's hash doesn't automatically relocate the entry.
- The HashMap still contains the original entry.
- Restoring the original ID makes the entry retrievable again.
*
* */