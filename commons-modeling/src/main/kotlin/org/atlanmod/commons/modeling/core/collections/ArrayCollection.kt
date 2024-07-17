package org.atlanmod.commons.modeling.core.collections

import org.atlanmod.commons.modeling.core.OCLAny
import org.atlanmod.commons.modeling.core.OCLType
import java.util.function.Function
import java.util.function.Predicate
import javax.annotation.concurrent.Immutable

@Immutable
open class ArrayCollection<Myself : OCLCollection<Myself, E>, E : OCLAny<E>> :
    OCLCollection<Myself, E> {

    private val data: Array<E>

    constructor(values: Array<E>) {
        //val empty = arrayOfNulls<Any>(values.size) as Array<OCLAny<E>>;
        //System.arraycopy(values, 0, empty, 0, values.size)
        //data = empty;
        this.data = values.clone();
    }

    constructor(values: List<E>) {
        val empty = arrayOfNulls<Any>(values.size) as Array<E>;
        System.arraycopy(values, 0, empty, 0, values.size);
        this.data = empty;
    }

    override fun select(expression: (e : E) -> Boolean): Myself {
        val others = ArrayList<E>();
        for (each in data) {
            if (expression.invoke(each)) {
                others.add(each);
            }
        }

        return ArrayCollection<Myself, E>(others) as Myself;
    }

    override fun reject(expression: (e : E) -> Boolean): Myself {
        val others = ArrayList<E>();
        for (each in data) {
            if (!expression.invoke(each)) {
                others.add(each);
            }
        }

        return ArrayCollection<Myself, E>(others) as Myself;
    }

    override fun <R : OCLAny<R>> collect(function: Function<E, R>): Bag<R> {
        val collected = arrayOfNulls<Any>(data.size) as Array<R>
        for (i in data.indices) {
            collected[i] = function!!.apply(data[i])
        }
        return ArrayBag(collected);
    }

    override fun forAll(expression: Predicate<E>): Boolean {
        for (each in data) {
            if (!expression.test(each)) {
                return false
            }
        }
        return true
    }

    protected fun toArray(): Array<out E> {
        return data;
    }

    override fun size(): Int {
        return data.size
    }

    override fun includes(element: Any): Boolean {
        return indexOf(element) >= 0
    }

    override fun excludes(element: E): Boolean {
        return indexOf(element) < 0
    }

    override fun count(element: E): Int {
        var occurrences = 0
        for (i in data.indices) {
            if (data[i] == element) {
                occurrences++
            }
        }
        return occurrences;
    }

    override val isEmpty: Boolean
        get() = data.isEmpty();

    override fun asBag(): Bag<E> {
        return ArrayBag(data);
    }

    override fun asSequence(): Sequence<E> {
        return ArraySequence(data);
    }

    override fun asSet(): Set<E> {
        return ArraySet(this.data);
    }

    override fun asOrderedSet(): OrderedSet<E> {
        return ArrayOrderedSet(this.data);
    }

    override fun oclIsKindOf(t: OCLType): Boolean {
        TODO("Not yet implemented")
    }

    override fun oclIsTypeOf(t: OCLType): Boolean {
        TODO("Not yet implemented")
    }

    private fun indexOf(element: Any): Int {
        assert(element != null) { "Element should not be null" }
        for (i in data.indices) {
            if (data[i] == element) {
                return i
            }
        }
        return -1
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (javaClass != other?.javaClass) return false

        other as ArrayCollection<*, *>

        return data.contentEquals(other.data)
    }

    override fun hashCode(): Int {
        return data.contentHashCode()
    }
}