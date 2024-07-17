package org.atlanmod.commons.modeling.core.mutable

import org.atlanmod.commons.modeling.core.types.MutableNumber
import java.util.*

/**
 * A mutable byte wrapper.
 */
class MutableByte
/**
 * Constructs a new MutableByte
 */
    () : MutableNumber<MutableByte, Byte>() {
    private var value: Byte = 0

    /**
     * Constructs a new MutableByte and stores the specified value.
     *
     * @param newValue the initial value
     */
    constructor(newValue: Byte) : this() {
        this.value = newValue
    }

    /**
     * Sets the value of the stored byte
     *
     * @param newValue the new value to store
     */
    fun fromPrimitive(newValue: Byte) {
        this.value = newValue
    }

    /**
     * Gets the value of the stored byte
     *
     * @return the stored byte
     */
    fun toPrimitive(): Byte {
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
    fun incrementAndGet(): Byte {
        value++
        return this.value
    }

    val andIncrement: Byte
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
    fun decrementAndGet(): Byte {
        value--
        return this.value
    }

    val andDecrement: Byte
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
        if (other !is MutableByte) return false

        return value == other.value
    }

    override fun hashCode(): Int {
        return Objects.hash(value)
    }

    override fun toByte(): Byte {
        return  value
    }

    override fun get(): Byte {
        return this.value
    }

    override fun set(newValue: Byte) {
        this.value = newValue
    }

    override fun compareTo(other: MutableByte): Int {
        return java.lang.Byte.compare(value, other.value)
    }

    override fun toInt(): Int {
        return value.toInt()
    }

    override fun toLong(): Long {
        return value.toLong()
    }

    override fun toShort(): Short {
       return value.toShort()
    }

    override fun toFloat(): Float {
        return value.toFloat()
    }

    override fun toDouble(): Double {
        return value.toDouble()
    }
}
