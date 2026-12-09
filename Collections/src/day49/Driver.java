package collections.day49;

public class Driver
{
    static void main(String[] args) {

        /*
        * ******************* COLLECTIONS *******************   --->> storing and processing
        * */

        //1. store the data ->>>>> container(price) which holds -->>>here-->>primitive(int) values -->>>to process the data in future
        //why-------->>>>organise(keyword) as individually accessing take much time to read the data
        int[] price = {23,4245,763,2435,4,34675,84543};

        //2. process the data getting values > 1000

        System.out.println("Values are: ");
        for (int current : price) {
            if (current > 1000)
                System.out.print(current + " ");
        }
    }
}


/*
* limitations of array
* 1.size is decided at the time of compilation  -->>>>>>>  static in nature if u want to change the size of the array then u need to recreate it
* 2.limited functionality
*
*
* framework ------>>>...common features will be available-->>developed by someone , provides functionality
*
* */