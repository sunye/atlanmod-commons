package org.atlanmod.commons.assertions;

public interface IntAssertionInterface extends AssertionInterface {


    static IntAssertionInterface intAssertThat(int actual) {
        return null;
    }

    /**
     * Assert that actual is equal to expected
     *
     * @param expected the int actual should be equal to
     */
    IntAssertionInterface isEqualTo(int expected);

    /**
     * Assert that actual is not equal to expected
     *
     * @param expected the int equal should not be equal to
     */
    IntAssertionInterface isNotEqualTo(int expected);

    /**
     * Assert that actual is strictly greater than other
     *
     * @param other the int actual should be strictly greater than
     */
    IntAssertionInterface isGreaterThan(int other);

    /**
     * Assert that actual is strictly less than other
     *
     * @param other the int actual should be strictly lesser than
     */
    IntAssertionInterface isLessThan(int other);

    /**
     * Assert that actual is greater or equal to other
     *
     * @param other the int actual should be greater or equal to
     */
    IntAssertionInterface isGreaterOrEqualTo(int other);

    /**
     * Assert that actual is less or equal to other
     *
     * @param other the int actual should be lesser or equal to
     */
    IntAssertionInterface isLessOrEqualTo(int other);

    /**
     * Assert that actual is in a range
     *
     * @param lowerBound lower bound of the range
     * @param upperBound upper bound of the range
     */
    IntAssertionInterface isIn(int lowerBound, int upperBound);

    /**
     * Assert that actual is not in a range
     *
     * @param lowerBound lower bound of the range
     * @param upperBound upper bound of the range
     */
    IntAssertionInterface isNotIn(int lowerBound, int upperBound);

}
