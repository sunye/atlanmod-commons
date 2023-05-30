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

import java.time.Duration;
import java.util.Date;

import static org.atlanmod.commons.assertions.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.*;

public class DateAssertionTest {

    @Test
    @DisplayName(
            "Should pass when the actual date is within the specified duration of the expected date")
    void isWithinDurationOfWhenActualDateIsWithinDuration() {
        Date expected = new Date();
        Date actual = new Date(expected.getTime() + 1000);
        Duration duration = Duration.ofSeconds(2);

        assertTrue(assertThat(actual).isWithinDurationOf(expected, duration).check());
    }

    @Test
    @DisplayName(
            "Should fail when the actual date is not within the specified duration of the expected date")
    void isWithinDurationOfWhenActualDateIsNotWithinDuration() {
        Date expected = new Date();
        Date actual = new Date(expected.getTime() + 10000);
        Duration duration = Duration.ofSeconds(5);

        DateAssertion dateAssertion = DateAssertion.dateAssertThat(actual);
        dateAssertion.isWithinDurationOf(expected, duration);

        assertFalse(dateAssertion.check());
    }

    @Test
    @DisplayName("Should pass when the date is between the lower and upper bounds")
    void isBetweenWhenDateIsBetweenBounds() {
        Date lowerBound = new Date(2021, 1, 1);
        Date upperBound = new Date(2021, 12, 31);
        Date date = new Date(2021, 6, 15);

        assertTrue(assertThat(date).isBetween(lowerBound, upperBound).check());
    }

    @Test
    @DisplayName("Should fail when the date is before the lower bound")
    void isBetweenWhenDateIsBeforeLowerBound() {
        Date lowerBound = new Date(2020, 1, 1);
        Date upperBound = new Date(2021, 1, 1);
        Date actual = new Date(2019, 1, 1);
        DateAssertion dateAssertion = new DateAssertion(actual);

        assertFalse(assertThat(actual).isBetween(lowerBound, upperBound).check());
    }

    @Test
    @DisplayName("Should fail when the date is after the upper bound")
    void isBetweenWhenDateIsAfterUpperBound() {
        Date lowerBound = new Date(2021, 1, 1);
        Date upperBound = new Date(2021, 12, 31);

        assertFalse(assertThat(new Date(2022, 1, 1)).isBetween(lowerBound, upperBound).check());
    }

    @Test
    @DisplayName("Should pass when the actual date is after the expected date")
    void isAfterWhenActualDateIsAfterExpectedDate() {
        Date actualDate = new Date();
        Date expectedDate = new Date(actualDate.getTime() - 1000);

        DateAssertion dateAssertion = DateAssertion.dateAssertThat(actualDate);
        dateAssertion.isAfter(expectedDate);

        assertTrue(dateAssertion.check(), dateAssertion.message());
    }

    @Test
    @DisplayName("Should fail when the actual date is equal to the expected date")
    void isAfterWhenActualDateIsEqualToExpectedDate() {
        Date actualDate = new Date();
        Date expectedDate = new Date(actualDate.getTime() - 1000);

        assertFalse(assertThat(expectedDate).isAfter(actualDate).check());
    }

    @Test
    @DisplayName("Should fail when the actual date is before the expected date")
    void isAfterWhenActualDateIsBeforeExpectedDate() {
        Date actualDate = new Date(2021, 1, 1);
        Date expectedDate = new Date(2022, 1, 1);
        DateAssertion dateAssertion = new DateAssertion(actualDate);

        assertFalse(dateAssertion.isAfter(expectedDate).check());
    }

    @Test
    @DisplayName("Should pass when the actual date is before the expected date")
    void isBeforeWhenActualDateIsBeforeExpectedDate() {
        Date actualDate = new Date(2021, 10, 1);
        Date expectedDate = new Date(2021, 11, 1);
        DateAssertion dateAssertion = new DateAssertion(actualDate);

        DateAssertionInterface result = dateAssertion.isBefore(expectedDate);

        assertTrue(result instanceof DateAssertion);
        assertTrue(dateAssertion.check());
    }

    @Test
    @DisplayName("Should fail when the actual date is after the expected date")
    void isBeforeWhenActualDateIsAfterExpectedDate() {
        Date now = new Date();
        Date tomorrow = new Date(now.getTime() + 86400000L);

        assertFalse(assertThat(tomorrow).isBefore(now).check());
    }

    @Test
    @DisplayName("Should pass when the actual date is equal to the expected date")
    void isEqualToWhenActualDateEqualsExpectedDate() {
        Date actualDate = new Date();
        Date expectedDate = new Date(actualDate.getTime());

        DateAssertion dateAssertion = new DateAssertion(actualDate);
        DateAssertionInterface result = dateAssertion.isEqualTo(expectedDate);

        assertTrue(result instanceof DateAssertion);
        assertTrue(dateAssertion.check());
    }

    @Test
    @DisplayName("Should fail when the actual date is not equal to the expected date")
    void isEqualToWhenActualDateNotEqualsExpectedDate() {
        Date actualDate = new Date(2021, 10, 1);
        Date expectedDate = new Date(2021, 10, 2);
        DateAssertion dateAssertion = new DateAssertion(actualDate);

        assertFalse(assertThat(actualDate).isEqualTo(expectedDate).check());
    }
}