package day48.examQuest.PracticeSets.Q3;

import day48.examQuest.PracticeSets.Q3.Exceptions.AccountLimitExceeded;
import day48.examQuest.PracticeSets.Q3.Exceptions.AccountNotFoundException;

public class Driver {

    public static void main(String[] args)
    {
        Bank bank = new Bank();
        try {
            bank.add(new Account("A1", "SBI_12", 500));
            bank.add(new Account("B4","SBI_12",244));
           bank.add(new Account("B1", "SBI_23",100));
//           bank.add(new Account("C9", "fwsv",2345));
//            bank.add(new Account("N2","SBI_12",3400));
        } catch (AccountLimitExceeded e) {
//           throw new RuntimeException();
            System.out.println(e.getMessage());
        }




        try {
            bank.transfer("A1", "B1", 200);
        }
        catch(AccountNotFoundException e)
        {
            System.out.println("Failed: " + e.getMessage());
        }

        try {
            bank.transfer("A1", "C9", 100);       // C9 doesn't exist
        } catch (AccountNotFoundException e) {
            System.out.println("Failed: " + e.getMessage());
        }

    }
}
