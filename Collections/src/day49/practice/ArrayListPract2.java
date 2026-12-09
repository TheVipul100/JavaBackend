package collections.day49.practice;

import java.sql.SQLOutput;
import java.util.ArrayList;
import java.util.List;

public class ArrayListPract2 {
    static void main(String[] args) {

        class Student {
            int id;
            Student(int id)
            { this.id = id; }
        }

        List<Student> list = new ArrayList<>();
        list.add(new Student(1));
        list.add(new Student(2));

        System.out.println(list);   // [Student@1b6d3586, Student@4554617c]  (hash codes vary)

        //version 2
        class Student1 {
            int id;
            Student1(int id) { this.id = id; }

            @Override
            public String toString() {
                return "Student1" +
                        "{id=" + id + "}";
            }
        }
        List<Student1> list1 = new ArrayList<>();
        list1.add(new Student1(1));
        list1.add(new Student1(2));
        System.out.println(list1);   // [Student{id=1}, Student{id=2}]
        /*
        *
        * Case	Output
                    List<String> or List<Integer>	Readable, because String and Integer already override toString()
                     List<YourClass> without toString()	ClassName@hashcode for each element
                     * */
    }
}
