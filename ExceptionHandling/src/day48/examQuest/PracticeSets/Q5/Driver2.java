package day48.examQuest.PracticeSets.Q5;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Driver2 {
    public static void main(String[] args) {
        boolean run = true;
        try (Scanner sx = new Scanner(System.in)) {  // try-with-resource automatically closes the connection
            while (run) {
                try {
                    System.out.print("enter your choice (0-3) : ");
                    int number=sx.nextInt();
//                    int y;
                    switch(number){
                        case 1:
                            Integer.parseInt("abc");              // NumberFormatException
                            break;
//                           int x =
//                                y=   Integer.parseInt("134");       //chained assignment that java follows
//                            System.out.println(x);

                        case 2:
                            System.out.print("enter divider : ");
                            int divider = sx.nextInt();
                            int result = 50 / divider;            // ArithmeticException if divider == 0
                            int[] arr = new int[3];
                            arr[5] = result;                      // ArrayIndexOutOfBoundsException otherwise
                            break;

                        case 3:
                            String s = null;
                            s.length();                           // NullPointerException
                            break;
                        case 0:
                            run = false;
                            System.out.println("exiting");
                            break;
                        default:
                            throw new IllegalArgumentException("wrong choice, select between 0-3");
                }
            }
                catch (InputMismatchException e) {
                    System.out.println("Enter a valid integer");
                    sx.next();  // avoids infinite loop
                }
                catch (NumberFormatException e) {
                    System.out.println("Invalid number entered: " + e.getMessage());
                }
                catch (ArithmeticException e) {
                    System.out.println("Dividing by zero: " + e.getMessage());
                }
                catch (ArrayIndexOutOfBoundsException e) {
                    System.out.println("IndexOutOfBound: " + e.getMessage());
                }
                catch(IllegalArgumentException e)
                {
                    System.out.println("Wrong choice: " + e.getMessage());
                }
                catch (Exception e) {
                    System.out.println("Error: " + e.getMessage());
                }
            }
        }
    }
}
