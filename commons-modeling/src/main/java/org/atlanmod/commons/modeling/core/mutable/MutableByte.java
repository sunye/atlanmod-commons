package org.atlanmod.commons.modeling.core.mutable;

import org.atlanmod.commons.modeling.core.types.MutableNumber;

import javax.annotation.Nonnull;
import java.util.Objects;

/**
 * A mutable byte wrapper.
 */
public class MutableByte extends MutableNumber<MutableByte, Byte> {

    private byte value;

    /**
     * Constructs a new MutableByte
     */
    public MutableByte() {
        super();
    }

    /**
     * Constructs a new MutableByte and stores the specified value.
     *
     * @param newValue the initial value
     */
    public MutableByte(byte newValue) {
        this();
        this.value = newValue;
    }

    /**
     * Sets the value of the stored byte
     *
     * @param newValue the new value to store
     */
    public void fromPrimitive(byte newValue) {
        this.value = newValue;
    }

    /**
     * Gets the value of the stored byte
     *
     * @return the stored byte
     */
    public byte toPrimitive() {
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
    public byte incrementAndGet() {
        this.value++;
        return this.value;
    }

    /**
     * Increments by 1 the stored value and gets the previous stored value
     *
     * @return the store valued prior to the increment
     */
    public byte getAndIncrement() {
        byte oldValue = this.value;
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
    public byte decrementAndGet() {
        this.value--;
        return this.value;
    }

    /**
     * Decrements by 1 the stored value and gets the previous stored value
     *
     * @return the store valued prior to the increment
     */
    public byte getAndDecrement() {
        byte oldValue = this.value;
        this.value--;
        return oldValue;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof MutableByte)) return false;

        MutableByte that = (MutableByte) other;

        return value == that.value;
    }

    @Override
    public int hashCode() {
        return Objects.hash(value);
    }

    @Override
    public Byte get() {
        return Byte.valueOf(this.value);
    }

    @Override
    public void set(Byte newValue) {
        this.value = newValue;
    }

    @Override
    public int compareTo(@Nonnull MutableByte other) {
        return Byte.compare(value, other.value);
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
