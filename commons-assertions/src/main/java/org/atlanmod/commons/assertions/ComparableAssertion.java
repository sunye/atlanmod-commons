/*
 * Copyright (c) 2017-23 Atlanmod.
 *
 * All rights reserved. This program and the accompanying materials are made
 * available under the terms of the Eclipse Public License v2.0 which accompanies
 * this distribution, and is available at https://www.eclipse.org/legal/epl-2.0/
 */

package org.atlanmod.commons.assertions;


/**
 * A class that provides assertion methods for comparing objects that implement the Comparable interface.
 *
 * @param <Myself> the type of the subclass that extends ComparableAssertion
 * @param <T>      the type of the object being compared
 */
@SuppressWarnings("PMD.GenericsNaming")
public class ComparableAssertion<Myself extends ComparableAssertion<Myself, T>, T extends Comparable>
        extends ObjectAssertion<Myself, T> {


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
     */
    static ComparableAssertion<?, Comparable> comparableAssertThat(Comparable<?> actual) {
        new ComparableAssertion<>(actual);
        return (ComparableAssertion) assertion();
    }

    /**
     * Asserts that the actual value is strictly greater than the specified value.
     *
     * @param other the value to compare against
     */

    public Myself isGreaterThan(Comparable other) {
        if (actualValue.compareTo(other) <= 0) {
            check = false;
            message += String.format("%nExpecting value (%s) to be strictly greater than %s (%s)", actualValue, other, "");
        }
        return me();
    }

    /**
     * Asserts that the actual value is strictly less than the specified value.
     *
     * @param other the value to compare against
     */

    public Myself isLessThan(Comparable other) {
        if (actualValue.compareTo(other) >= 0) {

            check = false;
            message += String.format("%nExpecting value (%s) to be strictly less than %s (%s)", actualValue, other, "");
        }
        return me();
    }

    /**
     * Asserts that the actual value is greater than or equal to the specified value.
     *
     * @param other the value to compare against
     */

    public Myself isGreaterOrEqualTo(Comparable other) {
        if (actualValue.compareTo(other) < 0) {

            check = false;
            message += String.format("%nExpecting value (%s) to be greater or equal to %s (%s)", actualValue, other, "");
        }
        return me();
    }

    /**
     * Asserts that the actual value is less than or equal to the specified value.
     *
     * @param other the value to compare against
     */

    public Myself isLessOrEqualTo(Comparable other) {
        if (actualValue.compareTo(other) > 0) {

            check = false;
            message += String.format("\nExpecting value (%s) to be less or equal to %s (%s)", actualValue, other, "");
        }
        return me();
    }

    /**
     * Asserts that the actual value is within the specified range.
     *
     * @param bound1 the 1st bound of the range
     * @param bound2 the 2nd bound of the range
     */

    public Myself isIn(Comparable bound1, Comparable bound2) {
        if (!((actualValue.compareTo(bound1) >= 0) && (actualValue.compareTo(bound2) <= 0) || (actualValue.compareTo(bound1) <= 0) && (actualValue.compareTo(bound2) >= 0))) {

            check = false;
            message += String.format("\nExpecting value (%s) to be between %s and %s", actualValue, bound1, bound2);
        }
        return me();
    }

    /**
     * Asserts that the actual value is not within the specified range.
     *
     * @param bound1 the 1st bound of the range
     * @param bound2 the 2nd bound of the range
     */

    public Myself isNotIn(Comparable bound1, Comparable bound2) {
        if (((actualValue.compareTo(bound1) >= 0) && (actualValue.compareTo(bound2) <= 0) || (actualValue.compareTo(bound1) <= 0) && (actualValue.compareTo(bound2) >= 0))) {

            check = false;
            message += String.format("\nExpecting value (%s) to not be between %s and %s", actualValue, bound1, bound2);
        }
        return me();
    }


}
