package day46.invoiceGeneration;

public class InvoiceService {

    public void generateInvoice()
    {

        try{
            connectToDatabase();
            String name = "jhjghcf";  //
            name.lastIndexOf("j");  // exception occurs
            System.out.println("generating an invoice");

            System.exit(0);
            closingConnection();  // if finally is not declared then this mandatory executable block wont execute. bcz exception
            // occurred above line no. 11
        }
        catch(Exception e)
        {
            System.out.println("exception occurred");
            e.printStackTrace();
        }
        finally {               // exception or no exception -----mandatory exec. block in any situation
            System.out.println(closingConnection());
        }

        /*
        * any scenario in which finally wont execute ----only one condition
        *
        * wont execute only in one situation if jvm crash  -- finally block*/
    }

    private void connectToDatabase()  //  connection object
    {
        System.out.println("Connected to Database/......");
    }

    private boolean closingConnection()
    {
        System.out.println("connection closed.....");
        return true;
    }

}
