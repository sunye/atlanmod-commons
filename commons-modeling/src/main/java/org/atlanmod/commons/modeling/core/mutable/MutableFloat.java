package org.atlanmod.commons.modeling.core.mutable;

import org.atlanmod.commons.modeling.core.types.MutableNumber;

import javax.annotation.Nonnull;
import java.util.Objects;

/**
 * A mutable float wrapper.
 */
public class MutableFloat extends MutableNumber<MutableFloat, Float> {

    private float value;

    /**
     * Constructs a new MutableFloat
     */
    public MutableFloat() {
        super();
    }

    /**
     * Constructs a new MutableFloat and stores the specified value.
     *
     * @param newValue the initial value
     */
    public MutableFloat(float newValue) {
        this();
        this.value = newValue;
    }

    /**
     * Sets the value of the stored float
     *
     * @param newValue the new value to store
     */
    public void fromPrimitive(float newValue) {
        this.value = newValue;
    }

    /**
     * Gets the value of the stored float
     *
     * @return the stored float
     */
    public float toPrimitive() {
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
    public float incrementAndGet() {
        this.value++;
        return this.value;
    }

    /**
     * Increments by 1 the stored value and gets the previous stored value
     *
     * @return the store valued prior to the increment
     */
    public float getAndIncrement() {
        float oldValue = this.value;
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
    public float decrementAndGet() {
        this.value--;
        return this.value;
    }

    /**
     * Decrements by 1 the stored value and gets the previous stored value
     *
     * @return the store valued prior to the increment
     */
    public float getAndDecrement() {
        float oldValue = this.value;
        this.value--;
        return oldValue;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof MutableFloat)) return false;

        MutableFloat that = (MutableFloat) other;

        return value == that.value;
    }

    @Override
    public int hashCode() {
        return Objects.hash(value);
    }

    @Override
    public Float get() {
        return Float.valueOf(this.value);
    }

    @Override
    public void set(Float newValue) {
        this.value = newValue;
    }

    @Override
    public int compareTo(@Nonnull MutableFloat other) {
        return Float.compare(value, other.value);
    }

    @Override
    public int intValue() {
        return (int) value;
    }

    @Override
    public long longValue() {
        return (long) value;
    }

    @Override
    public double doubleValue() {
        return (double) value;
    }

    @Override
    public float floatValue() {
        return value;
    }
}
