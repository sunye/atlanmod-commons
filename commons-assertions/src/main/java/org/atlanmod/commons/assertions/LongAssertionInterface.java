package org.atlanmod.commons.assertions;

public interface LongAssertionInterface extends AssertionInterface {

    static LongAssertionInterface longAssertThat(long actual) {
        return null;
    }

    /**
     * Assert that actual is equal to expected
     *
     * @param expected the long actual should be equal to
     */
    LongAssertionInterface isEqualTo(long expected);

    /**
     * Assert that actual is not equal to expected
     *
     * @param expected the long actual should not be equal to
     */
    LongAssertionInterface isNotEqualTo(long expected);

    /**
     * Assert that actual is strictly greater than other
     *
     * @param other the long actual should be strictly greater than
     */
    LongAssertionInterface isGreaterThan(long other);

    /**
     * Assert that actual is strictly less than other
     *
     * @param other the long actual should be strictly lesser then
     */
    LongAssertionInterface isLessThan(long other);

    /**
     * Assert that actual is greater or equal to other
     *
     * @param other the long actual should be greater or equal to
     */
    LongAssertionInterface isGreaterOrEqualThan(long other);

    /**
     * Assert that actual is less or equal to other
     *
     * @param other the long actual should be lesser or equal to
     */
    LongAssertionInterface isLessOrEqualThan(long other);

    /**
     * Assert that actual is in a range
     *
     * @param lowerBound lower bound of the range
     * @param upperBound upper bound of the range
     */
    LongAssertionInterface isIn(long lowerBound, long upperBound);

    /**
     * Assert that actual is not in a range
     *
     * @param lowerBound lower bound of the range
     * @param upperBound upper bound of the range
     */
    LongAssertionInterface isNotIn(long lowerBound, long upperBound);
}
