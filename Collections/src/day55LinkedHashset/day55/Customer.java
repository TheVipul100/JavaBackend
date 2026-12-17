package day55LinkedHashset.day55;

public class Customer {

    String firstName;
    String lastName;
    String email;

    public Customer(String firstName, String lastName, String email) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
    }

/*
* if only equals method is overridden then duplicacy occurs across indexes ..
*
* */
    @Override
    public boolean equals(Object obj)
    {
        Customer cust = (Customer) obj;
        return cust.firstName.equals(this.firstName) && cust.lastName.equals(this.lastName) && cust.email.equals(this.email);
    }

    @Override
    public int hashCode()
    {  // duplicate occurs within the same index -->>>>>>>chaining
        return this.firstName.hashCode() + this.lastName.hashCode() + this.email.hashCode();
    }
}
