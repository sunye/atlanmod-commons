package org.atlanmod.commons.assertions;

public class FloatAssertion extends Assertion implements FloatAssertionInterface {


    private float value;
    private float tolerance;

    /**
     * Compares actual and expected, returns true if they are equal or within a tolerance
     *
     * @param actual
     * @param expected
     * @return boolean, true if within tolerance, false otherwise
     */
    private boolean thresholdCompare(float actual, float expected) {
        if (tolerance == 0.0) {
            return actual == expected;
        } else {
            return (Math.abs(actual - expected) < tolerance);
        }
    }

    private FloatAssertion(float actual) {
        super();
        value = actual;
        tolerance = 0f;
    }

    public static FloatAssertion floatAssertThat(float actual) {
        new FloatAssertion(actual);
        return (FloatAssertion) assertion();
    }

    /**
     * Sets a tolerance for equality
     *
     * @param tolerance the tolerance to be used
     */
    @Override
    public FloatAssertionInterface usingToleranceOf(float tolerance) {
        this.tolerance = tolerance;
        return this;
    }

    /**
     * Assert that actual and expected are equal, within the set tolerance; or no tolerance if tolerance has not been set
     *
     * @param expected the float actual should be equal to
     */
    @Override
    public FloatAssertionInterface isEqualTo(float expected) {
        if (!thresholdCompare(value, expected)) {
            check = false;
            message += String.format(PATTERN, value, expected, ("within tolerance : " + tolerance));
        }


        return this;
    }

    /**
     * Assert that actual and expected are not equal, within the set tolerance; or no tolerance if tolerance has not been set
     *
     * @param expected the float actual should not be equal to
     */
    @Override
    public FloatAssertionInterface isNotEqualTo(float expected) {
        if (thresholdCompare(value, expected)) {
            check = false;
            message += String.format(PATTERNFALSE, value, expected, ("within tolerance : " + tolerance));
        }


        return this;
    }

    /**
     * Assert that actual is strictly greater than other
     *
     * @param other  the float actual should be strictly greater than
     */
    @Override
    public FloatAssertionInterface isGreaterThan(float other) {
        if (!(value > other)) {
            check = false;
            message += String.format("\nExpecting value (%s) to greater than %s (%s)", value, other, "");
        }


        return this;
    }

    /**
     * Assert that actual is strictly less than other
     *
     * @param other the float actual should be strictly lesser than
     */
    @Override
    public FloatAssertionInterface isLessThan(float other) {
        if (!(value < other)) {
            check = false;
            message += String.format("\nExpecting value (%s) to less than %s (%s)", value, other, "");
        }


        return this;
    }

    /**
     * Assert that actual is greater or equal to other within the set tolerance; or no tolerance if tolerance has not been set
     *
     * @param other the float actual should be greater or equal to
     */
    @Override
    public FloatAssertionInterface isGreaterOrEqualTo(float other) {
        if (!(value > other || thresholdCompare(value, other))) {
            check = false;
            message += String.format("\nExpecting value (%s) to greater or equal to %s (%s)", value, other, "");
        }


        return this;
    }

    /**
     * Assert that actual is greater or equal to other within the set tolerance; or no tolerance if tolerance has not been set
     *
     * @param other the float actual should be lesser or equal to
     */
    @Override
    public FloatAssertionInterface isLessOrEqualTo(float other) {
        if (!(value < other || thresholdCompare(value, other))) {
            check = false;
            message += String.format("\nExpecting value (%s) to less or equal to %s (%s)", value, other, "");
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
    public FloatAssertionInterface isIn(float lowerBound, float upperBound) {
        if (!(value > lowerBound && value < upperBound)) {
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
    public FloatAssertionInterface isNotIn(float lowerBound, float upperBound) {
        if ((value > lowerBound && value < upperBound)) {
            check = false;
            message += String.format("\nExpecting value (%s) not to be between %s and %s", value, lowerBound, upperBound);
        }


        return this;
    }
}
