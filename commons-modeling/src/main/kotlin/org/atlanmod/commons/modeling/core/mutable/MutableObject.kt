package org.atlanmod.commons.modeling.core.mutable

import java.util.*

class MutableObject<T> (var value: T) : Mutable<T> {

    override fun get(): T {
        return this.value
    }

    override fun set(newValue: T) {
        this.value = newValue
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is MutableObject<*>) return false

        return value === other.value
    }

    override fun hashCode(): Int {
        return Objects.hash(value)
    }
}
