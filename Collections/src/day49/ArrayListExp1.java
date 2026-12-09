package collections.day49;

import java.util.ArrayList;
import java.util.Collection;

public class ArrayListExp1
{
    static void main(String[] args) {
        //creating a container which can hold something(objects)


        ArrayList<String> learner = new ArrayList<>();

        //storing the data
        learner.add("Vipul");
        learner.add("rahul");

        learner.add("Vipul");
        learner.add("rahul");
        learner.add("keshav");

        learner.add(null);
        learner.add("rahul");
        learner.add(null);

        learner.add("piyush");

        //read the data from the arrayList
        System.out.println(learner);
    }

}
