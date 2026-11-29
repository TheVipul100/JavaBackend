package day47.AccountMgmt;

import java.io.IOException;

public class AccountMgmt {

    public void openAccount(String name,String address){

        System.out.println("AccountMgmt.openAccount......Starts()");

        activateAccount("2345467");

        System.out.println("AccountMgmt.openAccount......Ends()");
    }

     private void activateAccount(String accNo)
     {
         System.out.println("AccountMgmt.activateAccount......Starts()");

         try {
             checkAccountStatus(null);
         }
         catch (Exception e) {  // skipped as exception occurs
             e.printStackTrace();  // worst practice always give some meaningful msg
         }
// before calling checkAccountStatus this method needs to know what all exception is the calling method throws
         System.out.println("AccountMgmt.activateAccount.......Ends()");
     }

     private boolean checkAccountStatus(String accNo) throws Exception { //-->part of method sign. tells that this
        // method may throw these exceptions please handle them {
         // method can throw multiple exceptions
         // what if this method has boolean
         try {
             accNo.startsWith("SBI"); // NPE -- risky code
         }
         catch(NullPointerException e )
         {
             System.out.println("NullPointerException");
         }
         catch (ArithmeticException e) {
             // throw -- >> create new exception object and throw it to the caller
             throw new ArithmeticException("Account is not starting with SBI");
//             throw new Exception(""Account is not starting with SBI""); //checked --> must be handled at the time of compilation
            /*
            * compile time exception checks the code and suggests to handle the exception so it asks to provide the
            * necessary exception that can be thrown to the caller and in turn you need to handle the exception
            * in the caller then main() and if nothing then jvm default exceptions handler throws the stacktrace.
            *
            * unchecked exception it never asks for handling these exceptions or throwing it from the method
            * to the caller
            *
            compile-time error
            * Unhandled exception: java.lang.Exception
            * */
         }
         return false;
     }
}
