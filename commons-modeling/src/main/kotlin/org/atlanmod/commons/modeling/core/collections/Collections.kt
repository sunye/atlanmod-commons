package org.atlanmod.commons.modeling.core.collections

import org.atlanmod.commons.modeling.core.OCLAny

interface Collections {
    fun <E : OCLAny<E>> newSet(contents: Array<E>): Set<E>;
    fun <E : OCLAny<E>> newSequence(contents: Array<E>): Sequence<E>;
    fun <E : OCLAny<E>> newOrderedSet(contents: Array<E>): OrderedSet<E>;
    fun <E : OCLAny<E>> newBag(contents: Array<E>): Bag<E>;
}