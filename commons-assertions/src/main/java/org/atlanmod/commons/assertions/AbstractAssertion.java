/*
 * Copyright (c) 2017-23 Atlanmod.
 *
 * All rights reserved. This program and the accompanying materials are made
 * available under the terms of the Eclipse Public License v2.0 which accompanies
 * this distribution, and is available at https://www.eclipse.org/legal/epl-2.0/
 */

package org.atlanmod.commons.assertions;

import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/**
 * The AbstractAssertion class provides a set of methods for performing assertions on various types of values.
 * Assertions are used to check that certain conditions are met during the execution of a program.
 */
public abstract class AbstractAssertion<Myself extends AbstractAssertion> implements Assertion {

    //final Object actualValue;

    /**
     * A map of AbstractAssertion objects associated with each thread.
     */
    public static ConcurrentMap<Thread, AbstractAssertion> assertions = new ConcurrentHashMap<>();

    /**
     * The result of the assertion check.
     */
    protected boolean check;

    /**
     * The message associated with the assertion.
     */
    protected String message;

    /**
     * The pattern used to format assertion messages.
     */
    static final String PATTERN = "\nExpecting value (%s) to be %s (%s)";

    /**
     * The pattern used to format assertion messages when the assertion fails.
     */
    static final String PATTERN_FALSE = "\nExpecting value (%s) not to be %s (%s)";



    /**
     * Constructs a new AbstractAssertion object and associates it with the current thread.
     */
    AbstractAssertion() {
        //this.actualValue = actualValue;
        check = true;
        message = String.format("AbstractAssertion failures in thread %s : \n", Thread.currentThread().getName());
        if (Assertions.isActive)
            assertions.put(Thread.currentThread(), this);
    }

    /**
     * Returns the current AbstractAssertion object associated with the current thread.
     */
    public static AbstractAssertion assertion() {
        if (Assertions.isActive && assertions.containsKey(Thread.currentThread()))
            return assertions.get(Thread.currentThread());
        else
            return null;
    }

    /**
     * Returns the message associated with the assertion.
     */
    public String message() {
        String msg = this.message;
        AbstractAssertion.assertions.remove(Thread.currentThread());
        return msg;
    }

    /**
     * Returns the result of the assertion check.
     *
     * @return true if the assertion passed, false otherwise
     */
    public boolean check() {
        return check;
    }


    @Override
    public String toString() {
        return Objects.requireNonNull(assertion()).message();
    }

    /*
    public <T> void checkInvariant(Invariant<T> inv) {
        if (!inv.test((T) actualValue)) {
            check = false;
            message += String.format("\nExpecting actual (%s) to respect invariant (%s), but it does not", actualValue, inv);
        }
    }
    */

    /**
     * Returns the dynamic type of this object
     *
     * @return this object, as its dynamic type
     */
    Myself me() {
        return (Myself) this;
    }
}