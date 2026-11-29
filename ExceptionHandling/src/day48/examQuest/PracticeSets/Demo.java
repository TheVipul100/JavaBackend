package day48.examQuest.PracticeSets;

class Res implements AutoCloseable {
        public void close() throws Exception {
            throw new Exception("close failed");
        }
    }

    public class Demo {
        public static void main(String[] args) {
            try (Res r = new Res()) {
                throw new RuntimeException("work failed");
            } catch (Exception e) {
                System.out.println("main report: " + e.getMessage());
                System.out.println("stapled count: " + e.getSuppressed().length);  // -->>> addSuppressed()is used for adding exception over the other one and not replace it with the will be stapled basically the
                // close failed will be suppressed over work failed and not replaced like finally block so gives length as 1 as that is suppressed
                System.out.println("stapled one: " + e.getSuppressed()[0].getMessage());
            }
        }
    }
/*
* This is why try-with-resources is preferred over manual finally for cleanup.
* It protects the real error, while a finally can hide it.
*
* addSuppressed() and getSuppressed()

Every exception object has a hidden list inside it for "other exceptions that also happened".

Method	                      What it does
addSuppressed(Throwable t)	Puts t into that hidden list
getSuppressed()	Returns the list as a Throwable[]
*
*
* An exception thrown in finally replaces any exception in flight, and the original is lost without a trace.
*  try-with-resources avoids this by suppressing the secondary exception instead."
* */