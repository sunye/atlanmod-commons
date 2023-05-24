package org.atlanmod.commons.modeling.core.association;

import org.atlanmod.commons.modeling.core.Any;

public interface Reference<T extends Any<T>> {
    boolean isSet();

    void unset();

}
