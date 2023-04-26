package org.atlanmod.commons.assertions;

public interface ComparableAssertionInterface<Myself, T extends Comparable> extends ObjectAssertionInterface{

    public static Assertion comparableAssertThat(Comparable<?> actual) {
        return null;
    }

    public Myself isEqualTo(T expected);
    public Myself isNotEqualTo(T expected);
    public Myself isGreaterThan(T other);
    public Myself isLessThan(T other);
    public Myself isGreaterOrEqualThan(T other);
    public Myself isLessOrEqualThan(T other);
    public Myself isIn(T lowerBound, T upperBound);
    public Myself isNotIn(T lowerBound, T upperBound);


}
