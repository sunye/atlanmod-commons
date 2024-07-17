package org.atlanmod.commons.modeling.core.mutable

import org.atlanmod.commons.modeling.core.types.MutableNumber
import java.util.*

/**
 * A mutable float wrapper.
 */
class MutableFloat
/**
 * Constructs a new MutableFloat
 */
    () : MutableNumber<MutableFloat, Float>() {
    private var value = 0f

    /**
     * Constructs a new MutableFloat and stores the specified value.
     *
     * @param newValue the initial value
     */
    constructor(newValue: Float) : this() {
        this.value = newValue
    }

    /**
     * Sets the value of the stored float
     *
     * @param newValue the new value to store
     */
    fun fromPrimitive(newValue: Float) {
        this.value = newValue
    }

    /**
     * Gets the value of the stored float
     *
     * @return the stored float
     */
    fun toPrimitive(): Float {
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
    fun incrementAndGet(): Float {
        value++
        return this.value
    }

    val andIncrement: Float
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
    fun decrementAndGet(): Float {
        value--
        return this.value
    }

    val andDecrement: Float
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
        if (other !is MutableFloat) return false

        return value == other.value
    }

    override fun hashCode(): Int {
        return Objects.hash(value)
    }

    override fun get(): Float {
        return this.value
    }

    override fun set(newValue: Float) {
        this.value = newValue
    }

    override fun compareTo(other: MutableFloat): Int {
        return java.lang.Float.compare(value, other.value)
    }

    override fun toInt(): Int {
        return value.toInt()
    }

    override fun toLong(): Long {
        return value.toLong()
    }

    override fun toDouble(): Double {
        return value.toDouble()
    }

    override fun toFloat(): Float {
        return value
    }

    override fun toByte(): Byte {
        return value.toInt().toByte()
    }

    override fun toShort(): Short {
        return value.toInt().toShort()
    }
}
