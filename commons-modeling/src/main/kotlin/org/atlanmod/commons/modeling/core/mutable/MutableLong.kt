package org.atlanmod.commons.modeling.core.mutable

import org.atlanmod.commons.modeling.core.types.MutableNumber
import java.util.*

/**
 * A mutable long wrapper.
 */
class MutableLong
/**
 * Constructs a new MutableLong
 */
    () : MutableNumber<MutableLong, Long>() {
    private var value: Long = 0

    /**
     * Constructs a new MutableLong and stores the specified value.
     *
     * @param newValue the initial value
     */
    constructor(newValue: Long) : this() {
        this.value = newValue
    }

    /**
     * Sets the value of the stored long
     *
     * @param newValue the new value to store
     */
    fun fromPrimitive(newValue: Long) {
        this.value = newValue
    }

    /**
     * Gets the value of the stored long
     *
     * @return the stored long
     */
    fun toPrimitive(): Long {
        return this.value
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
    fun incrementAndGet(): Long {
        value++
        return this.value
    }

    val andIncrement: Long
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
    fun decrementAndGet(): Long {
        value--
        return this.value
    }

    val andDecrement: Long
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
        if (other !is MutableLong) return false

        return value == other.value
    }

    override fun hashCode(): Int {
        return Objects.hash(value)
    }

    override fun get(): Long {
        return this.value
    }

    override fun set(newValue: Long) {
    }

    override fun compareTo(other: MutableLong): Int {
        return java.lang.Long.compare(value, other.value)
    }

    override fun toInt(): Int {
        return value.toInt()
    }

    override fun toLong(): Long {
        return value
    }

    override fun toFloat(): Float {
        return value.toFloat()
    }

    override fun toDouble(): Double {
        return value.toDouble()
    }

    override fun toByte(): Byte {
        return value.toByte()
    }

    override fun toShort(): Short {
        return value.toShort()
    }
}
