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

class ComparableAssertionTest {

    @Test
    @DisplayName("Should pass when the value is within the given range")
    void isInWhenValueIsWithinRange() {
        ComparableAssertion assertion =
                ComparableAssertion.comparableAssertThat(5);
        assertion.isIn(1, 10);
        assertTrue(assertion.check);
    }

    @Test
    @DisplayName("Should fail when the value is outside the given range")
    void isInWhenValueIsOutsideRange() {
        ComparableAssertion assertion =
                ComparableAssertion.comparableAssertThat(5);
        assertion.isIn(1, 3);

        assertFalse(assertion.check());
        assertTrue(assertion.message.contains("\nExpecting value (5) to be between 1 and 3"));
    }

    @Test
    @DisplayName("Should pass when the actual value is greater than the other value")
    void isGreaterThanWhenActualValueIsGreater() {
        ComparableAssertion assertion;
        assertion = ComparableAssertion.comparableAssertThat(5);
        assertion.isGreaterThan(3);
        assertTrue(assertion.check);
    }

    @Test
    @DisplayName("Should fail when the actual value is less than the other value")
    void isGreaterThanWhenActualValueIsLess() {
        ComparableAssertion assertion = new ComparableAssertion<>(5);
        assertion.isGreaterThan(10);
        assertFalse(assertion.check);
        assertTrue(assertion.message.contains("\nExpecting value (5) to be strictly greater than 10 ()"));
    }

    @Test
    @DisplayName("Should fail when the actual value is equal to the other value")
    void isGreaterThanWhenActualValueIsEqual() {
        Integer actualValue = 5;
        Integer otherValue = 5;
        ComparableAssertion assertion =
                ComparableAssertion.comparableAssertThat(actualValue);

        assertion.isGreaterThan(otherValue);

        assertFalse(assertion.check);
        assertTrue(assertion.message.contains(String.format(
                "%nExpecting value (%s) to be strictly greater than %s (%s)",
                actualValue, otherValue, "")
        ))
        ;
    }
}