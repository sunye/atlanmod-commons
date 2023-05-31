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
import java.time.ZoneId;
import java.util.Date;

public class DateAssertion extends AbstractAssertion implements DateAssertionInterface {

    /**
     * The actual date being asserted.
     */
    private final Date actual;

    /**
     * Constructs a new {@code DateAssertion} for the given actual date.
     *
     * @param actual the actual date being asserted
     */
    public DateAssertion(Date actual) {
        super(actual);
        this.actual = actual;
    }

    /**
     * Returns a new {@code DateAssertion} for the given actual date.
     *
     * @param actual the actual date being asserted
     * @return a new {@code DateAssertion} for the given actual date
     */
    public static DateAssertion dateAssertThat(Date actual) {
        new DateAssertion(actual);
        return (DateAssertion) assertion();
    }

    /**
     * Checks that the actual date is equal to the expected date.
     *
     * @param expected the expected date
     */
    @Override
    public DateAssertionInterface isEqualTo(Date expected) {
        if (!actual.equals(expected)) {
            check = false;
            message += String.format("\nExpecting date (%s) to be equal to (%s)", actual, expected);
        }
        return this;
    }

    /**
     * Checks that the actual date is not equal to the expected date.
     *
     * @param expected the expected date
     */
    @Override
    public DateAssertionInterface isNotEqualTo(Date expected) {
        if (actual.equals(expected)) {
            check = false;
            message += String.format("\nExpecting date (%s) to not be equal to (%s)", actual, expected);
        }
        return this;
    }

    /**
     * Checks that the actual date is strictly before the expected date.
     *
     * @param expected the expected date
     */
    @Override
    public DateAssertionInterface isBefore(Date expected) {
        if (!actual.before(expected)) {
            check = false;
            message += String.format("\nExpecting date (%s) to be before (%s)", actual, expected);
        }
        return this;
    }

    @Override
    public DateAssertionInterface isAfter(Date expected) {
        if (!actual.after(expected)) {
            check = false;
            message += String.format("\nExpecting date (%s) to be after (%s)", actual, expected);
        }
        return this;
    }

    @Override
    public DateAssertionInterface isBetween(Date lowerBound, Date upperBound) {
        if (actual.before(lowerBound) || actual.after(upperBound)) {
            check = false;
            message += String.format("\nExpecting date (%s) to be between (%s) and (%s)", actual, lowerBound, upperBound);
        }
        return this;
    }

    @Override
    public DateAssertionInterface isNotBetween(Date lowerBound, Date upperBound) {
        if (!actual.before(lowerBound) && !actual.after(upperBound)) {
            check = false;
            message += String.format("\nExpecting date (%s) to not be between (%s) and (%s)", actual, lowerBound, upperBound);
        }
        return this;
    }

    @Override
    public DateAssertionInterface isWithinDurationOf(Date expected, Duration duration) {
        if (actual.before(new Date(expected.getTime() - duration.toMillis())) || actual.after(new Date(expected.getTime() + duration.toMillis()))) {
            check = false;
            message += String.format("\nExpecting date (%s) to be within duration (%s) of (%s)", actual, duration, expected);
        }
        return this;
    }

    @Override
    public DateAssertionInterface isNotWithinDurationOf(Date expected, Duration duration) {
        if (!actual.before(new Date(expected.getTime() - duration.toMillis())) && !actual.after(new Date(expected.getTime() + duration.toMillis()))) {
            check = false;
            message += String.format("\nExpecting date (%s) to not be within duration (%s) of (%s)", actual, duration, expected);
        }
        return this;
    }

    /**
     * Asserts that the year of the Date object is the same as the year of the given Date object.
     *
     * @param other the Date object to compare with
     */
    @Override
    public DateAssertion isSameYearAs(Date other) {
        int year = this.actual.toInstant().atZone(ZoneId.systemDefault()).getYear();
        int otherYear = other.toInstant().atZone(ZoneId.systemDefault()).getYear();

        if (year != otherYear) {
            check = false;
            message += String.format("\nExpecting Date %s to have same year as %s but year is different", actual, other);
        }

        return this;
    }

    /**
     * Asserts that the month of the Date object is the same as the month of the given Date object.
     *
     * @param other the Date object to compare with
     */
    @Override
    public DateAssertion isSameMonthAs(Date other) {
        int monthValue = this.actual.toInstant().atZone(ZoneId.systemDefault()).getMonthValue();
        int otherMonthValue = other.toInstant().atZone(ZoneId.systemDefault()).getMonthValue();

        if (monthValue != otherMonthValue) {
            check = false;
            message += String.format("\nExpecting Date %s to have same month as %s but month is different", actual, other);
        }

        return this;
    }

    /**
     * Asserts that the day of the Date object is the same as the day of the given Date object.
     *
     * @param other the Date object to compare with
     */
    @Override
    public DateAssertion isSameDayAs(Date other) {
        int dayOfMonthValue = this.actual.toInstant().atZone(ZoneId.systemDefault()).getDayOfMonth();
        int otherdayOfMonthValue = other.toInstant().atZone(ZoneId.systemDefault()).getDayOfMonth();

        if (dayOfMonthValue != otherdayOfMonthValue) {
            check = false;
            message += String.format("\nExpecting Date %s to have same day as %s but day is different", actual, other);
        }

        return this;
    }

    /**
     * Asserts that the hour of the Date object is the same as the hour of the given Date object.
     *
     * @param other the Date object to compare with
     */
    @Override
    public DateAssertion isSameHourAs(Date other) {
        int hour = this.actual.toInstant().atZone(ZoneId.systemDefault()).getHour();
        int otherHour = other.toInstant().atZone(ZoneId.systemDefault()).getHour();

        if (hour != otherHour) {
            check = false;
            message += String.format("\nExpecting Date %s to have same hour as %s but hour is different", actual, other);
        }

        return this;
    }

    /**
     * Asserts that the year of the Date object is equal to the given year.
     *
     * @param year the year to compare with
     */
    @Override
    public DateAssertion hasYear(Year year) {
        Year currentYear = Year.of(this.actual.toInstant().atZone(ZoneId.systemDefault()).getYear());

        if (!(currentYear == year)) {
            check = false;
            message += String.format("\nExpecting year to be %s but it was %s", year, currentYear);
        }
        return this;
    }

    /**
     * Asserts that the month of the Date object is equal to the given month.
     *
     * @param month the month to compare with
     */
    @Override
    public DateAssertion hasMonth(Month month) {
        Month currentMonth = Month.of(this.actual.toInstant().atZone(ZoneId.systemDefault()).getMonthValue());

        if (currentMonth != month) {
            check = false;
            message += String.format("\nExpecting month to be %s but it was %s", month, currentMonth);
        }
        return this;
    }

    /**
     * Asserts that the day of the Date object is equal to the given day of the month.
     *
     * @param day the day of the month to compare with
     * @throws IllegalArgumentException if the day parameter is not within the valid range
     */
    @Override
    public DateAssertion hasDay(int day) {
        if (day < 1 || day > 31) {
            throw new IllegalArgumentException("Invalid day value. Day must be between 1 and 31.");
        }

        int currentDay = this.actual.toInstant().atZone(ZoneId.systemDefault()).toLocalDate().getDayOfMonth();

        if (currentDay != day) {
            check = false;
            message += String.format("\nExpecting day to be %s but it was %s", day, currentDay);
        }
        return this;
    }


    /**
     * Asserts that the hour of the Date object is equal to the given hour.
     *
     * @param hour the hour to compare with (valid range: 0 to 23)
     * @throws IllegalArgumentException if the hour parameter is not within the valid range
     */
    @Override
    public DateAssertion hasHour(int hour) {
        if (hour < 0 || hour > 23) {
            throw new IllegalArgumentException("Invalid hour value. Hour must be between 0 and 23.");
        }

        int currentHour = this.actual.toInstant().atZone(ZoneId.systemDefault()).getHour();

        if (currentHour != hour) {
            check = false;
            message += String.format("\nExpecting hour to be %s but it was %s", hour, currentHour);
        }
        return this;
    }


    /**
     * Asserts that the minute of the Date object is equal to the given minute.
     *
     * @param minute the minute to compare with (valid range: 0 to 59)
     * @throws IllegalArgumentException if the minute parameter is not within the valid range
     */
    @Override
    public DateAssertion hasMinute(int minute) {
        if (minute < 0 || minute > 59) {
            throw new IllegalArgumentException("Invalid minute value. Minute must be between 0 and 59.");
        }

        int currentMinute = this.actual.toInstant().atZone(ZoneId.systemDefault()).getMinute();

        if (currentMinute != minute) {
            check = false;
            message += String.format("\nExpecting minute to be %s but it was %s", minute, currentMinute);
        }
        return this;
    }


    /**
     * Asserts that the Date object has the given timestamp.
     *
     * @param timestamp the timestamp to compare with
     */
    @Override
    public DateAssertion hasTime(long timestamp) {
        Date expected = new Date(timestamp);

        if (!actual.equals(expected)) {
            check = false;
            message += String.format("Expected date to have time %d, but was %d", timestamp, actual.getTime());
        }

        return this;
    }


}