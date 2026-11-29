package day46.calcDiscount;

public class Driver {

    static void main(String[] args) {

        Driver driver = new Driver();
        int result = driver.calDiscount(100,10);
        System.out.println(result);

    }

    public int calDiscount(int amount,int disc)
    {
        int finalAmount = 0;
        try
        {
            finalAmount = amount- (amount*disc/100);
//            return finalAmount; // java already calculated the return here
        }
        catch(Exception e)
        {
            System.out.println("exception here");
            e.printStackTrace();
        }
        finally {
            finalAmount=110;  // this block will always override if return --- is inside finally block
//             return finalAmount;
        }
       return finalAmount; // skipped after finally so......... but works of nothing is returned from above so will return the latest value  i.e; 110;
    }
}
