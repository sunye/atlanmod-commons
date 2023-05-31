package org.atlanmod.commons.modeling.core.mutable;

import org.atlanmod.commons.modeling.core.attribute.MutableAttribute;
import org.atlanmod.commons.modeling.core.types.MutableNumber;

import javax.annotation.Nonnull;

/**
 * A mutable int wrapper.
 */
public class MutableInt extends MutableNumber<MutableInt, Integer> {

    private int value;

    /**
     * Constructs a new MutableInteger
     */
    public MutableInt() {
        super();
    }

    /**
     * Constructs a new MutableInteger and stores the specified value.
     *
     * @param newValue the initial value
     */
    public MutableInt(int newValue) {
        this();
        this.value = newValue;
    }

    /**
     * Sets the value of the stored int
     *
     * @param newValue the new value to store
     */
    public void fromPrimitive(int newValue) {
        this.value = newValue;
    }

    /**
     * Gets the value of the stored int
     *
     * @return the stored int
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
    public int incrementAndGet() {
       this.value++;
       return this.value;
    }

    /**
     * Increments by 1 the stored value and gets the previous stored value
     *
     * @return the store valued prior to the increment
     */
    public int getAndIncrement() {
        int oldValue = this.value;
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
    public int decrementAndGet() {
        this.value--;
        return this.value;
    }

    /**
     * Decrements by 1 the stored value and gets the previous stored value
     *
     * @return the store valued prior to the increment
     */
    public int getAndDecrement() {
        int oldValue = this.value;
        this.value--;
        return oldValue;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof MutableInt)) return false;

        MutableInt that = (MutableInt) other;

        return value == that.value;
    }

    @Override
    public int hashCode() {
        return value;
    }

    @Override
    public Integer get() {
        return this.value;
    }

    @Override
    public void set(Integer newValue) {
        this.value = newValue;
    }

    @Override
    public int compareTo(@Nonnull MutableInt other) {
        return Integer.compare(value, other.value);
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


