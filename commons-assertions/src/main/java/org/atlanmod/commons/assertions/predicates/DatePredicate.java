/*
 * Copyright (c) 2017-23 Atlanmod.
 *
 * All rights reserved. This program and the accompanying materials are made
 * available under the terms of the Eclipse Public License v2.0 which accompanies
 * this distribution, and is available at https://www.eclipse.org/legal/epl-2.0/
 */

package org.atlanmod.commons.assertions.predicates;

import java.time.Duration;
import java.time.Month;
import java.time.Year;
import java.util.Date;

public interface DatePredicate extends ObjectPredicate {

    /**
     * Asserts that the actual date is equal to the expected date.
     *
     * @param expected the expected date
     */
    DatePredicate isEqualTo(Date expected);

    /**
     * Asserts that the actual date is not equal to the expected date.
     *
     * @param expected the expected date
     */
    DatePredicate isNotEqualTo(Date expected);

    /**
     * Asserts that the actual date is before the expected date.
     *
     * @param expected the expected date
     */
    DatePredicate isBefore(Date expected);

    /**
     * Asserts that the actual date is after the expected date.
     *
     * @param expected the expected date
     */
    DatePredicate isAfter(Date expected);

    /**
     * Asserts that the actual date is within the specified range.
     *
     * @param lowerBound the lower bound of the range
     * @param upperBound the upper bound of the range
     */
    DatePredicate isBetween(Date lowerBound, Date upperBound);

    /**
     * Asserts that the actual date is not within the specified range.
     *
     * @param lowerBound the lower bound of the range
     * @param upperBound the upper bound of the range
     */
    DatePredicate isNotBetween(Date lowerBound, Date upperBound);

    /**
     * Asserts that the actual date is within the specified duration of the expected date.
     *
     * @param expected the expected date
     * @param duration the duration within which the actual date should be
     */
    DatePredicate isWithinDurationOf(Date expected, Duration duration);

    /**
     * Asserts that the actual date is not within the specified duration of the expected date.
     *
     * @param expected the expected date
     * @param duration the duration within which the actual date should not be
     */
    DatePredicate isNotWithinDurationOf(Date expected, Duration duration);

    /**
     * Asserts that the date is in the same year as the specified date.
     *
     * @param other the date to compare with
     */
    org.atlanmod.commons.assertions.DatePredicate isSameYearAs(Date other);

    /**
     * Asserts that the date is in the same month and year as the specified date.
     *
     * @param other the date to compare with
     */
    org.atlanmod.commons.assertions.DatePredicate isSameMonthAs(Date other);

    /**
     * Asserts that the date is on the same day, month, and year as the specified date.
     *
     * @param other the date to compare with
     */
    org.atlanmod.commons.assertions.DatePredicate isSameDayAs(Date other);


    /**
     * Asserts that the date is at the same hour, day, month, and year as the specified date.
     *
     * @param other the date to compare with
     */
    org.atlanmod.commons.assertions.DatePredicate isSameHourAs(Date other);

    /**
     * Asserts that the date has the specified year.
     *
     * @param year the expected year
     */
    org.atlanmod.commons.assertions.DatePredicate hasYear(Year year);

    /**
     * Asserts that the date has the specified month.
     *
     * @param month the expected month
     */
    org.atlanmod.commons.assertions.DatePredicate hasMonth(Month month);

    /**
     * Asserts that the date has the specified day.
     *
     * @param day the expected day
     */
    org.atlanmod.commons.assertions.DatePredicate hasDay(int day);

    /**
     * Asserts that the date has the specified hour.
     *
     * @param hour the expected hour
     */
    org.atlanmod.commons.assertions.DatePredicate hasHour(int hour);

    /**
     * Asserts that the date has the specified minute.
     *
     * @param minute the expected minute
     */
    org.atlanmod.commons.assertions.DatePredicate hasMinute(int minute);

    //... we can add more precise conditions

    /**
     * Asserts that the date has the specified timestamp.
     *
     * @param timestamp the expected timestamp
     * @return the implementing class
     */
    org.atlanmod.commons.assertions.DatePredicate hasTime(long timestamp);
}
