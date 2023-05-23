/*
 * Copyright (c) 2017-23 Atlanmod.
 *
 * All rights reserved. This program and the accompanying materials are made
 * available under the terms of the Eclipse Public License v2.0 which accompanies
 * this distribution, and is available at https://www.eclipse.org/legal/epl-2.0/
 */

package org.atlanmod.commons.assertions;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class DoubleAssertionTest {

    @Test
    @DisplayName("Should pass when the value is zero within the tolerance")
    void isZeroWhenValueIsZeroWithinTolerance() {
        DoubleAssertion doubleAssertion = DoubleAssertion.doubleAssertThat(0.0);
        doubleAssertion.usingToleranceOf(0.1).isZero();
        assertTrue(doubleAssertion.check());
    }

    @Test
    @DisplayName("Should fail when the value is not zero within the tolerance")
    void isZeroWhenValueIsNotZeroWithinTolerance() {
        DoubleAssertion doubleAssertion = DoubleAssertion.doubleAssertThat(0.0001);
        doubleAssertion.usingToleranceOf(0.00001).isZero();
        assertFalse(doubleAssertion.check());
    }

    @Test
    @DisplayName("Should fail when the value is not NaN")
    void isNaNWhenValueIsNotNaN() {
        DoubleAssertion doubleAssertion = DoubleAssertion.doubleAssertThat(10.0);
        doubleAssertion.isNaN();
        assertFalse(doubleAssertion.check());
    }

    @Test
    @DisplayName("Should pass when the value is NaN")
    void isNaNWhenValueIsNaN() {
        DoubleAssertion doubleAssertion = DoubleAssertion.doubleAssertThat(Double.NaN);
        doubleAssertion.isNaN();
        assertTrue(doubleAssertion.check());
    }

    @Test
    @DisplayName("Should pass when the bounds are reversed")
    void isInWhenBoundsAreReversed() {
        DoubleAssertion doubleAssertion = DoubleAssertion.doubleAssertThat(5.0);
        doubleAssertion.isIn(10.0, 5.0);
        assertTrue(doubleAssertion.check());
    }

    @Test
    @DisplayName("Should pass when the value is equal to one of the bounds")
    void isInWhenValueIsEqualToBound() {
        DoubleAssertion doubleAssertion = DoubleAssertion.doubleAssertThat(5.0);
        doubleAssertion.isIn(5.0, 10.0);
        assertTrue(doubleAssertion.check());
    }

    @Test
    @DisplayName("Should pass when the value is within the given bounds")
    void isInWhenValueIsWithinBounds() {
        DoubleAssertion doubleAssertion = DoubleAssertion.doubleAssertThat(5.0);
        doubleAssertion.isIn(4.0, 6.0);
        assertTrue(doubleAssertion.check());
    }

    @Test
    @DisplayName("Should fail when the value is outside the given bounds")
    void isInWhenValueIsOutsideBounds() {
        DoubleAssertion doubleAssertion = DoubleAssertion.doubleAssertThat(5.0);
        doubleAssertion.isIn(1.0, 3.0);
        assertFalse(doubleAssertion.check());
        assertTrue(
                doubleAssertion
                        .message()
                        .contains("Expecting value (5.0) to be between 1.0 and 3.0"));
    }

    @Test
    @DisplayName("Should pass when the actual value is not equal to the expected value")
    void isNotEqualToWhenActualValueIsNotEqualToExpectedValue() {
        DoubleAssertion doubleAssertion = DoubleAssertion.doubleAssertThat(5.0);
        doubleAssertion.isNotEqualTo(6.0);
        assertTrue(doubleAssertion.check());
    }

    @Test
    @DisplayName("Should fail when the actual value is equal to the expected value")
    void isNotEqualToWhenActualValueIsEqualToExpectedValue() {
        double actual = 5.0;
        double expected = 5.0;
        DoubleAssertion doubleAssertion = DoubleAssertion.doubleAssertThat(actual);
        doubleAssertion.isNotEqualTo(expected);
        assertFalse(doubleAssertion.check());
    }

    @Test
    @DisplayName(
            "Should pass when the actual value is not equal to the expected value within the given tolerance")
    void isNotEqualToWhenActualValueIsNotEqualToExpectedValueWithinTolerance() {
        DoubleAssertion doubleAssertion = DoubleAssertion.doubleAssertThat(10.0);
        doubleAssertion.usingToleranceOf(0.1);
        doubleAssertion.isNotEqualTo(9.8);
        assertTrue(doubleAssertion.check());
    }

    @Test
    @DisplayName(
            "Should fail when the actual value is equal to the expected value within the given tolerance")
    void isNotEqualToWhenActualValueIsEqualToExpectedValueWithinTolerance() {
        DoubleAssertion doubleAssertion = DoubleAssertion.doubleAssertThat(10.0);
        doubleAssertion.usingToleranceOf(0.1);
        doubleAssertion.isNotEqualTo(10.05);
        assertFalse(doubleAssertion.check());
        assertTrue(doubleAssertion.message().contains("within tolerance : 0.1"));
    }

    @Test
    @DisplayName(
            "Should return true when the actual value is equal to the expected value within the given tolerance")
    void isEqualToWhenActualEqualsExpectedWithTolerance() {
        DoubleAssertion doubleAssertion = DoubleAssertion.doubleAssertThat(10.0);
        doubleAssertion.usingToleranceOf(0.1);
        doubleAssertion.isEqualTo(10.05);
        assertTrue(doubleAssertion.check());
    }

    @Test
    @DisplayName(
            "Should return false when the actual value is not equal to the expected value without tolerance")
    void isEqualToWhenActualNotEqualsExpectedWithoutTolerance() {
        DoubleAssertion doubleAssertion = DoubleAssertion.doubleAssertThat(2.0);
        doubleAssertion.isEqualTo(3.0);
        assertFalse(doubleAssertion.check());
    }

    @Test
    @DisplayName(
            "Should return true when the actual value is equal to the expected value without tolerance")
    void isEqualToWhenActualEqualsExpectedWithoutTolerance() {
        DoubleAssertion doubleAssertion = DoubleAssertion.doubleAssertThat(5.0);
        assertTrue(doubleAssertion.isEqualTo(5.0).check());
    }

    @Test
    @DisplayName(
            "Should return false when the actual value is not equal to the expected value and outside the given tolerance")
    void isEqualToWhenActualNotEqualsExpectedOutsideTolerance() {
        double actual = 10.0;
        double expected = 5.0;
        double tolerance = 0.5;

        assertFalse(DoubleAssertion.doubleAssertThat(actual).usingToleranceOf(tolerance).isEqualTo(expected).check());
    }

    @Test
    @DisplayName(
            "Should return the same instance of DoubleAssertion when usingToleranceOf is called")
    void usingToleranceOfReturnsSameInstance() {
        DoubleAssertion doubleAssertion = DoubleAssertion.doubleAssertThat(10.0);
        DoubleAssertionInterface doubleAssertionInterface = doubleAssertion.usingToleranceOf(0.1);
        assertSame(doubleAssertion, doubleAssertionInterface);
    }

    @Test
    @DisplayName("Should set the tolerance value when usingToleranceOf is called")
    void usingToleranceOfSetsToleranceValue() {
        DoubleAssertion doubleAssertion = DoubleAssertion.doubleAssertThat(10.0);
        doubleAssertion.usingToleranceOf(0.1);
        double tolerance = doubleAssertion.getTolerance();
        assertEquals(0.1, tolerance);
        doubleAssertion.usingToleranceOf(0.2);
        tolerance = doubleAssertion.getTolerance();
        assertEquals(0.2, tolerance);
        doubleAssertion.usingToleranceOf(0.0);
        tolerance = doubleAssertion.getTolerance();
        assertEquals(0.0, tolerance);
    }
}