package org.atlanmod.commons.modeling.core.mutable

class MutableBoolean : Comparable<MutableBoolean>, Mutable<Boolean> {
    /**
     * Checks whether the current value of the stored boolean is `true`.
     *
     * @return `true` if the stored boolean is `true`, `false` otherwise.
     */
    var isTrue: Boolean = false
        private set

    /**
     * Sets the value of the stored boolean
     *
     * @param newValue the new value to store
     */
    fun fromPrimitive(newValue: Boolean) {
        this.isTrue = newValue
    }

    /** Sets the value of the stored boolean to false  */
    fun setFalse() {
        this.isTrue = false
    }

    /** Sets the value of the stored boolean to true  */
    fun setTrue() {
        this.isTrue = true
    }

    /**
     * Toggles the value of the store boolean
     */
    fun toggle() {
        this.isTrue = !isTrue
    }

    /**
     * Gets the value of the stored boolean
     *
     * @return the stored boolean
     */
    fun toPrimitive(): Boolean {
        return this.isTrue
    }

    val isFalse: Boolean
        /**
         * Checks whether the current value of the stored boolean is `false`.
         *
         * @return `true` if the stored boolean is `false`, `false` otherwise.
         */
        get() = !this.isTrue

    override fun get(): Boolean {
        return this.isTrue
    }

    override fun set(newValue: Boolean) {
        this.isTrue = newValue
    }

    override fun compareTo(other: MutableBoolean): Int {
        return java.lang.Boolean.compare(this.isTrue, other.isTrue)
    }
}
