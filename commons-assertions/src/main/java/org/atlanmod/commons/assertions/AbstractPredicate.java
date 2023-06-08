/*
 * Copyright (c) 2017-23 Atlanmod.
 *
 * All rights reserved. This program and the accompanying materials are made
 * available under the terms of the Eclipse Public License v2.0 which accompanies
 * this distribution, and is available at https://www.eclipse.org/legal/epl-2.0/
 */

package org.atlanmod.commons.assertions;

import org.atlanmod.commons.assertions.predicates.Predicate;

/**
 * The AbstractPredicate class provides a set of methods for performing assertions on various types of values.
 * Assertions are used to check that certain conditions are met during the execution of a program.
 */
public abstract class AbstractPredicate<Myself extends Predicate> implements Predicate {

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
     * Constructs a new AbstractPredicate object and associates it with the current thread.
     */
    AbstractPredicate() {
        //this.actualValue = actualValue;
        check = true;
        message = String.format("AbstractPredicate failures in thread %s : %n", Thread.currentThread().getName());
    }


    /**
     * Returns the message associated with the assertion.
     */
    @Override
    public String toString() {
        String msg = this.message;
        Assertions.removeCurrentAssertion();
        return msg;
    }

    /**
     * Returns the result of the assertion check.
     *
     * @return true if the assertion passed, false otherwise
     */
    public boolean check() {
        //Assertions.removeCurrentAssertion();
        return check;
    }

    public Myself withMessage(String message) {
        return me();
    }

    /**
     * Returns the dynamic type of this object
     *
     * @return this object, as its dynamic type
     */
    Myself me() {
        return (Myself) this;
    }
}