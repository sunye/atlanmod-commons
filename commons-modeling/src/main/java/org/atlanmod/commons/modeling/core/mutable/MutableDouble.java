package org.atlanmod.commons.modeling.core.mutable;

import org.atlanmod.commons.modeling.core.types.MutableNumber;

import javax.annotation.Nonnull;
import java.util.Objects;

/**
 * A mutable double wrapper.
 */
public class MutableDouble extends MutableNumber<MutableDouble, Double> {

    private double value;

    /**
     * Constructs a new MutableDouble
     */
    public MutableDouble() {
        super();
    }

    /**
     * Constructs a new MutableDouble and stores the specified value.
     *
     * @param newValue the initial value
     */
    public MutableDouble(double newValue) {
        this();
        this.value = newValue;
    }

    /**
     * Sets the value of the stored double
     *
     * @param newValue the new value to store
     */
    public void fromPrimitive(double newValue) {
        this.value = newValue;
    }

    /**
     * Gets the value of the stored double
     *
     * @return the stored double
     */
    public double toPrimitive() {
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
    public double incrementAndGet() {
        this.value++;
        return this.value;
    }

    /**
     * Increments by 1 the stored value and gets the previous stored value
     *
     * @return the store valued prior to the increment
     */
    public double getAndIncrement() {
        double oldValue = this.value;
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
    public double decrementAndGet() {
        this.value--;
        return this.value;
    }

    /**
     * Decrements by 1 the stored value and gets the previous stored value
     *
     * @return the store valued prior to the increment
     */
    public double getAndDecrement() {
        double oldValue = this.value;
        this.value--;
        return oldValue;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof MutableDouble)) return false;

        MutableDouble that = (MutableDouble) other;

        return value == that.value;
    }

    @Override
    public int hashCode() {
        return Objects.hash(value);
    }

    @Override
    public Double get() {
        return Double.valueOf(this.value);
    }

    @Override
    public void set(Double newValue) {
        this.value = newValue;
    }

    @Override
    public int compareTo(@Nonnull MutableDouble other) {
        return Double.compare(value, other.value);
    }

    @Override
    public int intValue() {
        return (int)value;
    }

    @Override
    public long longValue() {
        return (long) value;
    }

    @Override
    public float floatValue() {
        return (float) value;
    }

    @Override
    public double doubleValue() {
        return value;
    }
}
