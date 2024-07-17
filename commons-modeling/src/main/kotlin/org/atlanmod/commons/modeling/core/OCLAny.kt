package org.atlanmod.commons.modeling.core

import org.atlanmod.commons.modeling.core.collections.Bag
import org.atlanmod.commons.modeling.core.collections.OrderedSet
import org.atlanmod.commons.modeling.core.collections.Sequence
import org.atlanmod.commons.modeling.core.collections.Set

interface OCLAny<E : OCLAny<E>> {
    /**
     * Returns a sequence containing this.
     *
     * @return a Sequence
     */
    fun asSequence(): Sequence<E>

    /**
     * Returns a set containing this.
     *
     * @return a Set
     */
    fun asSet(): Set<E>

    /**
     * Returns a bag containing this.
     *
     * @return a Bag
     */
    fun asBag(): Bag<E>

    /**
     * Returns an OrderedSet containing this.
     *
     * @return an OrderedSet
     */
    fun asOrderedSet(): OrderedSet<E>

    /**
     * oclIsKindOf(type : OclType) : Boolean[1]
     *
     * Evaluates to true if the type of self conforms to type.
     * That is, self is of type type or a subtype of type.
     *
     * @return
     */
    fun oclIsKindOf(t : OCLType): Boolean

    /**
     * oclIsTypeOf(type : OclType) : Boolean[1]
     *
     * Evaluates to true if self is of the type but not a subtype of type.
     *
     * @return
     */
    fun oclIsTypeOf(t : OCLType): Boolean
}
