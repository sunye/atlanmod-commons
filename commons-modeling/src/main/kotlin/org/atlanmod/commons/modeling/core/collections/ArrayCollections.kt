package org.atlanmod.commons.modeling.core.collections

import org.atlanmod.commons.modeling.core.OCLAny

object ArrayCollections : Collections {

    override fun <E : OCLAny<E>> newSet(contents: Array<E>): Set<E> {
        return ArraySet<E>(contents);
    }

    override fun <E : OCLAny<E>> newSequence(contents: Array<E>): Sequence<E> {
        return ArraySequence<E>(contents);
    }

    override fun <E : OCLAny<E>> newOrderedSet(contents: Array<E>): OrderedSet<E> {
        return ArrayOrderedSet<E>(contents);
    }

    override fun <E : OCLAny<E>> newBag(contents: Array<E>): Bag<E> {
        return ArrayBag<E>(contents);
    }
}