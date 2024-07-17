package org.atlanmod.commons.modeling.core.collections

import org.atlanmod.commons.modeling.core.OCLAny
import java.util.function.Function
import java.util.function.Predicate

interface OCLCollection<Myself : OCLCollection<Myself, E>, E : OCLAny<E>> : OCLAny<E> {
    /**
     * The sub-collection of the source collection for which body is true
     *
     * @param expression
     * @return a sub-collection
     */
    fun select(expression: (e : E) -> Boolean): Myself

    /**
     * The sub-collection of the source collection for which body is false.
     *
     * @param expression
     * @return a sub-collection
     */
    fun reject(expression: (e: E) -> Boolean): Myself

    /**
     * The OCLCollection of elements that results from applying body to every member of the source set. The result
     * is flattened. Notice that this is based on collectNested, which can be of different type depending on the
     * type of source. collectNested is defined individually for each subclass of CollectionType.
     *
     * @param function
     * @return a Collection
     */
    fun <R : OCLAny<R>> collect(function: Function<E, R>): Bag<R>

    /**
     * Results in true if the body expression evaluates to true for each element in the source collection;
     * otherwise, result is false
     *
     * @param expression
     * @return
     */
    fun forAll(expression: Predicate<E>): Boolean

    /**
     * Returns the number of elements in this OCLCollection.
     *
     * @return and int representing the size of this OCLCollection
     */
    fun size(): Int

    /**
     * Returns whether this collection contains a given element.
     *
     * @param element
     * @return True if object is an element of this OCLCollection, false otherwise
     */
    fun includes(element: Any): Boolean

    /**
     * Checks whether this collection does not contain a given element.
     *
     * @param element
     * @return True if object is not an element of self, false otherwise
     */
    fun excludes(element: E): Boolean

    /**
     * Computes the number of times that an element occurs in the collection self.
     *
     * @param element
     * @return The number of times that an element occurs in the collection self.
     */
    fun count(element: E): Int

    /**
     * Checks whether this collection contains a given collection
     *
     * @param elements
     * @return True if this collection contains all elements
     */
    fun includesAll(elements: OCLCollection<*, E>): Boolean {
        return elements.isIncludedBy(this)
    }

    /**
     * Is self the empty collection?
     *
     * @return
     */
    val isEmpty: Boolean

    /**
     * Is self not the empty collection?
     *
     * @return
     */
    fun notEmpty(): Boolean {
        return !isEmpty
    }


    /**
     * The Bag that contains all the elements from this Collection.
     * @return a Bag
     */
    override fun asBag(): Bag<E>

    /**
     * A Sequence that contains all the elements from this Collection,
     * in an order dependent on the particular concrete
     * collection type.
     *
     * @return a Sequence
     */
    override fun asSequence(): Sequence<E>

    /**
     * The Set containing all the elements from this Collection, with duplicates removed.
     * @return a Set
     */
    override fun asSet(): Set<E>

    /**
     * The OrderedSet containing all the elements from this Collection,
     * with duplicates removed.
     * @return an OrderedSet
     */
    override fun asOrderedSet(): OrderedSet<E>

    fun isIncludedBy(container: OCLCollection<*, E>): Boolean {
        return container.includesAll(this)
    }
}

