package day48.examQuest.PracticeSets.Q3;

public class Account {
    String id;
    double balance;
    String ownerId;
    Account(String id,String ownerId, double balance)
    {
        this.id = id;
        this.ownerId=ownerId;
        this.balance = balance;
    }
}
