package day51.ArrayList;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Iterator;
import java.util.List;
import java.util.Scanner;
public class ArrayListMenu {

        public static void main(String[] args) {
            // Eager allocation: Object[20] created now, size is still 0
            List<Integer> list = new ArrayList<>(20);
//            Scanner sc = new Scanner(System.in);
            boolean running = true;

            try(Scanner sc = new Scanner(System.in))
            {
            while (running) {
                printMenu();
                try {
                    System.out.print("Enter choice: ");
                    int choice = sc.nextInt();

                    switch (choice) {
                        case 1: // add at end
                            System.out.print("Enter value: ");
                            list.add(sc.nextInt());              // autoboxing: int -> Integer
                            System.out.println("Added. Size = " + list.size());
                            break;

                        case 2: // insert at index
                            System.out.print("Enter index: ");
                            int idx = sc.nextInt();
                            System.out.print("Enter value: ");
                            int val = sc.nextInt();
                            list.add(idx, val);                  // may throw IndexOutOfBoundsException
                            System.out.println("Inserted " + val + " at index " + idx);
                            break;

                        case 3: // get by index
                            System.out.print("Enter index: ");
                            int gi = sc.nextInt();
                            System.out.println("Element at " + gi + " = " + list.get(gi)); // O(1)
                            break;

                        case 4: // remove by index
                            System.out.print("Enter index: ");
                            int ri = sc.nextInt();
                            int removed = list.remove(ri);       // remove(int index)
                            System.out.println("Removed " + removed + " from index " + ri);
                            break;

                        case 5: // remove by value
                            System.out.print("Enter value to remove: ");
                            int rv = sc.nextInt();
                            // Integer.valueOf forces remove(Object), not remove(int index)
                            boolean found = list.remove(Integer.valueOf(rv));
                            System.out.println(found ? "Removed value " + rv : "Value not found");
                            break;

                        case 6: // search
                            System.out.print("Enter value to search: ");
                            int sv = sc.nextInt();
                            int pos = list.indexOf(sv);          // linear scan, O(n)
                            System.out.println(pos >= 0 ? "Found at index " + pos : "Not found");
                            break;

                        case 7: // display
                            System.out.println("List = " + list + " | size = " + list.size());
                            break;

                        case 8: // safe removal of all even numbers while iterating
                            Iterator<Integer> it = list.iterator();
                            while (it.hasNext()) {
                                if (it.next() % 2 == 0) {
                                    it.remove();                 // safe, no ConcurrentModificationException
                                }
                            }
                            System.out.println("Removed all even numbers. List = " + list);
                            break;

                        case 9: // demonstrate fail-fast behavior
                            demoConcurrentModification();
                            /*
                            * one thread is already occupying an operation and u try to modify it without it being
                            * completed that throws this exception.
                            * This exception may be thrown by methods that have detected concurrent modification of an
                            *  object when such modification is not permissible.
                            *  Iterators that do this are known as fail-fast iterators, as they fail quickly and cleanly,
                             * rather that risking arbitrary, non-deterministic behavior at an undetermined time in the future.
                            * */
                            break;

                        case 0:
                            running = false;
                            System.out.println("Exiting...");
                            break;

                        default:
                            System.out.println("Invalid choice. Pick 0-9.");
                    }

                } catch (InputMismatchException e) {
                    System.out.println("Error: please enter a whole number.");
                    sc.nextLine();   // clear the bad token, otherwise infinite loop
                } catch (IndexOutOfBoundsException e) {
                    System.out.println("Error: invalid index. " + e.getMessage());
                } catch (Exception e) {
                    /*
                    * we can use scanner instead of bufferreader right
                    * Comparing Scanner and BufferedReader for the request.
                      Yes, Scanner works fine. The main difference is which exceptions you need to catch,
                    *because Scanner doesn't throw IOException when reading (it swallows it internally).
                    * */
                    System.out.println("Unexpected error: " + e);
                }
                //
//               finally {  Iteration 1:  as finally is inside the loop so everytime it will run and if this runs then
//                closing connection here at first closes the Scanner/
//                Iteration 2: sc.nextInt() is called on a closed Scanner and throws IllegalStateException: Scanner closed and that is
      //          caught by catch (Exception e), which prints "Unexpected error".
//                finally runs again (closing an already closed Scanner is harmless).
//                running var. is still true, so the loop repeats. Nothing can ever change running to false, because no input can be read anymore.
                //

//                    System.out.println("-----------------------------");
//                    sc.close();
                    /*
                    * this exception is caught by the catch block Having Exception e that swallows it without stopping the program
                    * so this makes it run in infinite loop
                  *  Unexpected error: java.lang.IllegalStateException: Scanner closed
                     */
                }
//                sc.close();
            }

        }

        private static void printMenu() {
            System.out.println("""
                1. Add value at end
                2. Insert value at index
                3. Get value by index
                4. Remove by index
                5. Remove by value
                6. Search value
                7. Display list
                8. Remove all even numbers (using Iterator)
                9. Demo ConcurrentModificationException
                0. Exit""");
        }

        private static void demoConcurrentModification() {
            List<Integer> temp = new ArrayList<>(List.of(1, 2, 3, 4));
            try {
                for (Integer n : temp) {
                    if (n == 2) {
                        temp.remove(n);   // structure change inside for-each (modCount changes)
                    }
                }
            } catch (java.util.ConcurrentModificationException e) {
                System.out.println("Caught ConcurrentModificationException (fail-fast iterator).");
            }
        }
}
