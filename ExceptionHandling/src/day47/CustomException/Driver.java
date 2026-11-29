package day47.CustomException;

public class Driver
{
    static void main(String[] args) {


// any class which is a subclass of Exception except runtimeException compiler knows that it is checked exception it forces to handle the exception
        PaymentMgmt mgmt = new PaymentMgmt();
        System.out.println("Driver.main()... START ");
        try {
            mgmt.doPayment("324356", 1200);
        }
        catch(Exception r)
        {
            r.printStackTrace(System.out);  // two streams r there one is sent to normal o/p that stdout and then the other stream is stderr
            //Exceptions and e.printStackTrace() write to stderr(error o/p shown in red line)
        }
        // form here you need to handle except. this inside main otherwise  abruptly termination of the prog.
        System.out.println("Driver.main()/.......ENDS ");
    }


    /*
    * C:\Users\vipul\.jdks\openjdk-25.0.2\bin\java.exe "-javaagent:C:\Program Files\JetBrains\IntelliJ IDEA 2025.3.3\lib\idea_rt.jar=56870" -Dfile.encoding=UTF-8
    * -Dsun.stdout.encoding=UTF-8 -Dsun.stderr.encoding=UTF-8 -classpath "E:\Java Backend\out\production\ExceptionHandling" day47.CustomException.Driver
    * Exception in thread "main" day47.CustomException.Exceptions.InsufficientBalance: 324356 does nto hav enough balance and current balance is: 1000
	* at day47.CustomException.PaymentMgmt.checkBalance(PaymentMgmt.java:17)
	* at day47.CustomException.PaymentMgmt.doPayment(PaymentMgmt.java:8)
	* at day47.CustomException.Driver.main(Driver.java:7)*/
}
