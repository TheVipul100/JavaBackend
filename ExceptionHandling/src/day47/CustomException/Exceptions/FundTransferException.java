package day47.CustomException.Exceptions;

public class FundTransferException extends  RuntimeException{


    public FundTransferException(String msg)
    {
        super(msg);  // will go to runtime exception
    }
}

// java 7 multiple catch block if u mention parent then child then it becomes unreachable
