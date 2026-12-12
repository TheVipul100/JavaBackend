package hashSetday54.reHashing;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

public class Student
{

    String rollNumber;
    String name;
    String email;

    public Student(String rollNum,String name,String email)

    {
        this.rollNumber=rollNum;
        this.name=name;
        this.email=email;
    }
    @Override
    public boolean equals(Object obj)
    {
        Student s1 = (Student) obj;
       return s1.rollNumber.equals(this.rollNumber);

    }


    @Override
    public int hashCode()
    {
//        return this.rollNumber.hashCode();
        return Objects.hash(rollNumber);
    }
    public String toString()
    {
        return rollNumber + " " + name + " " + email ;
    }
}

class Driver2 {
    static void main(String[] args) {
//
//    HashSet <String> set = new HashSet<>(20);
//    set.add("fhvh");
        Student stud = new Student("101","vipul","prakshvipul");
        Student stud2 = new Student ("101","ranjit","ranjit");
        Student stud3 = new Student("103","jatin","jatinrea");

        HashSet<Student> set = new HashSet<>();
        set.add(stud);
        set.add(stud2);
        set.add(stud3);

//        System.out.println(set);

        Set<Student> seen = new HashSet<>();
//        set.clear();     2 ways to get the output either through creating another set or by clearing the set
        //Student[] s={ stud2, stud, stud3};
//        for(int i=0;i<s.length;i++)
//{
//         if(seen.add(s[i]))
//        System.out.println(s[i]);
//}
        for(Student e:set)
        {
            System.out.println(e);
        }



//        for(int i=0;i<set.size();i++)
//        System.out.println(stud.rollNumber.equals(stud2.rollNumber));
//        System.out.println("stud : " + stud.hashCode() + " stud2 : " + stud2.hashCode());
//        System.out.println(set.size());

    }
}
