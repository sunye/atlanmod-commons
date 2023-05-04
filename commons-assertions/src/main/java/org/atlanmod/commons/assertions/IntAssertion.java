package org.atlanmod.commons.assertions;

public class IntAssertion extends Assertion implements IntAssertionInterface {

    private int value;

    IntAssertion(int actual) {
        super();
        value = actual;
    }


    public static IntAssertion intAssertThat(int actual) {
        new IntAssertion(actual);
        return (IntAssertion) Assertion.assertion();
    }

    /**
     * Assert that actual is equal to expected
     *
     * @param expected the int actual should be equal to
     */
    @Override
    public IntAssertionInterface isEqualTo(int expected) {
        if (value != expected) {
            check = false;
            message += String.format(PATTERN, value, expected, "");
        }
        return this;
    }

    /**
     * Assert that actual is not equal to expected
     *
     * @param expected the int equal should not be equal to
     */
    @Override
    public IntAssertionInterface isNotEqualTo(int expected) {
        if (value == expected) {
            check = false;
            message += String.format("\nExpecting value (%s) not to be %s (%s)", value, expected, "");
        }

        return this;
    }

    /**
     * Assert that actual is strictly greater than other
     *
     * @param other the int actual should be strictly greater than
     */
    @Override
    public IntAssertionInterface isGreaterThan(int other) {
        if (!(value > other)) {
            check = false;
            message += String.format("\nExpecting value (%s) to be strictly greater than %s (%s)", value, other, "");
        }
        return this;
    }

    /**
     * Assert that actual is strictly less than other
     *
     * @param other the int actual should be strictly lesser than
     */
    @Override
    public IntAssertionInterface isLessThan(int other) {
        if (!(value < other)) {
            check = false;
            message += String.format("\nExpecting value (%s) to be strictly less than %s (%s)", value, other, "");
        }
        return this;
    }

    /**
     * Assert that actual is greater or equal to other
     *
     * @param other the int actual should be greater or equal to
     */
    @Override
    public IntAssertionInterface isGreaterOrEqualTo(int other) {
        if (!(value >= other)) {
            check = false;
            message += String.format("\nExpecting value (%s) to be greater or equal to %s (%s)", value, other, "");
        }
        return this;
    }

    /**
     * Assert that actual is less or equal to other
     *
     * @param other the int actual should be lesser or equal to
     */
    @Override
    public IntAssertionInterface isLessOrEqualTo(int other) {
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
    public IntAssertionInterface isIn(int lowerBound, int upperBound) {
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
    public IntAssertionInterface isNotIn(int lowerBound, int upperBound) {
        if ((value >= lowerBound && value <= upperBound)) {
            check = false;
            message += String.format("\nExpecting value (%s) to not be between %s and %s", value, lowerBound, upperBound);
        }

        return this;
    }
}
