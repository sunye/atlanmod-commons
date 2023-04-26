package org.atlanmod.commons.assertions;

import java.util.HashMap;
import java.util.concurrent.Semaphore;

public abstract class Assertion implements AssertionInterface {

    public static HashMap<Thread,Assertion>  assertions = new HashMap<Thread,Assertion>();

    protected boolean check;
    protected String message;

    static final String PATTERN = "\nExpecting value (%s) to be %s (%s)";

    Assertion()
    {
        assertions.put(Thread.currentThread(),this);
        check = true;
        message = String.format("Assertion failures in thread %s : \n", Thread.currentThread().getName());

    }

    public static Assertion assertion()
    {
        return assertions.get(Thread.currentThread());
    }


    public String message()
    {
        String msg = this.message;
        Assertion.assertions.remove(Thread.currentThread());
        return msg;
    }

    public boolean check()
    {
        return check;
    }

}
