package org.atlanmod.commons.modeling.core.property;

import org.atlanmod.commons.modeling.core.Any;

public interface SingleProperty<T> extends Property {

    /**
     * Returns the value of this property
     *
     * @return the value of this property
     */
    T get();
}
