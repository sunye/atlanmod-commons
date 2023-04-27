package org.atlanmod.commons.assertions;

public interface FloatAssertionInterface extends AssertionInterface {


    public static FloatAssertionInterface floatAssertThat(float actual) {
        return null;
    }

    public FloatAssertionInterface usingToleranceOf(float tolerance);

    public FloatAssertionInterface isEqualTo(float expected);

    public FloatAssertionInterface isNotEqualTo(float expected);

    public FloatAssertionInterface isGreaterThan(float other);

    public FloatAssertionInterface isLessThan(float other);

    public FloatAssertionInterface isGreaterOrEqualThan(float other);

    public FloatAssertionInterface isLessOrEqualThan(float other);

    public FloatAssertionInterface isIn(float lowerBound, float upperBound);

    public FloatAssertionInterface isNotIn(float lowerBound, float upperBound);
}
