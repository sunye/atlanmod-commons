package org.atlanmod.commons.assertions;

public interface FloatAssertionInterface extends AssertionInterface {


    public static FloatAssertionInterface floatAssertThat(float actual) {
        return null;
    }

    /**
     * Sets a tolerance for equality
     *
     * @param tolerance the tolerance to be used
     */
    public FloatAssertionInterface usingToleranceOf(float tolerance);

    /**
     * Assert that actual and expected are equal, within the set tolerance; or no tolerance if tolerance has not been set
     *
     * @param expected the float actual should be equal to
     */
    public FloatAssertionInterface isEqualTo(float expected);

    /**
     * Assert that actual and expected are not equal, within the set tolerance; or no tolerance if tolerance has not been set
     *
     * @param expected the float actual should not be equal to
     */
    public FloatAssertionInterface isNotEqualTo(float expected);

    /**
     * Assert that actual is strictly greater than other
     *
     * @param other  the float actual should be strictly greater than
     */
    public FloatAssertionInterface isGreaterThan(float other);

    /**
     * Assert that actual is strictly less than other
     *
     * @param other the float actual should be strictly lesser than
     */
    public FloatAssertionInterface isLessThan(float other);

    /**
     * Assert that actual is greater or equal to other within the set tolerance; or no tolerance if tolerance has not been set
     *
     * @param other the float actual should be greater or equal to
     */
    public FloatAssertionInterface isGreaterOrEqualTo(float other);

    /**
     * Assert that actual is greater or equal to other within the set tolerance; or no tolerance if tolerance has not been set
     *
     * @param other the float actual should be lesser or equal to
     */
    public FloatAssertionInterface isLessOrEqualTo(float other);

    /**
     * Assert that actual is in a range
     *
     * @param lowerBound lower bound of the range
     * @param upperBound upper bound of the range
     */
    public FloatAssertionInterface isIn(float lowerBound, float upperBound);

    /**
     * Assert that actual is not in a range
     *
     * @param lowerBound lower bound of the range
     * @param upperBound upper bound of the range
     */
    public FloatAssertionInterface isNotIn(float lowerBound, float upperBound);
}
