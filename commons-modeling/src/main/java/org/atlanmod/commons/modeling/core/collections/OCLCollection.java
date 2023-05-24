package org.atlanmod.commons.modeling.core.collections;

import org.atlanmod.commons.modeling.core.Any;

import java.util.function.Function;
import java.util.function.Predicate;


public interface OCLCollection<Myself extends OCLCollection<Myself, E>, E extends Any<E>>
        extends Any<E> {

    /**
     * The sub-collection of the source collection for which body is true
     *
     * @param expression
     * @return a sub-collection
     */
    Myself select(Predicate<E> expression);

    /**
     * The sub-collection of the source collection for which body is false.
     *
     * @param expression
     * @return a sub-collection
     */
    default Myself reject(Predicate<E> expression) {
        return this.select(expression.negate());
    }

    /**
     * The OCLCollection of elements that results from applying body to every member of the source set. The result
     * is flattened. Notice that this is based on collectNested, which can be of different type depending on the
     * type of source. collectNested is defined individually for each subclass of CollectionType.
     *
     * @param function
     * @return a Collection
     */
    <R extends Any<R>> Bag<R> collect(Function<E, R> function);

    /**
     * Results in true if the body expression evaluates to true for each element in the source collection;
     * otherwise, result is false
     *
     * @param expression
     * @return
     */
    boolean forAll(Predicate<E> expression);

    /**
     * Returns the number of elements in this OCLCollection.
     *
     * @return and int representing the size of this OCLCollection
     */
    int size();

    /**
     * Returns whether this collection contains a given element.
     *
     * @param element
     * @return True if object is an element of this OCLCollection, false otherwise
     */
    boolean includes(E element);

    /**
     * Checks whether this collection does not contain a given element.
     *
     * @param element
     * @return True if object is not an element of self, false otherwise
     */
    boolean excludes(E element);

    /**
     * Computes the number of times that an element occurs in the collection self.
     *
     * @param element
     * @return The number of times that an element occurs in the collection self.
     */
    int count(E element);

    /**
     * Checks whether this collection contains a given collection
     *
     * @param elements
     * @return True if this collection contains all elements
     */
    default boolean includesAll(OCLCollection<?, E> elements) {
        return elements.isIncludedBy(this);
    }

    /**
     * Is self the empty collection?
     *
     * @return
     */
    boolean isEmpty();

    /**
     * Is self not the empty collection?
     *
     * @return
     */
    default boolean notEmpty() {
        return !isEmpty();
    }


    /**
     * The Bag that contains all the elements from this Collection.
     * @return a Bag
     */
    Bag<E> asBag();

    /**
     * A Sequence that contains all the elements from this Collection,
     * in an order dependent on the particular concrete
     * collection type.
     *
     * @return a Sequence
     */
    Sequence<E> asSequence();

    /**
     * The Set containing all the elements from this Collection, with duplicates removed.
     * @return a Set
     */
    Set<E>  asSet();

    /**
     * The OrderedSet containing all the elements from this Collection,
     * with duplicates removed.
     * @return an OrderedSet
     */
    OrderedSet<E>  asOrderedSet();

    default boolean isIncludedBy(OCLCollection<?, E> container) {
        return container.includesAll(this);
    }
}

