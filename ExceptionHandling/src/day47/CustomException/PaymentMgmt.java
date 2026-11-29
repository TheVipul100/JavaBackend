package day47.CustomException;

import day47.CustomException.Exceptions.FundTransferException;
import day47.CustomException.Exceptions.InsufficientBalance;

public class PaymentMgmt
{
    public void doPayment(String account,int amount)  // whoever calling doPayment gets meaningful msg
    {
        // check the balance
       try {
           checkBalance(account, amount);
       }
       catch(InsufficientBalance e)
       { // either insufficient fund or acc. opened recently

           throw new FundTransferException("you do not have enough balance or"
                   + "in case you have just opened your account recently ,"
                   +  "please wait for 24 hrs before doing transfer ");

           // can be two reasons here : account created just now recently opened so need certain time
           // still will show insufficient fund --> chance
           /*
           *so ask u to wait for 24 hrs
           *  then actually the fund is less;
           *
           * */
       }
    }
    private boolean checkBalance (String account, int amount) throws InsufficientBalance
    {
        /*
         * below are the business exception
         * these now can be complained with that the particular person doesnt have much balance nullpointerexception doesnt make any sense here
         *
         * */
        boolean checkBalanceStatus=false;
        int balance = 1000; // comes from the dB just hardcoding as of now
        if(amount > balance)
        {
            // balance is not enough --> instead of just saying false can be any reason cant connect to DB that is also false or fund is not suffic. --> same false;
           throw new InsufficientBalance(account + "does not have enough balance and current balance is: " + balance);
  // from here we send insufficient balance and caller has two options then
        }
        else
        {
            checkBalanceStatus=true;
            //allow to transfer fund
        }
        return checkBalanceStatus;
    }

}
