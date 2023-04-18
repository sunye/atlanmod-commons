/*
 * Copyright (c) 2023 Atlanmod.
 *
 * All rights reserved. This program and the accompanying materials are made
 * available under the terms of the Eclipse Public License v2.0 which accompanies
 * this distribution, and is available at https://www.eclipse.org/legal/epl-2.0/
 */
package org.atlanmod.commons.collect;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.stream.IntStream;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

@DisplayName("IntRange")
class IntRangeTest {

    @Test
    @DisplayName("Test open range")
    void testOpenRange() {
        IntRange openRange = IntRange.open(3, 8);

        assertFalse(openRange.contains(3), "Open range should not contain the lower bound");
        assertFalse(openRange.contains(8), "Open range should not contain the upper bound");

        IntStream.range(4, 8).forEach(value ->
                assertTrue(openRange.contains(value), "Open range should contain value " + value)
        );
    }

    @Test
    @DisplayName("Test closed range")
    void testClosedRange() {
        IntRange closedRange = IntRange.closed(3, 8);

        assertTrue(closedRange.contains(3), "Closed range should contain the lower bound");
        assertTrue(closedRange.contains(8), "Closed range should contain the upper bound");

        IntStream.range(4, 8).forEach(value ->
                assertTrue(closedRange.contains(value), "Closed range should contain value " + value)
        );
    }

    @Test
    @DisplayName("Test openClosed range")
    void testOpenClosedRange() {
        IntRange openClosedRange = IntRange.openClosed(3, 8);

        assertFalse(openClosedRange.contains(3), "OpenClosed range should not contain the lower bound");
        assertTrue(openClosedRange.contains(8), "OpenClosed range should contain the upper bound");

        IntStream.range(4, 8).forEach(value ->
                assertTrue(openClosedRange.contains(value), "OpenClosed range should contain value " + value)
        );
    }

    @Test
    @DisplayName("Test closedOpen range")
    void testClosedOpenRange() {
        IntRange closedOpenRange = IntRange.closedOpen(3, 8);

        assertTrue(closedOpenRange.contains(3), "ClosedOpen range should contain the lower bound");
        assertFalse(closedOpenRange.contains(8), "ClosedOpen range should not contain the upper bound");

        IntStream.range(4, 8).forEach(value ->
                assertTrue(closedOpenRange.contains(value), "ClosedOpen range should contain value " + value)
        );
    }

    @Test
    @DisplayName("Test singleton range")
    void testSingletonRange() {
        IntRange singletonRange = IntRange.singleton(5);

        assertFalse(singletonRange.contains(4), "Singleton range should not contain value 4");
        assertTrue(singletonRange.contains(5), "Singleton range should contain value 5");
        assertFalse(singletonRange.contains(6), "Singleton range should not contain value 6");
    }

    @Test
    @DisplayName("Test atLeast range")
    void testAtLeastRange() {
        IntRange atLeastRange = IntRange.atLeast(5);

        assertFalse(atLeastRange.contains(4), "AtLeast range should not contain value 4");
        assertTrue(atLeastRange.contains(5), "AtLeast range should contain value 5");
        assertTrue(atLeastRange.contains(6), "AtLeast range should contain value 6");
    }

    @Test
    @DisplayName("Test atMost range")
    void testAtMostRange() {
        IntRange atMostRange = IntRange.atMost(5);

        assertTrue(atMostRange.contains(4), "AtMost range should contain value 4");
        assertTrue(atMostRange.contains(5), "AtMost range should contain value 5");
        assertFalse(atMostRange.contains(6), "AtMost range should not contain value 6");
    }

    @Test
    @DisplayName("Test greaterThan range")
    void testGreaterThanRange() {
        IntRange greaterThanRange = IntRange.greaterThan(5);

        assertFalse(greaterThanRange.contains(5), "GreaterThan range should not contain value 5");
        assertTrue(greaterThanRange.contains(6), "GreaterThan range should contain value 6");
    }

    @Test
    @DisplayName("Test lessThan range")
    void testLessThanRange() {
        IntRange lessThanRange = IntRange.lessThan(5);

        assertTrue(lessThanRange.contains(4), "LessThan range should contain value 4");
        assertFalse(lessThanRange.contains(5), "LessThan range should not contain value 5");
    }

    @Test
    @DisplayName("Test all range")
    void testAllRange() {
        IntRange allRange = IntRange.all();

        assertTrue(allRange.contains(Integer.MIN_VALUE), "All range should contain Integer.MIN_VALUE");
        assertTrue(allRange.contains(0), "All range should contain value 0");
        assertTrue(allRange.contains(Integer.MAX_VALUE), "All range should contain Integer.MAX_VALUE");
    }

    @Test
    @DisplayName("Test empty range")
    void testEmptyRange() {
        IntRange emptyRange = IntRange.empty();

        assertFalse(emptyRange.contains(Integer.MIN_VALUE), "Empty range should not contain Integer.MIN_VALUE");
        assertFalse(emptyRange.contains(0), "Empty range should not contain value 0");
        assertFalse(emptyRange.contains(Integer.MAX_VALUE), "Empty range should not contain Integer.MAX_VALUE");
    }
}