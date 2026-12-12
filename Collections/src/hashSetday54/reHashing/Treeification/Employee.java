package hashSetday54.reHashing.Treeify_Untrification;

public class Employee
{

    int id;
    String name;
    int payment;

    public Employee(int id, String name, int payment) {
        this.id = id;
        this.name = name;
        this.payment = payment;
    }

    public String getName()
    {
      return this.name;
    }

//    @Override
//    public boolean equals(Object object)
//    {
//        Employee emp = (Employee) object;
//        return emp.name.equals(this.name) && emp.id == this.id;
//    }
//
    @Override
    public int hashCode()

            /*
            * 8th node access t.c--> O(1) inside this hash collision bcz we have hard coded so till 8th node as its a SLL
            * then t.c O(N) to search an element need to traverse then as soon as you hit the 9th object through reference
            * the T.C for that changes to O(log n)
            * */
    { // treefication  once it hits the 8th node in the same bucket then as we add the 9th object at that same index
        // then it switches to Balanced tree
        return 3902;  // hardcoded value
    }
//
//    @Override
//    public String toString()
//    {
//        return this.id+ this.name + this.payment;
    }
//}
