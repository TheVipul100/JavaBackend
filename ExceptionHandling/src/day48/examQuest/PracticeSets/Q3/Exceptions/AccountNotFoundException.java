package day48.examQuest.PracticeSets.Q3.Exceptions;

import java.io.FileNotFoundException;

public class AccountNotFoundException extends Exception {       //checked

    public AccountNotFoundException(String message)
    {
        super(message);
    }

}
