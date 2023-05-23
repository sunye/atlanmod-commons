/*
 * Copyright (c) 2017-23 Atlanmod.
 *
 * All rights reserved. This program and the accompanying materials are made
 * available under the terms of the Eclipse Public License v2.0 which accompanies
 * this distribution, and is available at https://www.eclipse.org/legal/epl-2.0/
 */

package org.atlanmod.commons.assertions;

public interface IntAssertionInterface extends AssertionInterface {


    static IntAssertionInterface intAssertThat(int actual) {
        return null;
    }

    /**
     * Assert that actual is equal to expected
     *
     * @param expected the int actual should be equal to
     */
    IntAssertionInterface isEqualTo(int expected);

    /**
     * Assert that actual is not equal to expected
     *
     * @param expected the int equal should not be equal to
     */
    IntAssertionInterface isNotEqualTo(int expected);

    /**
     * Assert that actual is strictly greater than other
     *
     * @param other the int actual should be strictly greater than
     */
    IntAssertionInterface isGreaterThan(int other);

    /**
     * Assert that actual is strictly less than other
     *
     * @param other the int actual should be strictly lesser than
     */
    IntAssertionInterface isLessThan(int other);

    /**
     * Assert that actual is greater or equal to other
     *
     * @param other the int actual should be greater or equal to
     */
    IntAssertionInterface isGreaterOrEqualTo(int other);

    /**
     * Assert that actual is less or equal to other
     *
     * @param other the int actual should be lesser or equal to
     */
    IntAssertionInterface isLessOrEqualTo(int other);

    /**
     * Assert that actual is in a range
     *
     * @param bound1 1st bound of the range
     * @param bound2 2nd bound of the range
     */
    IntAssertionInterface isIn(int bound1, int bound2);

    /**
     * Assert that actual is in a range
     *
     * @param bound1 1st bound of the range
     * @param bound2 2nd bound of the range
     */
    IntAssertionInterface isNotIn(int bound1, int bound2);

}
