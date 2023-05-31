package org.atlanmod.commons.modeling.core.property;

import java.util.Iterator;

public interface MultipleProperty<T> extends Property {
    void add(T value);

    void remove(T value);

    boolean contains(T value);

    Iterator<T> iterator();

    int size();

    boolean isFull();

    boolean isEmpty();
}
