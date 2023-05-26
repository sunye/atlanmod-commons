package org.atlanmod.commons.modeling.core.mutable;

import org.atlanmod.commons.modeling.core.types.MutableNumber;

import javax.annotation.Nonnull;
import java.util.Objects;

/**
 * A mutable long wrapper.
 */
public class MutableLong extends MutableNumber<MutableLong, Long> {

    private long value;

    /**
     * Constructs a new MutableLong
     */
    public MutableLong() {
        super();
    }

    /**
     * Constructs a new MutableLong and stores the specified value.
     *
     * @param newValue the initial value
     */
    public MutableLong(long newValue) {
        this();
        this.value = newValue;
    }

    /**
     * Sets the value of the stored long
     *
     * @param newValue the new value to store
     */
    public void fromPrimitive(long newValue) {
        this.value = newValue;
    }

    /**
     * Gets the value of the stored long
     *
     * @return the stored long
     */
    public long toPrimitive() {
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
    public long incrementAndGet() {
        this.value++;
        return this.value;
    }

    /**
     * Increments by 1 the stored value and gets the previous stored value
     *
     * @return the store valued prior to the increment
     */
    public long getAndIncrement() {
        long oldValue = this.value;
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
    public long decrementAndGet() {
        this.value--;
        return this.value;
    }

    /**
     * Decrements by 1 the stored value and gets the previous stored value
     *
     * @return the store valued prior to the increment
     */
    public long getAndDecrement() {
        long oldValue = this.value;
        this.value--;
        return oldValue;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof MutableLong)) return false;

        MutableLong that = (MutableLong) other;

        return value == that.value;
    }

    @Override
    public int hashCode() {
        return Objects.hash(value);
    }

    @Override
    public Long get() {
        return Long.valueOf(this.value);
    }

    @Override
    public void set(Long newValue) {
    }

    @Override
    public int compareTo(@Nonnull MutableLong other) {
        return Long.compare(value, other.value);
    }

    @Override
    public int intValue() {
        return (int) value;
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
