package org.atlanmod.commons.assertions;

public class FloatAssertion extends Assertion implements FloatAssertionInterface {


    private float value;
    private float tolerance;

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


    @Override
    public FloatAssertionInterface usingToleranceOf(float tolerance) {
        this.tolerance = tolerance;
        return this;
    }

    @Override
    public FloatAssertionInterface isEqualTo(float expected) {
        if (!thresholdCompare(value, expected)) {
            check = false;
            message += String.format(PATTERN, value, expected, ("within tolerance : " + tolerance));
        }


        return this;
    }

    @Override
    public FloatAssertionInterface isNotEqualTo(float expected) {
        if (thresholdCompare(value, expected)) {
            check = false;
            message += String.format(PATTERNFALSE, value, expected, ("within tolerance : " + tolerance));
        }


        return this;
    }

    @Override
    public FloatAssertionInterface isGreaterThan(float other) {
        if (!(value > other)) {
            check = false;
            message += String.format("\nExpecting value (%s) to greater than %s (%s)", value, other, "");
        }


        return this;
    }

    @Override
    public FloatAssertionInterface isLessThan(float other) {
        if (!(value < other)) {
            check = false;
            message += String.format("\nExpecting value (%s) to less than %s (%s)", value, other, "");
        }


        return this;
    }

    @Override
    public FloatAssertionInterface isGreaterOrEqualThan(float other) {
        if (!(value > other || thresholdCompare(value, other))) {
            check = false;
            message += String.format("\nExpecting value (%s) to greater or equal to %s (%s)", value, other, "");
        }


        return this;
    }

    @Override
    public FloatAssertionInterface isLessOrEqualThan(float other) {
        if (!(value < other || thresholdCompare(value, other))) {
            check = false;
            message += String.format("\nExpecting value (%s) to less or equal to %s (%s)", value, other, "");
        }


        return this;
    }

    @Override
    public FloatAssertionInterface isIn(float lowerBound, float upperBound) {
        if (!(value > lowerBound && value < upperBound)) {
            check = false;
            message += String.format("\nExpecting value (%s) to be between $s and $s", value, lowerBound, upperBound);
        }


        return this;
    }

    @Override
    public FloatAssertionInterface isNotIn(float lowerBound, float upperBound) {
        if ((value > lowerBound && value < upperBound)) {
            check = false;
            message += String.format("\nExpecting value (%s) not to be between $s and $s", value, lowerBound, upperBound);
        }


        return this;
    }
}
