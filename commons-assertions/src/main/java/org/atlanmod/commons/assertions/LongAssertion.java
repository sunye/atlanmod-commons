package org.atlanmod.commons.assertions;

public class LongAssertion extends Assertion implements LongAssertionInterface {


    private long value;

    private LongAssertion(long actual) {
        super();
        value = actual;
    }


    public static LongAssertion longAssertThat(long actual) {
        new LongAssertion(actual);
        return (LongAssertion) assertion();
    }

    /**
     * Assert that actual is equal to expected
     *
     * @param expected the long actual should be equal to
     */
    @Override
    public LongAssertionInterface isEqualTo(long expected) {
        if (value != expected) {
            check = false;
            message += String.format(PATTERN, value, expected, "");
        }
        return this;
    }

    /**
     * Assert that actual is not equal to expected
     *
     * @param expected the long actual should not be equal to
     */
    @Override
    public LongAssertionInterface isNotEqualTo(long expected) {
        if (value == expected) {
            check = false;
            message += String.format("\nExpecting value (%s) not to be %s (%s)", value, expected, "");
        }

        return this;
    }

    /**
     * Assert that actual is strictly greater than other
     *
     * @param other the long actual should be strictly greater than
     */
    @Override
    public LongAssertionInterface isGreaterThan(long other) {
        if (!(value > other)) {
            check = false;
            message += String.format("\nExpecting value (%s) to be strictly greater than %s (%s)", value, other, "");
        }
        return this;
    }

    /**
     * Assert that actual is strictly less than other
     *
     * @param other the long actual should be strictly lesser than
     */
    @Override
    public LongAssertionInterface isLessThan(long other) {
        if (!(value < other)) {
            check = false;
            message += String.format("\nExpecting value (%s) to be strictly less than %s (%s)", value, other, "");
        }
        return this;
    }

    /**
     * Assert that actual is greater or equal to other
     *
     * @param other the long actual should be greater or equal to
     */
    @Override
    public LongAssertionInterface isGreaterOrEqualThan(long other) {
        if (!(value >= other)) {
            check = false;
            message += String.format("\nExpecting value (%s) to be greater or equal to %s (%s)", value, other, "");
        }
        return this;
    }

    /**
     * Assert that actual is less or equal to other
     *
     * @param other the long actual should be lesser or equal to
     */
    @Override
    public LongAssertionInterface isLessOrEqualThan(long other) {
        if (!(value <= other)) {
            check = false;
            message += String.format("\nExpecting value (%s) to be less or equal to %s (%s)", value, other, "");
        }
        return this;
    }

    /**
     * Assert that actual is in a range
     *
     * @param lowerBound lower bound of the range
     * @param upperBound upper bound of the range
     */
    @Override
    public LongAssertionInterface isIn(long lowerBound, long upperBound) {
        if (!(value >= lowerBound && value <= upperBound)) {
            check = false;
            message += String.format("\nExpecting value (%s) to be between %s and %s", value, lowerBound, upperBound);
        }
        return this;
    }

    /**
     * Assert that actual is not in a range
     *
     * @param lowerBound lower bound of the range
     * @param upperBound upper bound of the range
     */
    @Override
    public LongAssertionInterface isNotIn(long lowerBound, long upperBound) {
        if ((value >= lowerBound && value <= upperBound)) {
            check = false;
            message += String.format("\nExpecting value (%s) to not be between %s and %s", value, lowerBound, upperBound);
        }

        return this;
    }
}
