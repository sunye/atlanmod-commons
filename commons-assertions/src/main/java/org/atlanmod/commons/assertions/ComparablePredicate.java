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
 * @param <Myself> the type of the subclass that extends ComparablePredicate
 * @param <T>      the type of the object being compared
 */
@SuppressWarnings("PMD.GenericsNaming")
public class ComparablePredicate<Myself extends ComparablePredicate<Myself, T>, T extends Comparable>
        extends ObjectPredicateImpl<Myself, T> {


    /**
     * Constructs a new ComparablePredicate object with the specified actual value.
     *
     * @param actual the actual value being compared
     */
    ComparablePredicate(T actual) {
        super(actual);
    }


    /**
     * Asserts that the actual value is strictly greater than the specified value.
     *
     * @param other the value to compare against
     */

    public Myself isGreaterThan(Comparable other) {
        if (value().compareTo(other) <= 0) {
            check = false;
            message += String.format("%nExpecting value (%s) to be strictly greater than %s (%s)", value(), other, "");
        }
        return me();
    }

    /**
     * Asserts that the actual value is strictly less than the specified value.
     *
     * @param other the value to compare against
     */

    public Myself isLessThan(Comparable other) {
        if (value().compareTo(other) >= 0) {

            check = false;
            message += String.format("%nExpecting value (%s) to be strictly less than %s (%s)", value(), other, "");
        }
        return me();
    }

    /**
     * Asserts that the actual value is greater than or equal to the specified value.
     *
     * @param other the value to compare against
     */

    public Myself isGreaterOrEqualTo(Comparable other) {
        if (value().compareTo(other) < 0) {

            check = false;
            message += String.format("%nExpecting value (%s) to be greater or equal to %s (%s)", value(), other, "");
        }
        return me();
    }

    /**
     * Asserts that the actual value is less than or equal to the specified value.
     *
     * @param other the value to compare against
     */

    public Myself isLessOrEqualTo(Comparable other) {
        if (value().compareTo(other) > 0) {

            check = false;
            message += String.format("%nExpecting value (%s) to be less or equal to %s (%s)", value(), other, "");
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
        if (!((value().compareTo(bound1) >= 0) && (value().compareTo(bound2) <= 0) || (value().compareTo(bound1) <= 0) && (value().compareTo(bound2) >= 0))) {

            check = false;
            message += String.format("%nExpecting value (%s) to be between %s and %s", value(), bound1, bound2);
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
        if (((value().compareTo(bound1) >= 0) && (value().compareTo(bound2) <= 0) || (value().compareTo(bound1) <= 0) && (value().compareTo(bound2) >= 0))) {

            check = false;
            message += String.format("%nExpecting value (%s) to not be between %s and %s", value(), bound1, bound2);
        }
        return me();
    }


}
