package org.atlanmod.commons.modeling.core.association;

import org.atlanmod.commons.modeling.core.Any;

public interface ReferenceToOne<TARGET extends Any<TARGET>> extends Reference<TARGET> {

    void set(TARGET value);

    TARGET get();

    void basicSet(TARGET target);

    void basicUnset();
}
