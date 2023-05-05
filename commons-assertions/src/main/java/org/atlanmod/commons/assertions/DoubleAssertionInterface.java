package org.atlanmod.commons.assertions;

public interface DoubleAssertionInterface extends AssertionInterface {

    public static DoubleAssertionInterface doubleAssertThat(double actual) {
        return null;
    }

    /**
     * Sets a tolerance for equality
     *
     * @param tolerance the tolerance to be used
     */
    public DoubleAssertionInterface usingToleranceOf(double tolerance);

    /**
     * Assert that actual and expected are equal, within the set tolerance; or no tolerance if tolerance has not been set
     *
     * @param expected the double actual should be equal to
     */
    public DoubleAssertionInterface isEqualTo(double expected);

    /**
     * Assert that actual and expected are not equal, within the set tolerance; or no tolerance if tolerance has not been set
     *
     * @param expected the double actual should not be equal to
     */
    public DoubleAssertionInterface isNotEqualTo(double expected);

    /**
     * Assert that actual is strictly greater than other
     *
     * @param other the double actual should be strictly greater than
     */
    public DoubleAssertionInterface isGreaterThan(double other);

    /**
     * Assert that actual is strictly less than other
     *
     * @param other the double actual should be strictly lesser than
     */
    public DoubleAssertionInterface isLessThan(double other);

    /**
     * Assert that actual is greater or equal to other within the set tolerance; or no tolerance if tolerance has not been set
     *
     * @param other the double actual should be greater or equal to
     */
    public DoubleAssertionInterface isGreaterOrEqualTo(double other);

    /**
     * Assert that actual is less or equal to other within the set tolerance; or no tolerance if tolerance has not been set
     *
     * @param other the double actual should be lesser or equal to
     */
    public DoubleAssertionInterface isLessOrEqualTo(double other);

    /**
     * Assert that actual is in a range
     *
     * @param lowerBound lower bound of the range
     * @param upperBound upper bound of the range
     */
    public DoubleAssertionInterface isIn(double lowerBound, double upperBound);

    /**
     * Assert that actual is not in a range
     *
     * @param lowerBound lower bound of the range
     * @param upperBound upper bound of the range
     */
    public DoubleAssertionInterface isNotIn(double lowerBound, double upperBound);
}
