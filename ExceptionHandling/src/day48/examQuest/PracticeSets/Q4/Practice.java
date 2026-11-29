package day48.examQuest.PracticeSets.Q4;

import day48.examQuest.PracticeSets.Q4.Exceptions.AppException;
import day48.examQuest.PracticeSets.Q4.Exceptions.DbException;

public class Practice {
    static void main(String[] args) {


        try {
            throw new DbException("cannot close the connection");
        }
//        catch (AppException | DbException e) {  // dbexception is already covered by appException
        catch(AppException e){                    // catch only the parent, since it already covers the child

        System.out.println("exception caught: " + e.getMessage());
        }

//        catch (DbException e) {
        //    System.out.println("db");
        // } catch (AppException e) {
        //    System.out.println("app");
        // }
        //
        //Use Fix 1 when the handling is identical. Use Fix 2 when the child needs different handling. If you reversed
        // the order in Fix (parent first), you'd get the compile error from Q11, because the child catch would be unreachable.


        /*
        * Types in multi-catch must be disjoint: 'day48.examQuest.PracticeSets.Q4.Exceptions.DbException'
        *  is a subclass of 'day48.examQuest.PracticeSets.Q4.Exceptions.AppException'
        * */




//        try {
//            String s = null;
//            s.length();
//        } catch (NumberFormatException | NullPointerException e) {
//            System.out.println("caught " + e.getClass().getSimpleName());
//        }
    }
}
