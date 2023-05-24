package org.atlanmod.commons.modeling.core.association;

import org.atlanmod.commons.modeling.core.Any;

import java.util.Iterator;

public interface ReferenceToMany<TARGET extends Any<TARGET>> extends Reference<TARGET> {

    void add(TARGET reference);
    void remove(TARGET reference);
    boolean contains(TARGET reference);
    Iterator<TARGET> iterator();

}
