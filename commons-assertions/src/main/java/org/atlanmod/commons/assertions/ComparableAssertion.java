package org.atlanmod.commons.assertions;

public class ComparableAssertion<Myself extends ComparableAssertion, T extends Comparable> extends ObjectAssertion<Myself, T> {

    private T value;

    ComparableAssertion(T actual) {
        super(actual);
        value = actual;
    }

    static ComparableAssertion comparableAssertThat(Comparable<?> actual) {
        new ComparableAssertion<>(actual);
        return (ComparableAssertion) assertion();
    }

    /**
     * Assert that actual is strictly greater than other
     *
     * @param other
     */
    public Myself isGreaterThan(Comparable other) {
        if (value.compareTo(other) <= 0) {
            check = false;
            message += String.format("\nExpecting value (%s) to be strictly greater than %s (%s)", value, other, "");
        }


        return me();
    }

    /**
     * Assert that actual is strictly less than other
     *
     * @param other
     */
    public Myself isLessThan(Comparable other) {
        if (value.compareTo(other) >= 0) {
            check = false;
            message += String.format("\nExpecting value (%s) to be strictly less than %s (%s)", value, other, "");
        }


        return me();
    }

    /**
     * Assert that actual is greater or equal to other
     *
     * @param other
     */
    public Myself isGreaterOrEqualTo(Comparable other) {
        if (value.compareTo(other) < 0) {
            check = false;
            message += String.format("\nExpecting value (%s) to be greater or equal to %s (%s)", value, other, "");
        }


        return me();
    }

    /**
     * Assert that actual is less or equal to other
     *
     * @param other
     */
    public Myself isLessOrEqualTo(Comparable other) {
        if (value.compareTo(other) > 0) {
            check = false;
            message += String.format("\nExpecting value (%s) to be less or equal to %s (%s)", value, other, "");
        }
        return me();
    }

    /**
     * Assert that actual is in a range
     *
     * @param lowerBound lower bound of the range
     * @param upperBound upper bound of the range
     */
    public Myself isIn(Comparable lowerBound, Comparable upperBound) {
        if ((value.compareTo(lowerBound) < 0) && (value.compareTo(upperBound) > 0)) {
            check = false;
            message += String.format("\nExpecting value (%s) to be between %s and %s", value, lowerBound, upperBound);
        }

        return me();
    }

    /**
     * Assert that actual is not in a range
     *
     * @param lowerBound lower bound of the range
     * @param upperBound upper bound of the range
     */
    public Myself isNotIn(Comparable lowerBound, Comparable upperBound) {
        if ((value.compareTo(lowerBound) > 0) && (value.compareTo(upperBound) < 0)) {
            check = false;
            message += String.format("\nExpecting value (%s) to not be between %s and %s", value, lowerBound, upperBound);
        }

        return me();
    }

    @Override
    Myself me() {
        return (Myself) this;
    }
}
