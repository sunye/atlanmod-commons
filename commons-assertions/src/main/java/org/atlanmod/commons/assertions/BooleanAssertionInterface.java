/*
 * Copyright (c) 2017-23 Atlanmod.
 *
 * All rights reserved. This program and the accompanying materials are made
 * available under the terms of the Eclipse Public License v2.0 which accompanies
 * this distribution, and is available at https://www.eclipse.org/legal/epl-2.0/
 */

package org.atlanmod.commons.assertions;

/**
 * The BooleanAssertionInterface interface provides a set of methods for performing assertions on boolean values.
 * Assertions are used to check that certain conditions are met during the execution of a program.
 */
public interface BooleanAssertionInterface extends AssertionInterface {

    /**
     * Returns a new BooleanAssertion object with the specified actual value.
     *
     * @param actual the actual value of the boolean variable being asserted
     */
    static BooleanAssertionInterface boolAssertThat(boolean actual) {
        return null;
    }

    /**
     * Asserts that the actual value is true.
     *
     */
    BooleanAssertionInterface isTrue();

    /**
     * Asserts that the actual value is false.
     *
     */
    BooleanAssertionInterface isFalse();
}