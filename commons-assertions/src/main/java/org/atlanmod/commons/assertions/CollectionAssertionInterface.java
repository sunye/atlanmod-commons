package org.atlanmod.commons.assertions;

import java.util.Collection;

public interface CollectionAssertionInterface<Myself extends CollectionAssertionInterface, T extends Collection> extends ObjectAssertionInterface {

    public Myself contains(Object element);
    public Myself doesNotContain(Object  element);
    public Myself contains(Collection<?> collection);
    public Myself doesNotContain(Collection<?> collection);
    public Myself isEmpty();
    public Myself isNotEmpty();
}
