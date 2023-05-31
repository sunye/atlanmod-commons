/*
 * Copyright (c) 2017-23 Atlanmod.
 *
 * All rights reserved. This program and the accompanying materials are made
 * available under the terms of the Eclipse Public License v2.0 which accompanies
 * this distribution, and is available at https://www.eclipse.org/legal/epl-2.0/
 */

package org.atlanmod.commons.assertions;

import java.util.function.Predicate;

public class Assertions {
    /**
     * Indicates whether assertions are enabled or not.
     * <p>
     * Assertions must be enabled using the {@code -ea} flag in the JVM.
     */
    public static boolean isActive = false;

    /**
     * An invariant that always returns false.
     * <p>
     * This invariant is used when assertions are disabled.
     */
    public static Invariant NULL_INVARIANT = new NullInvariant();

    static {
        // Ensure that assertions are enabled
        assert (Assertions.isActive = true);
    }

    /**
     * Creates an invariant from a predicate.
     * <p>
     * If assertions are enabled, the invariant will test the predicate on the given object.
     * If assertions are disabled, the invariant will always return false.
     *
     * @param predicate the predicate to create the invariant from
     * @param <T>       the type of the object to test the invariant on
     * @return an invariant that tests the predicate on the given object
     */
    public static <T> Invariant<T> createInv(Predicate<T> predicate) {
        return isActive ? obj -> predicate.test(obj) : NULL_INVARIANT;
    }

    /**
     * An invariant that always returns false.
     * <p>
     * This invariant is used when assertions are disabled.
     */
    static private class NullInvariant implements Invariant {
        @Override
        public boolean test(Object obj) {
            return false;
        }
    }
}
