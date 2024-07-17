package org.atlanmod.commons.modeling.core

import jakarta.inject.Inject
import org.atlanmod.commons.modeling.core.collections.*
import org.atlanmod.commons.modeling.core.collections.Set

@Inject
var factory = ArrayCollections;

open class AnyObject<E : OCLAny<E>> : OCLAny<E> {

    companion object {
        lateinit var type: OCLType;
    }
    override fun asSequence(): Sequence<E> {
        val data = arrayOfNulls<OCLAny<E>>(1);
        data[0] = this;
        return factory.newSequence(data as Array<E>);
    }

    override fun asSet(): Set<E> {
        val data = Array<AnyObject<E>>(1) { _ -> this } as Array<E>;
        return  factory.newSet(data);
    }

    override fun asBag(): Bag<E> {
        val data = Array<Any>(1) { _ -> this } as Array<E>;
        return  factory.newBag(data);
    }

    override fun asOrderedSet(): OrderedSet<E> {
        val data = Array<Any>(1) { _ -> this } as Array<E>;
        return  factory.newOrderedSet(data);
    }

    override fun oclIsKindOf(t: OCLType): Boolean {
        TODO("Not yet implemented")
    }

    override fun oclIsTypeOf(t: OCLType): Boolean {
        TODO("Not yet implemented")
    }
}