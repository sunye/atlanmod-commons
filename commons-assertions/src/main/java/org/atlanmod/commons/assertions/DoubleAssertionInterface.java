package org.atlanmod.commons.assertions;

/**
 * An interface that provides methods to perform assertions on double values.
 * <p>
 * To create a new instance of this interface, use the {@link #doubleAssertThat(double)} method.
 * <p>
 * To perform an assertion, call one of the methods provided by this interface.
 * Each method returns the same instance of the interface, so you can chain multiple assertions together.
 * <p>
 * To get the result of the assertion, call the {@link AssertionInterface#check()} method.
 * If the assertion fails, you can get a message describing the failure by calling the {@link AssertionInterface#message()} method.
 */
public interface DoubleAssertionInterface extends AssertionInterface {

    /**
     * Creates a new instance of {@link DoubleAssertionInterface} to perform assertions on the specified double value.
     *
     * @param actual the double value to perform assertions on
     * @return a new instance of {@link DoubleAssertionInterface}
     */
    public static DoubleAssertionInterface doubleAssertThat(double actual) {
        return null;
    }

    /**
     * Sets the tolerance to use when comparing the double value to another value.
     *
     * @param tolerance the tolerance to use
     */
    public DoubleAssertionInterface usingToleranceOf(double tolerance);

    /**
     * Asserts that the double value is equal to the expected value, within the specified tolerance.
     *
     * @param expected the expected value
     * */
    public DoubleAssertionInterface isEqualTo(double expected);

    /**
     * Asserts that the double value is not equal to the expected value, within the specified tolerance.
     *
     * @param expected the expected value
     */

    public DoubleAssertionInterface isNotEqualTo(double expected);

    /**
     * Asserts that the double value is greater than the specified value.
     *
     * @param other the value to compare to
     */
    public DoubleAssertionInterface isGreaterThan(double other);

    /**
     * Asserts that the double value is less than the specified value.
     *
     * @param other the value to compare to
     */
    public DoubleAssertionInterface isLessThan(double other);

    /**
     * Asserts that the double value is greater than or equal to the specified value.
     *
     * @param other the value to compare to
     */
    public DoubleAssertionInterface isGreaterOrEqualTo(double other);

    /**
     * Asserts that the double value is less than or equal to the specified value.
     *
     * @param other the value to compare to
     */
    public DoubleAssertionInterface isLessOrEqualTo(double other);

    /**
     * Asserts that the double value is within the specified range.
     *
     * @param lowerBound the lower bound of the range (inclusive)
     * @param upperBound the upper bound of the range (inclusive)
     */
    public DoubleAssertionInterface isIn(double lowerBound, double upperBound);

    /**
     * Asserts that the double value is not within the specified range.
     *
     * @param lowerBound the lower bound of the range (inclusive)
     * @param upperBound the upper bound of the range (inclusive)
     */
    public DoubleAssertionInterface isNotIn(double lowerBound, double upperBound);
}
