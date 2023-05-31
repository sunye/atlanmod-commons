/*
 * Copyright (c) 2017-23 Atlanmod.
 *
 * All rights reserved. This program and the accompanying materials are made
 * available under the terms of the Eclipse Public License v2.0 which accompanies
 * this distribution, and is available at https://www.eclipse.org/legal/epl-2.0/
 */

package org.atlanmod.commons.assertions;

public class IntAssertion extends AbstractAssertion implements IntAssertionInterface {

    private final int value;

    IntAssertion(int actual) {
        super(actual);
        value = actual;
    }


    public static IntAssertion intAssertThat(int actual) {
        new IntAssertion(actual);
        return (IntAssertion) AbstractAssertion.assertion();
    }

    /**
     * Assert that actual is equal to expected
     *
     * @param expected the int actual should be equal to
     */
    @Override
    public IntAssertionInterface isEqualTo(int expected) {
        if (value != expected) {
            check = false;
            message += String.format(PATTERN, value, expected, "");
        }
        return this;
    }

    /**
     * Assert that actual is not equal to expected
     *
     * @param expected the int equal should not be equal to
     */
    @Override
    public IntAssertionInterface isNotEqualTo(int expected) {
        if (value == expected) {
            check = false;
            message += String.format("%nExpecting value (%s) not to be %s (%s)", value, expected, "");
        }

        return this;
    }

    /**
     * Assert that actual is strictly greater than other
     *
     * @param other the int actual should be strictly greater than
     */
    @Override
    public IntAssertionInterface isGreaterThan(int other) {
        if (!(value > other)) {
            check = false;
            message += String.format("%nExpecting value (%s) to be strictly greater than %s (%s)", value, other, "");
        }
        return this;
    }

    /**
     * Assert that actual is strictly less than other
     *
     * @param other the int actual should be strictly lesser than
     */
    @Override
    public IntAssertionInterface isLessThan(int other) {
        if (!(value < other)) {
            check = false;
            message += String.format("%nExpecting value (%s) to be strictly less than %s (%s)", value, other, "");
        }
        return this;
    }

    /**
     * Assert that actual is greater or equal to other
     *
     * @param other the int actual should be greater or equal to
     */
    @Override
    public IntAssertionInterface isGreaterOrEqualTo(int other) {
        if (!(value >= other)) {
            check = false;
            message += String.format("%nExpecting value (%s) to be greater or equal to %s (%s)", value, other, "");
        }
        return this;
    }

    /**
     * Assert that actual is less or equal to other
     *
     * @param other the int actual should be lesser or equal to
     */
    @Override
    public IntAssertionInterface isLessOrEqualTo(int other) {
        if (!(value <= other)) {
            check = false;
            message += String.format("%nExpecting value (%s) to be less or equal to %s (%s)", value, other, "");
        }
        return this;
    }

    /**
     * Assert that actual is in a range
     *
     * @param bound1 1st bound of the range
     * @param bound2 2nd bound of the range
     */
    @Override
    public IntAssertionInterface isIn(int bound1, int bound2) {
        if (!((value >= bound1 && value <= bound2) || (value <= bound1 && value >= bound2))) {
            check = false;
            message += String.format("%nExpecting value (%s) to be between %s and %s", value, bound1, bound2);
        }
        return this;
    }

    /**
     * Assert that actual is in a range
     *
     * @param bound1 1st bound of the range
     * @param bound2 2nd bound of the range
     */
    @Override
    public IntAssertionInterface isNotIn(int bound1, int bound2) {
        if (((value >= bound1 && value <= bound2) || (value <= bound1 && value >= bound2))) {
            check = false;
            message += String.format("%nExpecting value (%s) to not be between %s and %s", value, bound1, bound2);
        }

        return this;
    }
}
