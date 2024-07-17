package org.atlanmod.commons.modeling.core.mutable

import org.atlanmod.commons.modeling.core.types.MutableNumber

/**
 * A mutable wrapper for short numbers.
 */
class MutableShort
/**
 * Constructs a new MutableShort
 */
    () : MutableNumber<MutableShort, Short>() {
    private var value: Short = 0

    /**
     * Constructs a new MutableShort and stores the specified value.
     *
     * @param newValue the initial value
     */
    constructor(newValue: Short) : this() {
        this.value = newValue
    }

    /**
     * Sets the value of the stored short
     *
     * @param newValue the new value to store
     */
    fun fromPrimitive(newValue: Short) {
        this.value = newValue
    }

    /**
     * Gets the value of the stored short
     *
     * @return the stored short
     */
    fun toPrimitive(): Int {
        return value.toInt()
    }

    /**
     * Increments by 1 the stored value
     */
    fun increment() {
        value++
    }

    /**
     * Increments by 1 the stored value and gets the new value
     *
     * @return the stored value, after it is incremented
     */
    fun incrementAndGet(): Short {
        value++
        return this.value
    }

    val andIncrement: Short
        /**
         * Increments by 1 the stored value and gets the previous stored value
         *
         * @return the store valued prior to the increment
         */
        get() {
            val oldValue = this.value
            value++
            return oldValue
        }

    /**
     * Decrements by 1 the stored value
     */
    fun decrement() {
        value--
    }

    /**
     * Decrements by 1 the stored value and gets the new value
     *
     * @return the stored value, after it is decremented
     */
    fun decrementAndGet(): Short {
        value--
        return this.value
    }

    val andDecrement: Short
        /**
         * Decrements by 1 the stored value and gets the previous stored value
         *
         * @return the store valued prior to the increment
         */
        get() {
            val oldValue = this.value
            value--
            return oldValue
        }

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is MutableShort) return false

        return value == other.value
    }

    override fun hashCode(): Int {
        return value.toInt()
    }

    override fun toByte(): Byte {
        return value.toByte()
    }

    override fun get(): Short {
        return this.value
    }

    override fun set(newValue: Short) {
    }

    override fun compareTo(other: MutableShort): Int {
        return java.lang.Short.compare(value, other.value)
    }

    override fun toInt(): Int {
        return value.toInt()
    }

    override fun toLong(): Long {
        return value.toLong()
    }

    override fun toShort(): Short {
        return value
    }

    override fun toFloat(): Float {
        return value.toFloat()
    }

    override fun toDouble(): Double {
        return value.toDouble()
    }
}
