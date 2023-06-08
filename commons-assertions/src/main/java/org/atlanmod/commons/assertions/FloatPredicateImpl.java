/*
 * Copyright (c) 2017-23 Atlanmod.
 *
 * All rights reserved. This program and the accompanying materials are made
 * available under the terms of the Eclipse Public License v2.0 which accompanies
 * this distribution, and is available at https://www.eclipse.org/legal/epl-2.0/
 */

package org.atlanmod.commons.assertions;

import org.atlanmod.commons.assertions.predicates.FloatPredicate;
import org.atlanmod.commons.assertions.predicates.NumberPredicate;

public class FloatPredicateImpl extends AbstractPredicate implements FloatPredicate {


    private final float value;
    private float tolerance;

    FloatPredicateImpl(float actual) {
        value = actual;
        tolerance = 0f;
    }

    /**
     * Compares actual and expected, returns true if they are equal or within a tolerance
     *
     * @param actual
     * @param expected
     * @return boolean, true if within tolerance, false otherwise
     */
    private boolean thresholdCompare(float actual, float expected) {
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
    public org.atlanmod.commons.assertions.predicates.FloatPredicate usingToleranceOf(float tolerance) {
        this.tolerance = tolerance;
        return this;
    }

    /**
     * Assert that actual and expected are equal, within the set tolerance; or no tolerance if tolerance has not been set
     *
     * @param expected the float actual should be equal to
     */
    @Override
    public org.atlanmod.commons.assertions.predicates.FloatPredicate isEqualTo(float expected) {
        if (!thresholdCompare(value, expected)) {
            check = false;
            message += String.format(PATTERN, value, expected, ("within tolerance : " + tolerance));
        }


        return this;
    }

    /**
     * Assert that actual and expected are not equal, within the set tolerance; or no tolerance if tolerance has not been set
     *
     * @param expected the float actual should not be equal to
     */
    @Override
    public org.atlanmod.commons.assertions.predicates.FloatPredicate isNotEqualTo(float expected) {
        if (thresholdCompare(value, expected)) {
            check = false;
            message += String.format(PATTERN_FALSE, value, expected, ("within tolerance : " + tolerance));
        }


        return this;
    }

    /**
     * Assert that actual is strictly greater than other
     *
     * @param other the float actual should be strictly greater than
     */
    @Override
    public org.atlanmod.commons.assertions.predicates.FloatPredicate isGreaterThan(float other) {
        if (!(value > other)) {
            check = false;
            message += String.format("%nExpecting value (%s) to greater than %s (%s)", value, other, "");
        }


        return this;
    }

    /**
     * Assert that actual is strictly less than other
     *
     * @param other the float actual should be strictly lesser than
     */
    @Override
    public org.atlanmod.commons.assertions.predicates.FloatPredicate isLessThan(float other) {
        if (!(value < other)) {
            check = false;
            message += String.format("%nExpecting value (%s) to less than %s (%s)", value, other, "");
        }


        return this;
    }

    /**
     * Assert that actual is greater or equal to other within the set tolerance; or no tolerance if tolerance has not been set
     *
     * @param other the float actual should be greater or equal to
     */
    @Override
    public org.atlanmod.commons.assertions.predicates.FloatPredicate isGreaterOrEqualTo(float other) {
        if (!(value > other || thresholdCompare(value, other))) {
            check = false;
            message += String.format("%nExpecting value (%s) to greater or equal to %s (%s)", value, other, "");
        }


        return this;
    }

    /**
     * Assert that actual is greater or equal to other within the set tolerance; or no tolerance if tolerance has not been set
     *
     * @param other the float actual should be lesser or equal to
     */
    @Override
    public org.atlanmod.commons.assertions.predicates.FloatPredicate isLessOrEqualTo(float other) {
        if (!(value < other || thresholdCompare(value, other))) {
            check = false;
            message += String.format("%nExpecting value (%s) to less or equal to %s (%s)", value, other, "");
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
    public org.atlanmod.commons.assertions.predicates.FloatPredicate isIn(float bound1, float bound2) {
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
    public org.atlanmod.commons.assertions.predicates.FloatPredicate isNotIn(float bound1, float bound2) {
        if (((value >= bound1 && value <= bound2) || (value <= bound1 && value >= bound2))) {
            check = false;
            message += String.format("%nExpecting value (%s) not to be between %s and %s", value, bound1, bound2);
        }


        return this;
    }


    @Override
    public NumberPredicate isZero() {
        return null;
    }

    @Override
    public NumberPredicate isPositive() {
        return null;
    }

    @Override
    public NumberPredicate isNegative() {
        return null;
    }
}
