/*
 * Copyright (c) 2017-23 Atlanmod.
 *
 * All rights reserved. This program and the accompanying materials are made
 * available under the terms of the Eclipse Public License v2.0 which accompanies
 * this distribution, and is available at https://www.eclipse.org/legal/epl-2.0/
 */

package org.atlanmod.commons.assertions;

/**
 * An interface that provides assertion methods for objects.
 *
 * @param <Myself> the type of the subclass that extends ObjectAssertionInterface
 * @param <T>      the type of the object being asserted
 */
public interface ObjectAssertionInterface<Myself extends ObjectAssertionInterface, T> extends AssertionInterface {

    /**
     * Checks if the assertion is true.
     *
     * @return true if the assertion is true, false otherwise
     */
    @Override
    boolean check();

    /**
     * Asserts that the actual value is not null.
     *
     */
    Myself isNotNull();

    /**
     * Asserts that the actual value is null.
     *
     */
    Myself isNull();

    /**
     * Asserts that the actual value is an instance of the specified class.
     *
     * @param expected the expected class
     */
    Myself isInstanceOf(Class<T> expected);

    /**
     * Asserts that the actual value is the same instance as the specified object.
     *
     * @param other the expected object
     */
    Myself isSameInstanceAs(T other);

    /**
     * Asserts that the actual value is equal to the specified object.
     *
     * @param expected the expected object
     */
    Myself isEqualTo(T expected);

    /**
     * Asserts that the actual value is not equal to the specified object.
     *
     * @param expected the expected object
     */
    Myself isNotEqualTo(T expected);

}