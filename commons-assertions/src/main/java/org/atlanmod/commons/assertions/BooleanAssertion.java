/*
 * Copyright (c) 2017-23 Atlanmod.
 *
 * All rights reserved. This program and the accompanying materials are made
 * available under the terms of the Eclipse Public License v2.0 which accompanies
 * this distribution, and is available at https://www.eclipse.org/legal/epl-2.0/
 */

package org.atlanmod.commons.assertions;

/**
 * The BooleanAssertion class provides a set of methods for performing assertions on boolean values.
 * Assertions are used to check that certain conditions are met during the execution of a program.
 */
public class BooleanAssertion extends AbstractAssertion implements BooleanAssertionInterface {

    /**
     * The actual value of the boolean variable being asserted.
     */
    private final boolean expression;

    /**
     * Constructs a new BooleanAssertion object with the specified actual value.
     *
     * @param actual the actual value of the boolean variable being asserted
     */
    private BooleanAssertion(boolean actual) {
        super(actual);
        expression = actual;
    }

    /**
     * Returns a new BooleanAssertion object with the specified actual value.
     *
     * @param actual the actual value of the boolean variable being asserted
     */
    public static BooleanAssertion boolAssertThat(boolean actual) {
        new BooleanAssertion(actual);
        return (BooleanAssertion) assertion();
    }

    /**
     * Asserts that the actual value is true.
     */
    @Override
    public BooleanAssertion isTrue() {
        if (!expression) {
            check = false;
            message += String.format(PATTERN, expression, true, "");
        }

        return this;
    }

    /**
     * Asserts that the actual value is false.
     */
    @Override
    public BooleanAssertion isFalse() {
        if (expression) {
            check = false;
            message += String.format(PATTERN, expression, false, "");
        }

        return this;
    }
}