package day46.typesOfException;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.ObjectInputStream;

public class Driver {

    static void main(String[] args) {
 // exception always occur at runtime while execution of program

//          String name = null;
//          name.length();

          String className = "day46.typesOfException.Driver";   //package name/className

        try {

            ObjectInputStream oos= new ObjectInputStream(new FileInputStream(""));
            Class.forName(className); // to load the class into memory
            System.out.println("class loaded.............");

            /*

            * type of exception is : built-in && user defined exception

            * inside built-in we have,
                 checked exception
            * compiler throws exception  at runtime  but as the exceptions are "critical" so compiler knows about the exception
            * has details of such exceptions
            * Unhandled exception: java.lang.ClassNotFoundException -- compiler gives details of it
            * eg. CNF , IOException , FileNotFoundException
            *
            *
            * */

            /*
            *
            * Un-checked exception or runtime exception
            * not critical exceptions -- Arithmetic , nullPointerException etc.....
            *
            * */
      }
      catch(ClassNotFoundException e)
      {
          System.out.println("class not found");
          e.printStackTrace();
      }
        catch (FileNotFoundException e) {
           e.printStackTrace();
        }
        catch (IOException e) {
            e.printStackTrace();
        }
    }

}
