package org.atlanmod.commons.modeling.core.mutable

import org.atlanmod.commons.modeling.core.types.MutableNumber
import java.util.*

/**
 * A mutable double wrapper.
 */
class MutableDouble
/**
 * Constructs a new MutableDouble
 */
    () : MutableNumber<MutableDouble, Double>() {
    private var value = 0.0

    /**
     * Constructs a new MutableDouble and stores the specified value.
     *
     * @param newValue the initial value
     */
    constructor(newValue: Double) : this() {
        this.value = newValue
    }

    /**
     * Sets the value of the stored double
     *
     * @param newValue the new value to store
     */
    fun fromPrimitive(newValue: Double) {
        this.value = newValue
    }

    /**
     * Gets the value of the stored double
     *
     * @return the stored double
     */
    fun toPrimitive(): Double {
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
    fun incrementAndGet(): Double {
        value++
        return this.value
    }

    val andIncrement: Double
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
    fun decrementAndGet(): Double {
        value--
        return this.value
    }

    val andDecrement: Double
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
        if (other !is MutableDouble) return false

        return value == other.value
    }

    override fun hashCode(): Int {
        return Objects.hash(value)
    }

    override fun toByte(): Byte {
        return value.toInt().toByte()
    }

    override fun get(): Double {
        return this.value
    }

    override fun set(newValue: Double) {
        this.value = newValue
    }

    override fun compareTo(other: MutableDouble): Int {
        return java.lang.Double.compare(value, other.value)
    }

    override fun toInt(): Int {
        return value.toInt()
    }

    override fun toLong(): Long {
        return value.toLong()
    }

    override fun toShort(): Short {
        return value.toInt().toShort()
    }

    override fun toFloat(): Float {
        return value.toFloat()
    }

    override fun toDouble(): Double {
        return value
    }
}
