package org.atlanmod.commons.assertions;

public interface IntAssertionInterface extends AssertionInterface {


    public static IntAssertionInterface intAssertThat(int actual) {
        return null;
    }

    public IntAssertionInterface isEqualTo(int expected);

    public IntAssertionInterface isNotEqualTo(int expected);

    public IntAssertionInterface isGreaterThan(int other);

    public IntAssertionInterface isLessThan(int other);

    public IntAssertionInterface isGreaterOrEqualThan(int other);

    public IntAssertionInterface isLessOrEqualThan(int other);

    public IntAssertionInterface isIn(int lowerBound, int upperBound);

    public IntAssertionInterface isNotIn(int lowerBound, int upperBound);

}
