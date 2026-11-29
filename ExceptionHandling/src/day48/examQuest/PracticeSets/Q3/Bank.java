package day48.examQuest.PracticeSets.Q3;


import day48.examQuest.PracticeSets.Q3.Exceptions.AccountLimitExceeded;
import day48.examQuest.PracticeSets.Q3.Exceptions.AccountNotFoundException;

public class Bank {
    private Account[] accounts = new Account[3];
    private int count = 0;

    private static final int MAX_PER_PERSON = 2;

    private int countFor(String ownerId) {
        int n = 0;
        for (int i = 0; i < count; i++) {
            if (accounts[i].ownerId.equals(ownerId)) {
                n++;
            }
        }
        return n;
    }

    void add(Account a) throws AccountLimitExceeded
    {
        if (count == accounts.length) {
            throw new IllegalStateException("Bank is full, max " + accounts.length);  //technical
        }

        if(countFor(a.ownerId)>=MAX_PER_PERSON)     //business problem
        {
            throw new AccountLimitExceeded("particular user has more than " +MAX_PER_PERSON + " (acc.) --->>" +
                    " banks policy says cant have more than 2 account ");
        }
            accounts[count++] = a;

    }

    Account find(String id)
    {
        if (id == null)
        {
            throw new IllegalArgumentException("id must not be null");
        }

        for (int i = 0; i < count; i++)
        {
                if (accounts[i].id.equals(id)) {
                    return accounts[i];
                }
        }
        return null;
    }

    void transfer(String fromId, String toId, double amount) throws AccountNotFoundException {
        Account from = find(fromId);
        Account to = find(toId);
        if (from == null) {
            throw new AccountNotFoundException("Account not found: " + fromId);
        }
        if (to == null) {
            throw new AccountNotFoundException("Account not found: " + toId);
        }

        from.balance -= amount;
        to.balance += amount;
    }
}

/*
* predictable problem means an if check; unpredictable problem means try-catch.
*
* technical problem --  lets say arrayindexoutofbound here u even if gives a try catch but that doesnt gives a sense to the user.
*
* business problem -- lets say illegalStateException says that the bank account is full that gives a sense to the user. with the .length
* */
