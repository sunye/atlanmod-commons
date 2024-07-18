package org.atlanmod.commons.modeling.core.mutable

import org.atlanmod.commons.Guards
import org.atlanmod.commons.modeling.core.types.PrimitiveType

class MutableString : Mutable<String>, PrimitiveType {
    private var value: String;

    constructor(value: String) {
        this.value = value
    }

    override fun get(): String {
        return value
    }

    override fun set(newValue: String) {
        value = newValue
    }
}
