/*
 * Copyright (c) 2017-23 Atlanmod.
 *
 * All rights reserved. This program and the accompanying materials are made
 * available under the terms of the Eclipse Public License v2.0 which accompanies
 * this distribution, and is available at https://www.eclipse.org/legal/epl-2.0/
 */

package org.atlanmod.commons.assertions;

public class DoubleAssertion extends AbstractAssertion implements DoubleAssertionInterface {


    private final double value;
    private double tolerance;

    private DoubleAssertion(double actual) {
        super(actual);
        value = actual;
        tolerance = 0.0;
    }

    public static DoubleAssertion doubleAssertThat(double actual) {
        new DoubleAssertion(actual);
        return (DoubleAssertion) assertion();
    }

    /**
     * Compares actual and expected, returns true if they are equal or within a tolerance
     *
     * @param actual
     * @param expected
     * @return boolean, true if within tolerance, false otherwise
     */
    private boolean thresholdCompare(double actual, double expected) {
        if (tolerance == 0.0) {
            return actual == expected;
        } else {
            return (Math.abs(actual - expected) < tolerance);
        }
    }

    /**
     * Sets a tolerance for equality
     *
     * @param tolerance the tolerance to be used
     */
    @Override
    public DoubleAssertionInterface usingToleranceOf(double tolerance) {
        this.tolerance = tolerance;
        return this;
    }

    /**
     * Assert that actual and expected are equal, within the set tolerance; or no tolerance if tolerance has not been set
     *
     * @param expected the double actual should be equal to
     */
    @Override
    public DoubleAssertionInterface isEqualTo(double expected) {
        if (!thresholdCompare(value, expected)) {
            check = false;
            message += String.format(PATTERN, value, expected, ("within tolerance : " + tolerance));
        }


        return this;
    }

    /**
     * Assert that actual and expected are not equal, within the set tolerance; or no tolerance if tolerance has not been set
     *
     * @param expected the double actual should not be equal to
     */
    @Override
    public DoubleAssertionInterface isNotEqualTo(double expected) {
        if (thresholdCompare(value, expected)) {
            check = false;
            message += String.format(PATTERN_FALSE, value, expected, ("within tolerance : " + tolerance));
        }
        return this;
    }

    /**
     * Assert that actual is strictly greater than other
     *
     * @param other the double actual should be strictly greater than
     */
    @Override
    public DoubleAssertionInterface isGreaterThan(double other) {
        if (!(value > other)) {
            check = false;
            message += String.format("\nExpecting value (%s) to greater than %s (%s)", value, other, "");
        }


        return this;
    }

    /**
     * Assert that actual is strictly less than other
     *
     * @param other the double actual should be strictly lesser than
     */
    @Override
    public DoubleAssertionInterface isLessThan(double other) {
        if (!(value < other)) {
            check = false;
            message += String.format("\nExpecting value (%s) to less than %s (%s)", value, other, "");
        }


        return this;
    }

    /**
     * Assert that actual is greater or equal to other within the set tolerance; or no tolerance if tolerance has not been set
     *
     * @param other the double actual should be greater or equal to
     */
    @Override
    public DoubleAssertionInterface isGreaterOrEqualTo(double other) {
        if (!(value > other || thresholdCompare(value, other))) {
            check = false;
            message += String.format("\nExpecting value (%s) to greater or equal to %s (%s)", value, other, "");
        }


        return this;
    }

    /**
     * Assert that actual is less or equal to other within the set tolerance; or no tolerance if tolerance has not been set
     *
     * @param other the double actual should be lesser or equal to
     */
    @Override
    public DoubleAssertionInterface isLessOrEqualTo(double other) {
        if (!(value < other || thresholdCompare(value, other))) {
            check = false;
            message += String.format("\nExpecting value (%s) to less or equal to %s (%s)", value, other, "");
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
    public DoubleAssertionInterface isIn(double bound1, double bound2) {
        if (!((value >= bound1 && value <= bound2) || (value <= bound1 && value >= bound2))) {
            check = false;
            message += String.format("\nExpecting value (%s) to be between %s and %s", value, bound1, bound2);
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
    public DoubleAssertionInterface isNotIn(double bound1, double bound2) {
        if (((value >= bound1 && value <= bound2) || (value <= bound1 && value >= bound2))) {
            check = false;
            message += String.format("\nExpecting value (%s) not to be between %s and %s", value, bound1, bound2);
        }


        return this;
    }


    /**
     * Asserts that the actual value is negative.
     *
     * @return this DoubleAssertion object
     */
    @Override
    public DoubleAssertionInterface isNegative() {
        if (value >= 0) {
            check = false;
            message += String.format("\nExpecting double (%f) to be negative", value);
        }
        return this;

    }

    /**
     * Asserts that the specified value is not negative.
     *
     * @return this DoubleAssertion object
     */
    @Override
    public DoubleAssertionInterface isNotNegative() {
        if (value < 0) {
            check = false;
            message += String.format("\nExpecting double (%f) to not be negative", value);
        }
        return this;

    }

    /**
     * Asserts that the actual value is NaN (not a number).
     *
     * @return this DoubleAssertion object
     */

    @Override
    public DoubleAssertionInterface isNaN() {
        if (!Double.isNaN(value)) {
            check = false;
            message += String.format("\nExpecting %f to be NaN", value);
        }
        return this;

    }


    /**
     * Asserts that the actual value is not NaN (not a number).
     *
     * @return this DoubleAssertion object
     */

    @Override
    public DoubleAssertionInterface isNotNaN() {
        if (Double.isNaN(value)) {
            check = false;
            message += String.format("\nExpecting %f to not be NaN", value);
        }
        return this;

    }

    /**
     * Asserts that the actual value is not zero, within the set tolerance; or no tolerance if tolerance has not been set.
     *
     * @return this DoubleAssertion object
     */
    @Override
    public DoubleAssertionInterface isNotZero() {
        if (thresholdCompare(value, 0.0)) {
            check = false;
            message += String.format("\nExpecting value (%s) to not be zero, within tolerance : %s", value, tolerance);
        }
        return this;
    }

    /**
     * Asserts that the actual value is not zero, within the set tolerance; or no tolerance if tolerance has not been set.
     *
     * @return this DoubleAssertion object
     */
    @Override
    public DoubleAssertionInterface isZero() {
        if (!thresholdCompare(value, 0.0)) {
            check = false;
            message += String.format("\nExpecting value (%s) to be zero, within tolerance : %s", value, tolerance);
        }
        return this;
    }

    /**
     * Asserts that the actual value is infinite.
     *
     * @return this DoubleAssertion object
     */
    @Override
    public DoubleAssertionInterface isInfinite() {
        if (!Double.isInfinite(value)) {
            check = false;
            message = String.format("Expecting a finite value, but found: %f", value);
        }
        return this;

    }

    /**
     * Asserts that the actual value is not infinite.
     *
     * @return this DoubleAssertion object
     */
    @Override
    public DoubleAssertionInterface isNotInfinite() {
        if (Double.isInfinite(value)) {
            check = false;
            message = String.format("Expecting an infinite value, but found: %f", value);
        }
        return this;

    }

    public double getTolerance() {
        return this.tolerance;
    }
}
