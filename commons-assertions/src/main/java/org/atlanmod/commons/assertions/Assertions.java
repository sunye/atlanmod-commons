/*
 * Copyright (c) 2017-23 Atlanmod.
 *
 * All rights reserved. This program and the accompanying materials are made
 * available under the terms of the Eclipse Public License v2.0 which accompanies
 * this distribution, and is available at https://www.eclipse.org/legal/epl-2.0/
 */

package org.atlanmod.commons.assertions;

import org.atlanmod.commons.assertions.predicates.*;

import java.io.File;
import java.util.Collection;
import java.util.Date;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.function.Function;

public final class Assertions {

    /**
     * A map of AbstractPredicate objects associated with each thread.
     */
    private static final ConcurrentMap<Thread, Predicate> assertions = new ConcurrentHashMap<>();

    /**
     * Ensure that assertions are enabled using {@code -ea} flag in the JVM
     */
    public static boolean isActive = false;
    public final static Invariant NULL_INVARIANT = new NullInvariant();
    public final static NullPredicate NULL_ASSERTION = new NullPredicate();

    static {
        assert (Assertions.isActive = true);
    }

    public static <T> Invariant<T> createInv(java.util.function.Predicate<T> predicate) {
        return isActive ? obj -> predicate.test(obj) : NULL_INVARIANT;
    }

    static void removeCurrentAssertion() {
        assertions.remove(Thread.currentThread());
    }

    private static Predicate currentAssertion(Function<Thread, ? extends Predicate> mappingFunction) {
        if (!isActive) return NULL_ASSERTION;

        Thread current = Thread.currentThread();
        Predicate predicate = mappingFunction.apply(current);
        assertions.put(current, predicate);

        return predicate;
    }

    public static String message() {
        Predicate current = assertions.getOrDefault(Thread.currentThread(), NULL_ASSERTION);
        return current.toString();
    }

    /**
     * Returns a BooleanPredicateImpl object for performing assertions on boolean values.
     *
     * @param actual the actual value of the variable
     */
    public static BooleanPredicateImpl assertThat(boolean actual) {
        return (BooleanPredicateImpl) currentAssertion(s -> new BooleanPredicateImpl(actual));
    }

    /**
     * Returns an IntPredicateImpl object for performing assertions on int values.
     *
     * @param actual the actual value of the variable
     */
    public static IntPredicate assertThat(int actual) {
        return (IntPredicate) currentAssertion(s -> new IntPredicateImpl(actual));
    }

    /**
     * Returns a LongPredicateImpl object for performing assertions on long values.
     *
     * @param actual the actual value of the variable
     */
    public static LongPredicateImpl assertThat(long actual) {
        return (LongPredicateImpl) currentAssertion(s -> new LongPredicateImpl(actual));
    }

    /**
     * Returns a ComparablePredicate object for performing assertions on Comparable values.
     *
     * @param actual the actual value of the variable
     */
    public static ComparablePredicate<?, Comparable> assertThat(Comparable<?> actual) {
        return (ComparablePredicate) currentAssertion(s -> new ComparablePredicate(actual));
    }

    public static DatePredicate assertThat(Date date) {
        return (DatePredicate) currentAssertion(s -> new DatePredicate(date));
    }

    /**
     * Returns a DoublePredicateImpl object for performing assertions on double values.
     *
     * @param actual the actual value of the variable
     */
    public static DoublePredicateImpl assertThat(double actual) {
        return (DoublePredicateImpl) currentAssertion(s -> new DoublePredicateImpl(actual));
    }


    /**
     * Returns a FloatPredicateImpl object for performing assertions on float values.
     *
     * @param actual the actual value of the variable
     */
    public static FloatPredicateImpl assertThat(float actual) {
        return (FloatPredicateImpl) currentAssertion(s -> new FloatPredicateImpl(actual));
    }

    /**
     * Returns a StringPredicate object for performing assertions on String values.
     *
     * @param actual the actual value of the variable
     */
    public static StringPredicate assertThat(String actual) {
        return (StringPredicate) currentAssertion(s -> new StringPredicate(actual));
    }

    /**
     * Returns a CollectionPredicateImpl object for performing assertions on Collection values.
     *
     * @param actual the actual value of the variable
     */
    public static <T> CollectionPredicateImpl<?, Collection<? extends T>> assertThat(Collection<?> actual) {
        return (CollectionPredicateImpl) currentAssertion(s -> new CollectionPredicateImpl(actual));
    }

    /**
     * Returns an ArrayPredicate object for performing assertions on an array of values.
     *
     * @param actual the array
     */
    public static ArrayPredicate assertThat(Object[] actual) {
        return (ArrayPredicate) currentAssertion(s -> new ArrayPredicate(actual));
    }

    /**
     * Returns an ObjectPredicateImpl object for performing assertions on Object values.
     *
     * @param actual the actual value of the variable
     */
    public static <T> ObjectPredicateImpl<?, T> assertThat(Object actual) {
        return (ObjectPredicateImpl) currentAssertion(s -> new ObjectPredicateImpl(actual));
    }

    /**
     * Return a UnidirectionalPredicate object for performing assertions on UnidirectionalWrapper values.
     *
     * @param actual the actual value
     */
    public static UnidirectionalPredicate<?, UnidirectionalWrapper> assertThat(UnidirectionalWrapper<?> actual) {
        return (UnidirectionalPredicate) currentAssertion(s -> new UnidirectionalPredicate(actual));
    }

    /**
     * Return a BidirectionalPredicate object for performing assertions on BidirectionalWrapper values.
     *
     * @param actual the actual value
     */
    public static BidirectionalPredicate<?, BidirectionalWrapper> assertThat(BidirectionalWrapper<?> actual) {
        return (BidirectionalPredicate) currentAssertion(s -> new BidirectionalPredicate(actual));
    }

    /**
     * Return a FilePredicate object for performing assertions on File values.
     *
     * @param actual the actual value
     */
    public static FilePredicate assertThat(File actual) {
        return (FilePredicate) currentAssertion(s -> new FilePredicate(actual));
    }

    static private final class NullInvariant implements Invariant {

        @Override
        public boolean test(Object obj) {
            return false;
        }
    }

    static private final class NullPredicate implements BooleanPredicate, IntPredicate,
            LongPredicate, DoublePredicate, FloatPredicate {

        @Override
        public String toString() {
            return "";
        }

        @Override
        public boolean check() {
            return false;
        }

        @Override
        public Object withMessage(String message) {
            return null;
        }

        @Override
        public BooleanPredicateImpl isTrue() {
            return null;
        }

        @Override
        public BooleanPredicateImpl isFalse() {
            return null;
        }

        @Override
        public IntPredicate isEqualTo(int expected) {
            return null;
        }

        @Override
        public IntPredicate isNotEqualTo(int expected) {
            return null;
        }

        @Override
        public IntPredicate isGreaterThan(int other) {
            return null;
        }

        @Override
        public IntPredicate isLessThan(int other) {
            return null;
        }

        @Override
        public IntPredicate isGreaterOrEqualTo(int other) {
            return null;
        }

        @Override
        public IntPredicate isLessOrEqualTo(int other) {
            return null;
        }

        @Override
        public IntPredicate isBetween(int bound1, int bound2) {
            return null;
        }

        @Override
        public IntPredicate isNotBetween(int first, int last) {
            return null;
        }

        @Override
        public LongPredicateImpl isEqualTo(long expected) {
            return null;
        }

        @Override
        public LongPredicateImpl isNotEqualTo(long expected) {
            return null;
        }

        @Override
        public LongPredicateImpl isGreaterThan(long other) {
            return null;
        }

        @Override
        public LongPredicateImpl isLessThan(long other) {
            return null;
        }

        @Override
        public LongPredicateImpl isGreaterOrEqualThan(long other) {
            return null;
        }

        @Override
        public LongPredicateImpl isLessOrEqualThan(long other) {
            return null;
        }

        @Override
        public LongPredicateImpl isIn(long bound1, long bound2) {
            return null;
        }

        @Override
        public LongPredicateImpl isNotIn(long bound1, long bound2) {
            return null;
        }

        @Override
        public DoublePredicateImpl usingToleranceOf(double tolerance) {
            return null;
        }

        @Override
        public DoublePredicateImpl isEqualTo(double expected) {
            return null;
        }

        @Override
        public DoublePredicateImpl isNotEqualTo(double expected) {
            return null;
        }

        @Override
        public DoublePredicateImpl isGreaterThan(double other) {
            return null;
        }

        @Override
        public DoublePredicateImpl isLessThan(double other) {
            return null;
        }

        @Override
        public DoublePredicateImpl isGreaterOrEqualTo(double other) {
            return null;
        }

        @Override
        public DoublePredicateImpl isLessOrEqualTo(double other) {
            return null;
        }

        @Override
        public DoublePredicateImpl isIn(double bound1, double bound2) {
            return null;
        }

        @Override
        public DoublePredicateImpl isNotIn(double bound1, double bound2) {
            return null;
        }

        @Override
        public DoublePredicateImpl isNegative() {
            return null;
        }

        public DoublePredicateImpl isNotNegative() {
            return null;
        }

        @Override
        public DoublePredicateImpl isNaN() {
            return null;
        }

        @Override
        public DoublePredicateImpl isNotNaN() {
            return null;
        }

        @Override
        public DoublePredicateImpl isNotZero() {
            return null;
        }

        @Override
        public DoublePredicateImpl isZero() {
            return null;
        }

        @Override
        public NumberPredicate isPositive() {
            return null;
        }

        @Override
        public DoublePredicateImpl isInfinite() {
            return null;
        }

        @Override
        public DoublePredicateImpl isNotInfinite() {
            return null;
        }

        @Override
        public FloatPredicateImpl usingToleranceOf(float tolerance) {
            return null;
        }

        @Override
        public FloatPredicateImpl isEqualTo(float expected) {
            return null;
        }

        @Override
        public FloatPredicateImpl isNotEqualTo(float expected) {
            return null;
        }

        @Override
        public FloatPredicateImpl isGreaterThan(float other) {
            return null;
        }

        @Override
        public FloatPredicateImpl isLessThan(float other) {
            return null;
        }

        @Override
        public FloatPredicateImpl isGreaterOrEqualTo(float other) {
            return null;
        }

        @Override
        public FloatPredicateImpl isLessOrEqualTo(float other) {
            return null;
        }

        @Override
        public FloatPredicateImpl isIn(float bound1, float bound2) {
            return null;
        }

        @Override
        public FloatPredicateImpl isNotIn(float bound1, float bound2) {
            return null;
        }
    }

}
