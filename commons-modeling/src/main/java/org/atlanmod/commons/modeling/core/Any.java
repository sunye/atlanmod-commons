package org.atlanmod.commons.modeling.core;

import org.atlanmod.commons.modeling.core.collections.Bag;
import org.atlanmod.commons.modeling.core.collections.OrderedSet;
import org.atlanmod.commons.modeling.core.collections.Sequence;
import org.atlanmod.commons.modeling.core.collections.Set;

public interface Any<E extends Any<E>> {

    /**
     * Returns a sequence containing this.
     *
     * @return a Sequence
     */
    Sequence<E> asSequence();

    /**
     * Returns a set containing this.
     *
     * @return a Set
     */
    Set<E> asSet();

    /**
     * Returns a bag containing this.
     *
     * @return a Bag
     */
    Bag<E> asBag();

    /**
     * Returns an OrderedSet containing this.
     *
     * @return an OrderedSet
     */
    OrderedSet<E> asOrderedSet();
}
