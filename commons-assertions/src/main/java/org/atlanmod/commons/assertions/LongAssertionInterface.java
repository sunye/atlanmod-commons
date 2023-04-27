package org.atlanmod.commons.assertions;

public interface LongAssertionInterface extends AssertionInterface {

    public static LongAssertionInterface longAssertThat(long actual) {
        return null;
    }

    public LongAssertionInterface isEqualTo(long expected);

    public LongAssertionInterface isNotEqualTo(long expected);

    public LongAssertionInterface isGreaterThan(long other);

    public LongAssertionInterface isLessThan(long other);

    public LongAssertionInterface isGreaterOrEqualThan(long other);

    public LongAssertionInterface isLessOrEqualThan(long other);

    public LongAssertionInterface isIn(long lowerBound, long upperBound);

    public LongAssertionInterface isNotIn(long lowerBound, long upperBound);
}
