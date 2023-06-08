/*
 * Copyright (c) 2017-23 Atlanmod.
 *
 * All rights reserved. This program and the accompanying materials are made
 * available under the terms of the Eclipse Public License v2.0 which accompanies
 * this distribution, and is available at https://www.eclipse.org/legal/epl-2.0/
 */

package org.atlanmod.commons.assertions.predicates;

public interface IntPredicate<Myself extends IntPredicate> extends NumberPredicate<Myself> {


    static IntPredicate intAssertThat(int actual) {
        return null;
    }

    /**
     * Assert that actual is equal to expected
     *
     * @param expected the int actual should be equal to
     */
    IntPredicate isEqualTo(int expected);

    /**
     * Assert that actual is not equal to expected
     *
     * @param expected the int equal should not be equal to
     */
    IntPredicate isNotEqualTo(int expected);

    /**
     * Assert that actual is strictly greater than other
     *
     * @param other the int actual should be strictly greater than
     */
    IntPredicate isGreaterThan(int other);

    /**
     * Assert that actual is strictly less than other
     *
     * @param other the int actual should be strictly lesser than
     */
    IntPredicate isLessThan(int other);

    /**
     * Assert that actual is greater or equal to other
     *
     * @param other the int actual should be greater or equal to
     */
    IntPredicate isGreaterOrEqualTo(int other);

    /**
     * Assert that actual is less or equal to other
     *
     * @param other the int actual should be lesser or equal to
     */
    IntPredicate isLessOrEqualTo(int other);

    /**
     * Assert that actual is in a range
     *
     * @param first 1st bound of the range
     * @param last 2nd bound of the range
     */
    IntPredicate isBetween(int first, int last);

    /**
     * Assert that actual is in a range
     *
     * @param first 1st bound of the range
     * @param last 2nd bound of the range
     */
    IntPredicate isNotBetween(int first, int last);

}
