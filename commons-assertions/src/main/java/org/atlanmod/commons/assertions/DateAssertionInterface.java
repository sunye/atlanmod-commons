package org.atlanmod.commons.assertions;

import java.time.Duration;
import java.util.Date;

public interface DateAssertionInterface extends AssertionInterface {

    /**
     * Asserts that the actual date is equal to the expected date.
     *
     * @param expected the expected date
     * @return this DateAssertion object
     */
    DateAssertionInterface isEqualTo(Date expected);

    /**
     * Asserts that the actual date is not equal to the expected date.
     *
     * @param expected the expected date
     * @return this DateAssertion object
     */
    DateAssertionInterface isNotEqualTo(Date expected);

    /**
     * Asserts that the actual date is before the expected date.
     *
     * @param expected the expected date
     * @return this DateAssertion object
     */
    DateAssertionInterface isBefore(Date expected);

    /**
     * Asserts that the actual date is after the expected date.
     *
     * @param expected the expected date
     * @return this DateAssertion object
     */
    DateAssertionInterface isAfter(Date expected);

    /**
     * Asserts that the actual date is within the specified range.
     *
     * @param lowerBound the lower bound of the range
     * @param upperBound the upper bound of the range
     * @return this DateAssertion object
     */
    DateAssertionInterface isBetween(Date lowerBound, Date upperBound);

    /**
     * Asserts that the actual date is not within the specified range.
     *
     * @param lowerBound the lower bound of the range
     * @param upperBound the upper bound of the range
     * @return this DateAssertion object
     */
    DateAssertionInterface isNotBetween(Date lowerBound, Date upperBound);

    /**
     * Asserts that the actual date is within the specified duration of the expected date.
     *
     * @param expected the expected date
     * @param duration the duration within which the actual date should be
     * @return this DateAssertion object
     */
    DateAssertionInterface isWithinDurationOf(Date expected, Duration duration);

    /**
     * Asserts that the actual date is not within the specified duration of the expected date.
     *
     * @param expected the expected date
     * @param duration the duration within which the actual date should not be
     * @return this DateAssertion object
     */
    DateAssertionInterface isNotWithinDurationOf(Date expected, Duration duration);
}
