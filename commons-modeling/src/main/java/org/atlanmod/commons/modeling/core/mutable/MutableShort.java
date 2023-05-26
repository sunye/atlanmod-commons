package org.atlanmod.commons.modeling.core.mutable;

import org.atlanmod.commons.modeling.core.types.MutableNumber;

import javax.annotation.Nonnull;

/**
 * A mutable wrapper for short numbers.
 */
public class MutableShort extends MutableNumber<MutableShort, Short>{

    private short value;

    /**
     * Constructs a new MutableShort
     */
    public MutableShort() {
        super();
    }

    /**
     * Constructs a new MutableShort and stores the specified value.
     *
     * @param newValue the initial value
     */
    public MutableShort(short newValue) {
        this();
        this.value = newValue;
    }

    /**
     * Sets the value of the stored short
     *
     * @param newValue the new value to store
     */
    public void fromPrimitive(short newValue) {
        this.value = newValue;
    }

    /**
     * Gets the value of the stored short
     *
     * @return the stored short
     */
    public int toPrimitive() {
        return this.value;
    }

    /**
     * Increments by 1 the stored value
     */
    public void increment() {
        this.value++;
    }

    /**
     * Increments by 1 the stored value and gets the new value
     *
     * @return the stored value, after it is incremented
     */
    public short incrementAndGet() {
        this.value++;
        return this.value;
    }

    /**
     * Increments by 1 the stored value and gets the previous stored value
     *
     * @return the store valued prior to the increment
     */
    public short getAndIncrement() {
        short oldValue = this.value;
        this.value++;
        return oldValue;
    }

    /**
     * Decrements by 1 the stored value
     */
    public void decrement() {
        this.value--;
    }

    /**
     * Decrements by 1 the stored value and gets the new value
     *
     * @return the stored value, after it is decremented
     */
    public short decrementAndGet() {
        this.value--;
        return this.value;
    }

    /**
     * Decrements by 1 the stored value and gets the previous stored value
     *
     * @return the store valued prior to the increment
     */
    public short getAndDecrement() {
        short oldValue = this.value;
        this.value--;
        return oldValue;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof MutableShort)) return false;

        MutableShort that = (MutableShort) other;

        return value == that.value;
    }

    @Override
    public int hashCode() {
        return value;
    }

    @Override
    public Short get() {
        return Short.valueOf(this.value);
    }

    @Override
    public void set(Short newValue) {
    }

    @Override
    public int compareTo(@Nonnull MutableShort other) {
        return Short.compare(value, other.value);
    }

    @Override
    public int intValue() {
        return value;
    }

    @Override
    public long longValue() {
        return value;
    }

    @Override
    public float floatValue() {
        return value;
    }

    @Override
    public double doubleValue() {
        return value;
    }

}
