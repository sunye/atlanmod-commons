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
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.function.Function;
import java.util.function.Predicate;

public class Assertions {

    /**
     * A map of AbstractAssertion objects associated with each thread.
     */
    private static ConcurrentMap<Thread, Assertion> assertions = new ConcurrentHashMap<>();

    /**
     * Ensure that assertions are enabled using {@code -ea} flag in the JVM
     */
    public static boolean isActive = false;
    public static Invariant NULL_INVARIANT = new NullInvariant();
    public static NullAssertion NULL_ASSERTION = new NullAssertion();

    static {
        assert (Assertions.isActive = true);
    }

    public static <T> Invariant<T> createInv(Predicate<T> predicate) {
        return isActive ? obj -> predicate.test(obj) : NULL_INVARIANT;
    }

    static void removeCurrentAssertion() {
        assertions.remove(Thread.currentThread());
    }

    private static Assertion currentAssertion(Function<Thread, ? extends Assertion> mappingFunction) {
        if (!isActive) return NULL_ASSERTION;

        Thread current = Thread.currentThread();
        Assertion assertion = mappingFunction.apply(current);
        assertions.put(current, assertion);

        return assertion;
    }

    public static String message() {
        Assertion current = assertions.getOrDefault(Thread.currentThread(), NULL_ASSERTION);
        return current.message();
    }

    /**
     * Returns a BooleanAssertion object for performing assertions on boolean values.
     *
     * @param actual the actual value of the variable
     */
    public static BooleanAssertionInterface assertThat(boolean actual) {
        return (BooleanAssertionInterface) currentAssertion(s -> new BooleanAssertion(actual));
    }

    /**
     * Returns an IntAssertion object for performing assertions on int values.
     *
     * @param actual the actual value of the variable
     */
    public static IntAssertionInterface assertThat(int actual) {
        return (IntAssertionInterface) currentAssertion(s -> new IntAssertion(actual));
    }

    /**
     * Returns a LongAssertion object for performing assertions on long values.
     *
     * @param actual the actual value of the variable
     */
    public static LongAssertionInterface assertThat(long actual) {
        return (LongAssertionInterface) currentAssertion(s -> new LongAssertion(actual));
    }

    /**
     * Returns a ComparableAssertion object for performing assertions on Comparable values.
     *
     * @param actual the actual value of the variable
     */
    public static ComparableAssertion<?, Comparable> assertThat(Comparable<?> actual) {
        return (ComparableAssertion) currentAssertion(s -> new ComparableAssertion(actual));
    }

    public static DateAssertion assertThat(Date date) {
        return (DateAssertion) currentAssertion(s -> new DateAssertion(date));
    }

    /**
     * Returns a DoubleAssertion object for performing assertions on double values.
     *
     * @param actual the actual value of the variable
     */
    public static DoubleAssertionInterface assertThat(double actual) {
        return (DoubleAssertionInterface) currentAssertion(s -> new DoubleAssertion(actual));
    }


    /**
     * Returns a FloatAssertion object for performing assertions on float values.
     *
     * @param actual the actual value of the variable
     */
    public static FloatAssertionInterface assertThat(float actual) {
        return (FloatAssertionInterface) currentAssertion(s -> new FloatAssertion(actual));
    }

    /**
     * Returns a StringAssertion object for performing assertions on String values.
     *
     * @param actual the actual value of the variable
     */
    public static StringAssertion assertThat(String actual) {
        return (StringAssertion) currentAssertion(s -> new StringAssertion(actual));
    }

    /**
     * Returns a CollectionAssertion object for performing assertions on Collection values.
     *
     * @param actual the actual value of the variable
     */
    public static <T> CollectionAssertion<?, Collection<? extends T>> assertThat(Collection<?> actual) {
        return (CollectionAssertion) currentAssertion(s -> new CollectionAssertion(actual));
    }

    /**
     * Returns an ArrayAssertion object for performing assertions on an array of values.
     *
     * @param actual the array
     */
    public static ArrayAssertion assertThat(Object[] actual) {
        return (ArrayAssertion) currentAssertion(s -> new ArrayAssertion(actual));
    }

    /**
     * Returns an ObjectAssertion object for performing assertions on Object values.
     *
     * @param actual the actual value of the variable
     */
    public static <T> ObjectAssertion<?, T> assertThat(Object actual) {
        return (ObjectAssertion) currentAssertion(s -> new ObjectAssertion(actual));
    }

    /**
     * Return a UnidirectionalAssertion object for performing assertions on UnidirectionalWrapper values.
     *
     * @param actual the actual value
     */
    public static UnidirectionalAssertion<?, UnidirectionalWrapper> assertThat(UnidirectionalWrapper<?> actual) {
        return (UnidirectionalAssertion) currentAssertion(s -> new UnidirectionalAssertion(actual));
    }

    /**
     * Return a BidirectionalAssertion object for performing assertions on BidirectionalWrapper values.
     *
     * @param actual the actual value
     */
    public static BidirectionalAssertion<?, BidirectionalWrapper> assertThat(BidirectionalWrapper<?> actual) {
        return (BidirectionalAssertion) currentAssertion(s -> new BidirectionalAssertion(actual));
    }

    /**
     * Return a FileAssertion object for performing assertions on File values.
     *
     * @param actual the actual value
     */
    public static FileAssertion assertThat(File actual) {
        return (FileAssertion) currentAssertion(s -> new FileAssertion(actual));
    }

    static private class NullInvariant implements Invariant {

        @Override
        public boolean test(Object obj) {
            return false;
        }
    }

    static private class NullAssertion implements BooleanAssertionInterface, IntAssertionInterface,
            LongAssertionInterface, DoubleAssertionInterface, FloatAssertionInterface {

        @Override
        public String message() {
            return "";
        }

        @Override
        public boolean check() {
            return false;
        }

        @Override
        public BooleanAssertionInterface isTrue() {
            return null;
        }

        @Override
        public BooleanAssertionInterface isFalse() {
            return null;
        }

        @Override
        public IntAssertionInterface isEqualTo(int expected) {
            return null;
        }

        @Override
        public IntAssertionInterface isNotEqualTo(int expected) {
            return null;
        }

        @Override
        public IntAssertionInterface isGreaterThan(int other) {
            return null;
        }

        @Override
        public IntAssertionInterface isLessThan(int other) {
            return null;
        }

        @Override
        public IntAssertionInterface isGreaterOrEqualTo(int other) {
            return null;
        }

        @Override
        public IntAssertionInterface isLessOrEqualTo(int other) {
            return null;
        }

        @Override
        public IntAssertionInterface isIn(int bound1, int bound2) {
            return null;
        }

        @Override
        public IntAssertionInterface isNotIn(int bound1, int bound2) {
            return null;
        }

        @Override
        public LongAssertionInterface isEqualTo(long expected) {
            return null;
        }

        @Override
        public LongAssertionInterface isNotEqualTo(long expected) {
            return null;
        }

        @Override
        public LongAssertionInterface isGreaterThan(long other) {
            return null;
        }

        @Override
        public LongAssertionInterface isLessThan(long other) {
            return null;
        }

        @Override
        public LongAssertionInterface isGreaterOrEqualThan(long other) {
            return null;
        }

        @Override
        public LongAssertionInterface isLessOrEqualThan(long other) {
            return null;
        }

        @Override
        public LongAssertionInterface isIn(long bound1, long bound2) {
            return null;
        }

        @Override
        public LongAssertionInterface isNotIn(long bound1, long bound2) {
            return null;
        }

        @Override
        public DoubleAssertionInterface usingToleranceOf(double tolerance) {
            return null;
        }

        @Override
        public DoubleAssertionInterface isEqualTo(double expected) {
            return null;
        }

        @Override
        public DoubleAssertionInterface isNotEqualTo(double expected) {
            return null;
        }

        @Override
        public DoubleAssertionInterface isGreaterThan(double other) {
            return null;
        }

        @Override
        public DoubleAssertionInterface isLessThan(double other) {
            return null;
        }

        @Override
        public DoubleAssertionInterface isGreaterOrEqualTo(double other) {
            return null;
        }

        @Override
        public DoubleAssertionInterface isLessOrEqualTo(double other) {
            return null;
        }

        @Override
        public DoubleAssertionInterface isIn(double bound1, double bound2) {
            return null;
        }

        @Override
        public DoubleAssertionInterface isNotIn(double bound1, double bound2) {
            return null;
        }

        @Override
        public DoubleAssertionInterface isNegative() {
            return null;
        }

        @Override
        public DoubleAssertionInterface isNotNegative() {
            return null;
        }

        @Override
        public DoubleAssertionInterface isNaN() {
            return null;
        }

        @Override
        public DoubleAssertionInterface isNotNaN() {
            return null;
        }

        @Override
        public DoubleAssertionInterface isNotZero() {
            return null;
        }

        @Override
        public DoubleAssertionInterface isZero() {
            return null;
        }

        @Override
        public DoubleAssertionInterface isInfinite() {
            return null;
        }

        @Override
        public DoubleAssertionInterface isNotInfinite() {
            return null;
        }

        @Override
        public double getTolerance() {
            return 0;
        }

        @Override
        public FloatAssertionInterface usingToleranceOf(float tolerance) {
            return null;
        }

        @Override
        public FloatAssertionInterface isEqualTo(float expected) {
            return null;
        }

        @Override
        public FloatAssertionInterface isNotEqualTo(float expected) {
            return null;
        }

        @Override
        public FloatAssertionInterface isGreaterThan(float other) {
            return null;
        }

        @Override
        public FloatAssertionInterface isLessThan(float other) {
            return null;
        }

        @Override
        public FloatAssertionInterface isGreaterOrEqualTo(float other) {
            return null;
        }

        @Override
        public FloatAssertionInterface isLessOrEqualTo(float other) {
            return null;
        }

        @Override
        public FloatAssertionInterface isIn(float bound1, float bound2) {
            return null;
        }

        @Override
        public FloatAssertionInterface isNotIn(float bound1, float bound2) {
            return null;
        }
    }

}
