/*
 * Copyright (c) 2017-23 Atlanmod.
 *
 * All rights reserved. This program and the accompanying materials are made
 * available under the terms of the Eclipse Public License v2.0 which accompanies
 * this distribution, and is available at https://www.eclipse.org/legal/epl-2.0/
 */

package org.atlanmod.commons.assertions;

public interface LongAssertionInterface extends AssertionInterface {

    static LongAssertionInterface longAssertThat(long actual) {
        return null;
    }

    /**
     * Assert that actual is equal to expected
     *
     * @param expected the long actual should be equal to
     */
    LongAssertionInterface isEqualTo(long expected);

    /**
     * Assert that actual is not equal to expected
     *
     * @param expected the long actual should not be equal to
     */
    LongAssertionInterface isNotEqualTo(long expected);

    /**
     * Assert that actual is strictly greater than other
     *
     * @param other the long actual should be strictly greater than
     */
    LongAssertionInterface isGreaterThan(long other);

    /**
     * Assert that actual is strictly less than other
     *
     * @param other the long actual should be strictly lesser then
     */
    LongAssertionInterface isLessThan(long other);

    /**
     * Assert that actual is greater or equal to other
     *
     * @param other the long actual should be greater or equal to
     */
    LongAssertionInterface isGreaterOrEqualThan(long other);

    /**
     * Assert that actual is less or equal to other
     *
     * @param other the long actual should be lesser or equal to
     */
    LongAssertionInterface isLessOrEqualThan(long other);

    /**
     * Assert that actual is in a range
     *
     * @param bound1 1st bound of the range
     * @param bound2 2nd bound of the range
     */
    LongAssertionInterface isIn(long bound1, long bound2);

    /**
     * Assert that actual is in a range
     *
     * @param bound1 1st bound of the range
     * @param bound2 2nd bound of the range
     */
    LongAssertionInterface isNotIn(long bound1, long bound2);
}
