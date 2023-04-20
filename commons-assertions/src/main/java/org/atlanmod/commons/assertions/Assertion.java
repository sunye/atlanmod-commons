package org.atlanmod.commons.assertions;

import java.util.concurrent.Semaphore;

public abstract class Assertion implements AssertionInterface {

    public static Assertion assertion;
    final Semaphore lock = new Semaphore(1);
    protected boolean check;
    protected String message;

    static final String PATTERN = "\nExpecting value (%s) to be %s (%s)";

    Assertion()
    {
        check = true;
        message = "Assertion failures : \n";

    }


    public String message()
    {
        String msg = this.message;
        lock.release();
        Assertion.assertion = null;
        return msg;
    }

    public boolean check()
    {
        return check;
    }

}
