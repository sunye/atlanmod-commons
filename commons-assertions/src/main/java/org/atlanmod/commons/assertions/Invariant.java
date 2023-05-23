package org.atlanmod.commons.assertions;

public interface Invariant<T> {
    boolean test(T obj);
}
