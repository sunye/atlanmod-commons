package org.atlanmod.commons.assertions;

public class DoubleAssertion extends Assertion implements DoubleAssertionInterface {


    private double value;
    private double tolerance;

    private boolean thresholdCompare(double actual, double expected) {
        if (tolerance == 0.0) {
            return actual == expected;
        } else {
            return (Math.abs(actual - expected) < tolerance);
        }
    }

    private DoubleAssertion(double actual) {
        super();
        value = actual;
        tolerance = 0.0;
    }

    public static DoubleAssertion doubleAssertThat(double actual) {
        new DoubleAssertion(actual);
        return (DoubleAssertion) assertion();
    }


    @Override
    public DoubleAssertionInterface usingToleranceOf(double tolerance) {
        this.tolerance = tolerance;
        return this;
    }

    @Override
    public DoubleAssertionInterface isEqualTo(double expected) {
        if (!thresholdCompare(value, expected)) {
            check = false;
            message += String.format(PATTERN, value, expected, ("within tolerance : " + tolerance));
        }


        return this;
    }

    @Override
    public DoubleAssertionInterface isNotEqualTo(double expected) {
        if (thresholdCompare(value, expected)) {
            check = false;
            message += String.format(PATTERNFALSE, value, expected, ("within tolerance : " + tolerance));
        }


        return this;
    }

    @Override
    public DoubleAssertionInterface isGreaterThan(double other) {
        if (!(value > other)) {
            check = false;
            message += String.format("\nExpecting value (%s) to greater than %s (%s)", value, other, "");
        }


        return this;
    }

    @Override
    public DoubleAssertionInterface isLessThan(double other) {
        if (!(value < other)) {
            check = false;
            message += String.format("\nExpecting value (%s) to less than %s (%s)", value, other, "");
        }


        return this;
    }

    @Override
    public DoubleAssertionInterface isGreaterOrEqualThan(double other) {
        if (!(value > other || thresholdCompare(value, other))) {
            check = false;
            message += String.format("\nExpecting value (%s) to greater or equal to %s (%s)", value, other, "");
        }


        return this;
    }

    @Override
    public DoubleAssertionInterface isLessOrEqualThan(double other) {
        if (!(value < other || thresholdCompare(value, other))) {
            check = false;
            message += String.format("\nExpecting value (%s) to less or equal to %s (%s)", value, other, "");
        }


        return this;
    }

    @Override
    public DoubleAssertionInterface isIn(double lowerBound, double upperBound) {
        if (!(value > lowerBound && value < upperBound)) {
            check = false;
            message += String.format("\nExpecting value (%s) to be between $s and $s", value, lowerBound, upperBound);
        }


        return this;
    }

    @Override
    public DoubleAssertionInterface isNotIn(double lowerBound, double upperBound) {
        if ((value > lowerBound && value < upperBound)) {
            check = false;
            message += String.format("\nExpecting value (%s) not to be between $s and $s", value, lowerBound, upperBound);
        }


        return this;
    }
}
