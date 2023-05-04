package org.atlanmod.commons.assertions;


/**
 * A class that provides assertion methods for comparing objects that implement the Comparable interface.
 *
 * @param <YOURSELF> the type of the subclass that extends ComparableAssertion
 * @param <T>        the type of the object being compared
 */
@SuppressWarnings("PMD.GenericsNaming")
public class ComparableAssertion<YOURSELF extends ComparableAssertion, T extends Comparable>
        extends ObjectAssertion<YOURSELF, T> {


    /**
     * Constructs a new ComparableAssertion object with the specified actual value.
     *
     * @param actual the actual value being compared
     */
    ComparableAssertion(T actual) {
        super(actual);

    }

    /**
     * Returns a new ComparableAssertion object for the specified actual value.
     *
     * @param actual the actual value being compared
     * @return a new ComparableAssertion object
     */
    static ComparableAssertion comparableAssertThat(Comparable<?> actual) {
        new ComparableAssertion<>(actual);
        return (ComparableAssertion) assertion();
    }

    /**
     * Asserts that the actual value is strictly greater than the specified value.
     *
     * @param other the value to compare against
     * @return this ComparableAssertion object
     */

    public YOURSELF isGreaterThan(Comparable other) {
        if (actualValue.compareTo(other) <= 0) {
            check = false;
            message += String.format("\nExpecting value (%s) to be strictly greater than %s (%s)", actualValue, other, "");
        }
        return me();
    }

    /**
     * Asserts that the actual value is strictly less than the specified value.
     *
     * @param other the value to compare against
     * @return this ComparableAssertion object
     */

    public YOURSELF isLessThan(Comparable other) {
        if (actualValue.compareTo(other) >= 0) {

            check = false;
            message += String.format("\nExpecting value (%s) to be strictly less than %s (%s)", actualValue, other, "");
        }
        return me();
    }

    /**
     * Asserts that the actual value is greater than or equal to the specified value.
     *
     * @param other the value to compare against
     * @return this ComparableAssertion object
     */

    public YOURSELF isGreaterOrEqualTo(Comparable other) {
        if (actualValue.compareTo(other) < 0) {

            check = false;
            message += String.format("\nExpecting value (%s) to be greater or equal to %s (%s)", actualValue, other, "");
        }
        return me();
    }

    /**
     * Asserts that the actual value is less than or equal to the specified value.
     *
     * @param other the value to compare against
     * @return this ComparableAssertion object
     */

    public YOURSELF isLessOrEqualTo(Comparable other) {
        if (actualValue.compareTo(other) > 0) {

            check = false;
            message += String.format("\nExpecting value (%s) to be less or equal to %s (%s)", actualValue, other, "");
        }
        return me();
    }

    /**
     * Asserts that the actual value is within the specified range.
     *
     * @param lowerBound the lower bound of the range
     * @param upperBound the upper bound of the range
     * @return this ComparableAssertion object
     */

    public YOURSELF isIn(Comparable lowerBound, Comparable upperBound) {
        if ((actualValue.compareTo(lowerBound) < 0) && (actualValue.compareTo(upperBound) > 0)) {

            check = false;
            message += String.format("\nExpecting value (%s) to be between %s and %s", actualValue, lowerBound, upperBound);
        }
        return me();
    }

    /**
     * Asserts that the actual value is not within the specified range.
     *
     * @param lowerBound the lower bound of the range
     * @param upperBound the upper bound of the range
     * @return this ComparableAssertion object
     */

    public YOURSELF isNotIn(Comparable lowerBound, Comparable upperBound) {
        if ((actualValue.compareTo(lowerBound) > 0) && (actualValue.compareTo(upperBound) < 0)) {

            check = false;
            message += String.format("\nExpecting value (%s) to not be between %s and %s", actualValue, lowerBound, upperBound);
        }
        return me();
    }


}
