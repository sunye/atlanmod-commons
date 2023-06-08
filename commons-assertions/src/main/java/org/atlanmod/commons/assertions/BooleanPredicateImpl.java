/*
 * Copyright (c) 2017-23 Atlanmod.
 *
 * All rights reserved. This program and the accompanying materials are made
 * available under the terms of the Eclipse Public License v2.0 which accompanies
 * this distribution, and is available at https://www.eclipse.org/legal/epl-2.0/
 */

package org.atlanmod.commons.assertions;

import org.atlanmod.commons.assertions.predicates.BooleanPredicate;

/**
 * The BooleanPredicateImpl class provides a set of methods for performing assertions on boolean values.
 * Assertions are used to check that certain conditions are met during the execution of a program.
 */
public class BooleanPredicateImpl extends AbstractPredicate implements BooleanPredicate {

    /**
     * The actual value of the boolean variable being asserted.
     */
    private final boolean expression;

    /**
     * Constructs a new BooleanPredicateImpl object with the specified actual value.
     *
     * @param actual the actual value of the boolean variable being asserted
     */
    BooleanPredicateImpl(boolean actual) {
        expression = actual;
    }

    /**
     * Asserts that the actual value is true.
     */
    @Override
    public BooleanPredicateImpl isTrue() {
        if (!expression) {
            check = false;
            message += String.format(PATTERN, expression, true, "");
        }

        return this;
    }

    /**
     * Asserts that the actual value is false.
     */
    @Override
    public BooleanPredicateImpl isFalse() {
        if (expression) {
            check = false;
            message += String.format(PATTERN, expression, false, "");
        }

        return this;
    }
}