package org.atlanmod.commons.assertions;

import java.time.Duration;
import java.util.Date;

public class DateAssertion extends Assertion implements DateAssertionInterface {

    private Date actual;

    public DateAssertion(Date actual) {
        super();
        this.actual = actual;
    }

    public static DateAssertion dateAssertThat(Date actual) {
        new DateAssertion(actual);
        return (DateAssertion) assertion();
    }

    @Override
    public DateAssertionInterface isEqualTo(Date expected) {
        if (!actual.equals(expected)) {
            check = false;
            message += String.format("\nExpecting date (%s) to be equal to (%s)", actual, expected);
        }
        return this;
    }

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

}