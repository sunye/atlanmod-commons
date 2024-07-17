package org.atlanmod.commons.modeling.core.mutable

import org.atlanmod.commons.modeling.core.types.MutableNumber

/**
 * A mutable int wrapper.
 */
class MutableInt
/**
 * Constructs a new MutableInteger
 */
    () : MutableNumber<MutableInt, Int>() {
    private var value = 0

    /**
     * Constructs a new MutableInteger and stores the specified value.
     *
     * @param newValue the initial value
     */
    constructor(newValue: Int) : this() {
        this.value = newValue
    }

    /**
     * Sets the value of the stored int
     *
     * @param newValue the new value to store
     */
    fun fromPrimitive(newValue: Int) {
        this.value = newValue
    }

    /**
     * Gets the value of the stored int
     *
     * @return the stored int
     */
    fun toPrimitive(): Int {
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
    fun incrementAndGet(): Int {
        value++
        return this.value
    }

    val andIncrement: Int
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
    fun decrementAndGet(): Int {
        value--
        return this.value
    }

    val andDecrement: Int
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
        if (other !is MutableInt) return false

        return value == other.value
    }

    override fun hashCode(): Int {
        return value
    }

    override fun get(): Int {
        return this.value
    }

    override fun set(newValue: Int) {
        this.value = newValue
    }

    override fun compareTo(other: MutableInt): Int {
        return Integer.compare(value, other.value)
    }

    override fun toInt(): Int {
        return value
    }

    override fun toLong(): Long {
        return value.toLong()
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


