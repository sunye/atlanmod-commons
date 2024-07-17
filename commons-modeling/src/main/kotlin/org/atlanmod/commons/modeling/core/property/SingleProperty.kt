package org.atlanmod.commons.modeling.core.property

interface SingleProperty<T> : Property {
    /**
     * Returns the value of this property
     *
     * @return the value of this property
     */
    fun get(): T
}
