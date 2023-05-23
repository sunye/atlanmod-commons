/*
 * Copyright (c) 2017-23 Atlanmod.
 *
 * All rights reserved. This program and the accompanying materials are made
 * available under the terms of the Eclipse Public License v2.0 which accompanies
 * this distribution, and is available at https://www.eclipse.org/legal/epl-2.0/
 */

package org.atlanmod.commons.assertions;

public interface DoubleAssertionInterface extends AssertionInterface {

    static DoubleAssertionInterface doubleAssertThat(double actual) {
        return null;
    }

    /**
     * Sets a tolerance for equality
     *
     * @param tolerance the tolerance to be used
     */
    DoubleAssertionInterface usingToleranceOf(double tolerance);

    /**
     * Assert that actual and expected are equal, within the set tolerance; or no tolerance if tolerance has not been set
     *
     * @param expected the double actual should be equal to
     */
    DoubleAssertionInterface isEqualTo(double expected);

    /**
     * Assert that actual and expected are not equal, within the set tolerance; or no tolerance if tolerance has not been set
     *
     * @param expected the double actual should not be equal to
     */
    DoubleAssertionInterface isNotEqualTo(double expected);

    /**
     * Assert that actual is strictly greater than other
     *
     * @param other the double actual should be strictly greater than
     */
    DoubleAssertionInterface isGreaterThan(double other);

    /**
     * Assert that actual is strictly less than other
     *
     * @param other the double actual should be strictly lesser than
     */
    DoubleAssertionInterface isLessThan(double other);

    /**
     * Assert that actual is greater or equal to other within the set tolerance; or no tolerance if tolerance has not been set
     *
     * @param other the double actual should be greater or equal to
     */
    DoubleAssertionInterface isGreaterOrEqualTo(double other);

    /**
     * Assert that actual is less or equal to other within the set tolerance; or no tolerance if tolerance has not been set
     *
     * @param other the double actual should be lesser or equal to
     */
    DoubleAssertionInterface isLessOrEqualTo(double other);

    /**
     * Assert that actual is in a range
     *
     * @param bound1 1st bound of the range
     * @param bound2 2nd bound of the range
     */
    DoubleAssertionInterface isIn(double bound1, double bound2);

    /**
     * Assert that actual is in a range
     *
     * @param bound1 1st bound of the range
     * @param bound2 2nd bound of the range
     */
    DoubleAssertionInterface isNotIn(double bound1, double bound2);

    /**
     * Checks that the actual value is negative.
     *
     * @return this assertion object
     */
    public DoubleAssertionInterface isNegative();

    /**
     * Checks that the given value is not negative.
     *
     * @return this assertion object
     */
    public DoubleAssertionInterface isNotNegative();

    /**
     * Checks that the actual value is NaN (not a number).
     *
     * @return this assertion object
     */
    public DoubleAssertionInterface isNaN();

    /**
     * Checks that the actual value is not NaN (not a number).
     *
     * @return this assertion object
     */
    public DoubleAssertionInterface isNotNaN();

    /**
     * Asserts that the actual value is not zero, within the set tolerance; or no tolerance if tolerance has not been set.
     *
     * @return this DoubleAssertion object
     */
    public DoubleAssertionInterface isNotZero();

    /**
     * Checks that the actual value is zero, within the set tolerance.
     *
     * @return this assertion object
     */
    public DoubleAssertionInterface isZero();

    /**
     * Checks that the actual value is infinite.
     *
     * @return this assertion object
     */
    public DoubleAssertionInterface isInfinite();

    /**
     * Checks that the actual value is not infinite.
     *
     * @return this assertion object
     */
    public DoubleAssertionInterface isNotInfinite();

}
