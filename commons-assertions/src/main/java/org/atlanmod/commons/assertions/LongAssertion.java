/*
 * Copyright (c) 2017-23 Atlanmod.
 *
 * All rights reserved. This program and the accompanying materials are made
 * available under the terms of the Eclipse Public License v2.0 which accompanies
 * this distribution, and is available at https://www.eclipse.org/legal/epl-2.0/
 */

package org.atlanmod.commons.assertions;

public class LongAssertion extends AbstractAssertion implements LongAssertionInterface {


    private final long value;

    private LongAssertion(long actual) {
        super(actual);
        value = actual;
    }


    public static LongAssertion longAssertThat(long actual) {
        new LongAssertion(actual);
        return (LongAssertion) assertion();
    }

    /**
     * Assert that actual is equal to expected
     *
     * @param expected the long actual should be equal to
     */
    @Override
    public LongAssertionInterface isEqualTo(long expected) {
        if (value != expected) {
            check = false;
            message += String.format(PATTERN, value, expected, "");
        }
        return this;
    }

    /**
     * Assert that actual is not equal to expected
     *
     * @param expected the long actual should not be equal to
     */
    @Override
    public LongAssertionInterface isNotEqualTo(long expected) {
        if (value == expected) {
            check = false;
            message += String.format("\nExpecting value (%s) not to be %s (%s)", value, expected, "");
        }

        return this;
    }

    /**
     * Assert that actual is strictly greater than other
     *
     * @param other the long actual should be strictly greater than
     */
    @Override
    public LongAssertionInterface isGreaterThan(long other) {
        if (!(value > other)) {
            check = false;
            message += String.format("\nExpecting value (%s) to be strictly greater than %s (%s)", value, other, "");
        }
        return this;
    }

    /**
     * Assert that actual is strictly less than other
     *
     * @param other the long actual should be strictly lesser than
     */
    @Override
    public LongAssertionInterface isLessThan(long other) {
        if (!(value < other)) {
            check = false;
            message += String.format("\nExpecting value (%s) to be strictly less than %s (%s)", value, other, "");
        }
        return this;
    }

    /**
     * Assert that actual is greater or equal to other
     *
     * @param other the long actual should be greater or equal to
     */
    @Override
    public LongAssertionInterface isGreaterOrEqualThan(long other) {
        if (!(value >= other)) {
            check = false;
            message += String.format("\nExpecting value (%s) to be greater or equal to %s (%s)", value, other, "");
        }
        return this;
    }

    /**
     * Assert that actual is less or equal to other
     *
     * @param other the long actual should be lesser or equal to
     */
    @Override
    public LongAssertionInterface isLessOrEqualThan(long other) {
        if (!(value <= other)) {
            check = false;
            message += String.format("\nExpecting value (%s) to be less or equal to %s (%s)", value, other, "");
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
    public LongAssertionInterface isIn(long bound1, long bound2) {
        if (!((value >= bound1 && value <= bound2) || (value <= bound1 && value >= bound2))) {
            check = false;
            message += String.format("\nExpecting value (%s) to be between %s and %s", value, bound1, bound2);
        }
        return this;
    }

    /**
     * Assert that actual is not in a range
     *
     * @param bound1 1st bound of the range
     * @param bound2 2nd bound of the range
     */
    @Override
    public LongAssertionInterface isNotIn(long bound1, long bound2) {
        if (((value >= bound1 && value <= bound2) || (value <= bound1 && value >= bound2))) {
            check = false;
            message += String.format("\nExpecting value (%s) to not be between %s and %s", value, bound1, bound2);
        }

        return this;
    }
}
