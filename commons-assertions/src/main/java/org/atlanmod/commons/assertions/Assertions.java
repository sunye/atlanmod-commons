package org.atlanmod.commons.assertions;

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

        return isActive ?  obj -> predicate.test(obj) : NULL_INVARIANT;

    }

    static private class NullInvariant implements Invariant {

        @Override
        public boolean test(Object obj) {
            return false;
        }
    }

}
