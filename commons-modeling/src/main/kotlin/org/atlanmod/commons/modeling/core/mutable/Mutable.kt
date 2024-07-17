package org.atlanmod.commons.modeling.core.mutable

/**
 * Provides mutable access to a store value.
 *
 * @param <T>
</T> */
interface Mutable<T> {
    /**
     * Gets the value of this mutable.
     *
     * @return the store value
     */
    fun get(): T

    /**
     * Sets the value of this mutable
     *
     * @param newValue the new value to store
     */
    fun set(newValue: T)
}
