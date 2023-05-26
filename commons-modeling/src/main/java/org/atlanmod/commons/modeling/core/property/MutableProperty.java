package org.atlanmod.commons.modeling.core.property;


public interface MutableProperty<T> extends SingleProperty<T> {

    void set(T newValue);
}
