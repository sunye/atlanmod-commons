package org.atlanmod.commons.modeling.core.mutable;

/**
 * Provides mutable access to a store value.
 *
 * @param <T>
 */
public interface Mutable<T> {

    /**
     * Gets the value of this mutable.
     *
     * @return the store value
     */
    T get();

    /**
     * Sets the value of this mutable
     *
     * @param newValue the new value to store
     */
    void set(T newValue);
}
