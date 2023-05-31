/*
 * Copyright (c) 2017-23 Atlanmod.
 *
 * All rights reserved. This program and the accompanying materials are made
 * available under the terms of the Eclipse Public License v2.0 which accompanies
 * this distribution, and is available at https://www.eclipse.org/legal/epl-2.0/
 */

package org.atlanmod.commons.assertions;

import java.time.Duration;
import java.time.Month;
import java.time.Year;
import java.util.Date;

public interface DateAssertionInterface extends ObjectAssertionInterface {

    /**
     * Asserts that the actual date is equal to the expected date.
     *
     * @param expected the expected date
     */
    DateAssertionInterface isEqualTo(Date expected);

    /**
     * Asserts that the actual date is not equal to the expected date.
     *
     * @param expected the expected date
     */
    DateAssertionInterface isNotEqualTo(Date expected);

    /**
     * Asserts that the actual date is before the expected date.
     *
     * @param expected the expected date
     */
    DateAssertionInterface isBefore(Date expected);

    /**
     * Asserts that the actual date is after the expected date.
     *
     * @param expected the expected date
     */
    DateAssertionInterface isAfter(Date expected);

    /**
     * Asserts that the actual date is within the specified range.
     *
     * @param lowerBound the lower bound of the range
     * @param upperBound the upper bound of the range
     */
    DateAssertionInterface isBetween(Date lowerBound, Date upperBound);

    /**
     * Asserts that the actual date is not within the specified range.
     *
     * @param lowerBound the lower bound of the range
     * @param upperBound the upper bound of the range
     */
    DateAssertionInterface isNotBetween(Date lowerBound, Date upperBound);

    /**
     * Asserts that the actual date is within the specified duration of the expected date.
     *
     * @param expected the expected date
     * @param duration the duration within which the actual date should be
     */
    DateAssertionInterface isWithinDurationOf(Date expected, Duration duration);

    /**
     * Asserts that the actual date is not within the specified duration of the expected date.
     *
     * @param expected the expected date
     * @param duration the duration within which the actual date should not be
     */
    DateAssertionInterface isNotWithinDurationOf(Date expected, Duration duration);

    /**
     * Asserts that the date is in the same year as the specified date.
     *
     * @param other the date to compare with
     */
    DateAssertion isSameYearAs(Date other);

    /**
     * Asserts that the date is in the same month and year as the specified date.
     *
     * @param other the date to compare with
     */
    DateAssertion isSameMonthAs(Date other);

    /**
     * Asserts that the date is on the same day, month, and year as the specified date.
     *
     * @param other the date to compare with
     */
    DateAssertion isSameDayAs(Date other);


    /**
     * Asserts that the date is at the same hour, day, month, and year as the specified date.
     *
     * @param other the date to compare with
     */
    DateAssertion isSameHourAs(Date other);

    /**
     * Asserts that the date has the specified year.
     *
     * @param year the expected year
     */
    DateAssertion hasYear(Year year);

    /**
     * Asserts that the date has the specified month.
     *
     * @param month the expected month
     */
    DateAssertion hasMonth(Month month);

    /**
     * Asserts that the date has the specified day.
     *
     * @param day the expected day
     */
    DateAssertion hasDay(int day);

    /**
     * Asserts that the date has the specified hour.
     *
     * @param hour the expected hour
     */
    DateAssertion hasHour(int hour);

    /**
     * Asserts that the date has the specified minute.
     *
     * @param minute the expected minute
     */
    DateAssertion hasMinute(int minute);

    //... we can add more precise conditions

    /**
     * Asserts that the date has the specified timestamp.
     *
     * @param timestamp the expected timestamp
     * @return the implementing class
     */
    DateAssertion hasTime(long timestamp);
}
