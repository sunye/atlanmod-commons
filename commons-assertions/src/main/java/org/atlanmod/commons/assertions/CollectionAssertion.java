package org.atlanmod.commons.assertions;

import java.util.Collection;

/**
 * The CollectionAssertion class provides a set of methods for performing assertions on collections.
 * Assertions are used to check that certain conditions are met during the execution of a program.
 *
 * @param <Myself> the type of the subclass of CollectionAssertion
 * @param <T>      the type of the collection being asserted
 */
public class CollectionAssertion<Myself extends CollectionAssertion, T extends Collection>
        extends ObjectAssertion<Myself, T> {


    /**
     * Constructs a new CollectionAssertion object with the specified actual value.
     *
     * @param actual the actual value of the collection being asserted
     */
    private CollectionAssertion(T actual) {
        super(actual);
    }

    /**
     * Returns a new CollectionAssertion object with the specified actual value.
     *
     * @param actual the actual value of the collection being asserted
     */
    static CollectionAssertion collectionAssertThat(Collection<?> actual) {
        new CollectionAssertion<>(actual);
        return (CollectionAssertion) assertion();
    }

    /**
     * Asserts that the actual collection contains an element.
     *
     * @param element the element that the actual collection has to contain
     */
    public CollectionAssertion contains(Object element) {
        if (!actualValue.contains(element)) {
            check = false;
            message += String.format("\nExpecting value (%s) to contain element (%s)", actualValue, element);
        }
        return me();
    }

    /**
     * Asserts that the actual collection does not contain an element.
     *
     * @param element the element that the actual collection has to not contain
     */
    public CollectionAssertion doesNotContain(Object element) {
        if (actualValue.contains(element)) {
            check = false;
            message += String.format("\nExpecting value (%s) not to contain element (%s)", actualValue, element);
        }
        return me();
    }

    /**
     * Asserts that the actual collection is empty.
     *
     */
    public CollectionAssertion isEmpty() {
        if (!actualValue.isEmpty()) {
            check = false;
            message += String.format("\nExpecting value (%s) to be empty", actualValue);
        }
        return me();
    }

    /**
     * Asserts that the actual collection is not empty.
     *
     */
    public CollectionAssertion isNotEmpty() {
        if (actualValue.isEmpty()) {
            check = false;
            message += String.format("\nExpecting value (%s) not to be empty", actualValue);
        }
        return me();
    }

    /**
     * Asserts that the actual collection contains all elements from another collection.
     *
     * @param collection the collection that the actual collection has to contain
     */
    public CollectionAssertion contains(Collection collection) {
        if (!actualValue.containsAll(collection)) {
            check = false;
            message += String.format("\nExpecting value (%s) to contain all elements from collection (%s)", actualValue, collection);
        }
        return me();
    }

    /**
     * Asserts that the actual collection does not contain any element from another collection.
     *
     * @param collection the collection that the actual collection has to not contain any element from
     */
    public CollectionAssertion doesNotContain(Collection collection) {
        if (actualValue.containsAll(collection)) {
            check = false;
            message += String.format("\nExpecting value (%s) not to contain any element from collection (%s)", actualValue, collection);
        }
        return me();
    }


}
