package org.atlanmod.commons.modeling.core.property


interface MutableProperty<T> : SingleProperty<T> {
    fun set(newValue: T)
}
