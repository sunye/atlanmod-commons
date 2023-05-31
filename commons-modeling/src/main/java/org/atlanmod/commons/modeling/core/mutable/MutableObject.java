package org.atlanmod.commons.modeling.core.mutable;

import java.util.Objects;

public class MutableObject<T> implements Mutable<T> {
    private T value;

    @Override
    public T get() {
        return this.value;
    }

    @Override
    public void set(T newValue) {
        this.value = newValue;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof MutableObject)) return false;

        MutableObject that = (MutableObject) other;

        return value == that.value;
    }

    @Override
    public int hashCode() {
        return Objects.hash(value);
    }
}
