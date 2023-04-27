package org.atlanmod.commons.assertions;

public interface DoubleAssertionInterface extends AssertionInterface {

    public static DoubleAssertionInterface doubleAssertThat(double actual) {
        return null;
    }

    public DoubleAssertionInterface usingToleranceOf(double tolerance);

    public DoubleAssertionInterface isEqualTo(double expected);

    public DoubleAssertionInterface isNotEqualTo(double expected);

    public DoubleAssertionInterface isGreaterThan(double other);

    public DoubleAssertionInterface isLessThan(double other);

    public DoubleAssertionInterface isGreaterOrEqualThan(double other);

    public DoubleAssertionInterface isLessOrEqualThan(double other);

    public DoubleAssertionInterface isIn(double lowerBound, double upperBound);

    public DoubleAssertionInterface isNotIn(double lowerBound, double upperBound);
}
