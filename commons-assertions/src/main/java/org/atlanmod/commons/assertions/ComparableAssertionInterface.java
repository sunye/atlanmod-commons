package org.atlanmod.commons.assertions;

public interface ComparableAssertionInterface<Myself, T extends Comparable> extends ObjectAssertionInterface{

    public Myself assertThat(Comparable<?> actual);
    public Myself isEqualTo(Comparable<?> expected);
    public Myself isNotEqualTo(Comparable<?> expected);
    public Myself isGreaterThan(Comparable<?> other);
    public Myself isLessThan(Comparable<?> other);
    public Myself isGreaterOrEqualThan(Comparable<?> other);
    public Myself isLessOrEqualThan(Comparable<?> other);
    public Myself isIn(Comparable<?> lowerBound, Comparable<?> upperBound);
    public Myself isNotIn(Comparable<?> lowerBound, Comparable<?> upperBound);


}
