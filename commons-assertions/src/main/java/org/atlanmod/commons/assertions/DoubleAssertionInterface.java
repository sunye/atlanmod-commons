package org.atlanmod.commons.assertions;

public interface DoubleAssertionInterface extends AssertionInterface {

    static DoubleAssertionInterface doubleAssertThat(double actual) {
        return null;
    }

    /**
     * Sets a tolerance for equality
     *
     * @param tolerance the tolerance to be used
     */
    DoubleAssertionInterface usingToleranceOf(double tolerance);

    /**
     * Assert that actual and expected are equal, within the set tolerance; or no tolerance if tolerance has not been set
     *
     * @param expected the double actual should be equal to
     */
    DoubleAssertionInterface isEqualTo(double expected);

    /**
     * Assert that actual and expected are not equal, within the set tolerance; or no tolerance if tolerance has not been set
     *
     * @param expected the double actual should not be equal to
     */
    DoubleAssertionInterface isNotEqualTo(double expected);

    /**
     * Assert that actual is strictly greater than other
     *
     * @param other the double actual should be strictly greater than
     */
    DoubleAssertionInterface isGreaterThan(double other);

    /**
     * Assert that actual is strictly less than other
     *
     * @param other the double actual should be strictly lesser than
     */
    DoubleAssertionInterface isLessThan(double other);

    /**
     * Assert that actual is greater or equal to other within the set tolerance; or no tolerance if tolerance has not been set
     *
     * @param other the double actual should be greater or equal to
     */
    DoubleAssertionInterface isGreaterOrEqualTo(double other);

    /**
     * Assert that actual is less or equal to other within the set tolerance; or no tolerance if tolerance has not been set
     *
     * @param other the double actual should be lesser or equal to
     */
    DoubleAssertionInterface isLessOrEqualTo(double other);

    /**
     * Assert that actual is in a range
     *
     * @param lowerBound lower bound of the range
     * @param upperBound upper bound of the range
     */
    DoubleAssertionInterface isIn(double lowerBound, double upperBound);

    /**
     * Assert that actual is not in a range
     *
     * @param lowerBound lower bound of the range
     * @param upperBound upper bound of the range
     */
    DoubleAssertionInterface isNotIn(double lowerBound, double upperBound);
}
