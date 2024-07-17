package org.atlanmod.commons.modeling.core.property

interface MultipleProperty<T> : Property {
    fun add(value: T)

    fun remove(value: T)

    fun contains(value: T): Boolean

    fun iterator(): Iterator<T>

    fun size(): Int

    val isFull: Boolean

    val isEmpty: Boolean
}
