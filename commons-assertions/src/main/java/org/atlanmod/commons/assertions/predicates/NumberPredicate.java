package org.atlanmod.commons.assertions.predicates;

public interface NumberPredicate<Myself extends NumberPredicate> extends Predicate<Myself> {

    /**
     * Assert that actual value is zero
     */
    Myself isZero();

    /**
     * Assert that actual value is positive
     */
    Myself isPositive();

    /**
     * Assert that actual value is negative
     */
    Myself isNegative();
}
