package org.atlanmod.commons.assertions;

@SuppressWarnings("PMD.GenericsNaming")
public class ComparableAssertion<YOURSELF extends ComparableAssertion, T extends Comparable>
        extends ObjectAssertion<YOURSELF, T> {


    ComparableAssertion(T actual) {
        super(actual);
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
    public YOURSELF isGreaterThan(Comparable other) {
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
    public YOURSELF isLessThan(Comparable other) {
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
    public YOURSELF isGreaterOrEqualTo(Comparable other) {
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
    public YOURSELF isLessOrEqualTo(Comparable other) {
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
    public YOURSELF isIn(Comparable lowerBound, Comparable upperBound) {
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
    public YOURSELF isNotIn(Comparable lowerBound, Comparable upperBound) {
        if ((value.compareTo(lowerBound) > 0) && (value.compareTo(upperBound) < 0)) {
            check = false;
            message += String.format("\nExpecting value (%s) to not be between %s and %s", value, lowerBound, upperBound);
        }

        return me();
    }

}
