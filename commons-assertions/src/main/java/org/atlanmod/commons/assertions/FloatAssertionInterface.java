/*
 * Copyright (c) 2017-23 Atlanmod.
 *
 * All rights reserved. This program and the accompanying materials are made
 * available under the terms of the Eclipse Public License v2.0 which accompanies
 * this distribution, and is available at https://www.eclipse.org/legal/epl-2.0/
 */

package org.atlanmod.commons.assertions;

public interface FloatAssertionInterface extends AssertionInterface {


    static FloatAssertionInterface floatAssertThat(float actual) {
        return null;
    }

    /**
     * Sets a tolerance for equality
     *
     * @param tolerance the tolerance to be used
     */
    FloatAssertionInterface usingToleranceOf(float tolerance);

    /**
     * Assert that actual and expected are equal, within the set tolerance; or no tolerance if tolerance has not been set
     *
     * @param expected the float actual should be equal to
     */
    FloatAssertionInterface isEqualTo(float expected);

    /**
     * Assert that actual and expected are not equal, within the set tolerance; or no tolerance if tolerance has not been set
     *
     * @param expected the float actual should not be equal to
     */
    FloatAssertionInterface isNotEqualTo(float expected);

    /**
     * Assert that actual is strictly greater than other
     *
     * @param other  the float actual should be strictly greater than
     */
    FloatAssertionInterface isGreaterThan(float other);

    /**
     * Assert that actual is strictly less than other
     *
     * @param other the float actual should be strictly lesser than
     */
    FloatAssertionInterface isLessThan(float other);

    /**
     * Assert that actual is greater or equal to other within the set tolerance; or no tolerance if tolerance has not been set
     *
     * @param other the float actual should be greater or equal to
     */
    FloatAssertionInterface isGreaterOrEqualTo(float other);

    /**
     * Assert that actual is greater or equal to other within the set tolerance; or no tolerance if tolerance has not been set
     *
     * @param other the float actual should be lesser or equal to
     */
    FloatAssertionInterface isLessOrEqualTo(float other);

    /**
     * Assert that actual is in a range
     *
     * @param bound1 1st bound of the range
     * @param bound2 2nd bound of the range
     */
    FloatAssertionInterface isIn(float bound1, float bound2);

    /**
     * Assert that actual is in a range
     *
     * @param bound1 1st bound of the range
     * @param bound2 2nd bound of the range
     */
    FloatAssertionInterface isNotIn(float bound1, float bound2);
}
