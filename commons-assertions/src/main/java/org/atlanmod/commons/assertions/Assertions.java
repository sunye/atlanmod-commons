/*
 * Copyright (c) 2017-23 Atlanmod.
 *
 * All rights reserved. This program and the accompanying materials are made
 * available under the terms of the Eclipse Public License v2.0 which accompanies
 * this distribution, and is available at https://www.eclipse.org/legal/epl-2.0/
 */

package org.atlanmod.commons.assertions;

import java.io.File;
import java.util.Collection;
import java.util.Date;
import java.util.function.Predicate;

public class Assertions {
    /**
     * Ensure that assertions are enabled using {@code -ea} flag in the JVM
     */
    public static boolean isActive = false;
    public static Invariant NULL_INVARIANT = new NullInvariant();

    static {
        assert (Assertions.isActive = true);
    }

    public static <T> Invariant<T> createInv(Predicate<T> predicate) {
        return isActive ? obj -> predicate.test(obj) : NULL_INVARIANT;
    }

    /**
     * Returns a BooleanAssertion object for performing assertions on boolean values.
     *
     * @param actual the actual value of the variable
     */
    public static BooleanAssertion assertThat(boolean actual) {
        return BooleanAssertion.boolAssertThat(actual);
    }

    /**
     * Returns an IntAssertion object for performing assertions on int values.
     *
     * @param actual the actual value of the variable
     */
    public static IntAssertion assertThat(int actual) {
        return IntAssertion.intAssertThat(actual);
    }

    /**
     * Returns a LongAssertion object for performing assertions on long values.
     *
     * @param actual the actual value of the variable
     */
    public static LongAssertion assertThat(long actual) {
        return LongAssertion.longAssertThat(actual);
    }

    /**
     * Returns a ComparableAssertion object for performing assertions on Comparable values.
     *
     * @param actual the actual value of the variable
     */
    public static ComparableAssertion<?, Comparable> assertThat(Comparable<?> actual) {
        return ComparableAssertion.comparableAssertThat(actual);
    }

    /**
     * Returns a DoubleAssertion object for performing assertions on double values.
     *
     * @param actual the actual value of the variable
     */
    public static DoubleAssertion assertThat(double actual) {
        return DoubleAssertion.doubleAssertThat(actual);
    }

    /**
     * Returns a DateAssertion object for performing assertions on Date values.
     *
     * @param actual the actual value of the variable
     */
    public static DateAssertion assertThat(Date actual) {
        return DateAssertion.dateAssertThat(actual);
    }

    /**
     * Returns a FloatAssertion object for performing assertions on float values.
     *
     * @param actual the actual value of the variable
     */
    public static FloatAssertion assertThat(float actual) {
        return FloatAssertion.floatAssertThat(actual);
    }

    /**
     * Returns a StringAssertion object for performing assertions on String values.
     *
     * @param actual the actual value of the variable
     */
    public static StringAssertion assertThat(String actual) {
        return StringAssertion.stringAssertThat(actual);
    }

    /**
     * Returns a CollectionAssertion object for performing assertions on Collection values.
     *
     * @param actual the actual value of the variable
     */
    public static <T> CollectionAssertion<?, Collection<? extends T>> assertThat(Collection<?> actual) {
        return CollectionAssertion.collectionAssertThat(actual);
    }

    /**
     * Returns an ArrayAssertion object for performing assertions on an array of values.
     *
     * @param actual the array
     */
    public static ArrayAssertion assertThat(Object[] actual) {
        return new ArrayAssertion(actual);
    }

    /**
     * Returns an ObjectAssertion object for performing assertions on Object values.
     *
     * @param actual the actual value of the variable
     */
    public static <T> ObjectAssertion<?, T> assertThat(Object actual) {
        return ObjectAssertion.ObjectAssertThat(actual);
    }

    /**
     * Return a UnidirectionalAssertion object for performing assertions on UnidirectionalWrapper values.
     *
     * @param actual the actual value
     */
    public static UnidirectionalAssertion<?, UnidirectionalWrapper> assertThat(UnidirectionalWrapper<?> actual) {
        return UnidirectionalAssertion.assertThatAssociation(actual);
    }

    /**
     * Return a BidirectionalAssertion object for performing assertions on BidirectionalWrapper values.
     *
     * @param actual the actual value
     */
    public static BidirectionalAssertion<?, BidirectionalWrapper> assertThat(BidirectionalWrapper<?> actual) {
        return BidirectionalAssertion.assertThatAssociation(actual);
    }

    /**
     * Return a FileAssertion object for performing assertions on File values.
     *
     * @param actual the actual value
     */
    public static FileAssertion assertThat(File actual) {
        return FileAssertion.FileAssertThat(actual);
    }

    static private class NullInvariant implements Invariant {

        @Override
        public boolean test(Object obj) {
            return false;
        }
    }

}
