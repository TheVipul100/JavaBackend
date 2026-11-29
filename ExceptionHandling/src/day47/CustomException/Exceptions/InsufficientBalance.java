package day47.CustomException.Exceptions;

import java.io.Serial;

public class InsufficientBalance extends RuntimeException // unchecked exception
{  // custom exception
    @Serial
    private static final long serialVersionUID = 1L;
  public InsufficientBalance(String msg)
  {  // custom excep. wherever the balance is not sufficient we can throw this except.
      super(msg);
  }

}
