package org.atlanmod.commons.assertions;

import java.util.Collection;

public class CollectionAssertion<Myself extends CollectionAssertion, T extends Collection> extends ObjectAssertion<Myself, T> {


    private T value;

    private CollectionAssertion(T actual) {
        super(actual);
        value = actual;
    }


    static CollectionAssertion collectionAssertThat(Collection<?> actual) {
        new CollectionAssertion<>(actual);
        return (CollectionAssertion) assertion();
    }

    /**
     * Assert that actual contains an element
     *
     * @param element the element actual has to contain
     */
    public CollectionAssertion contains(Object element) {
        if (!value.contains(element)) {
            check = false;
            message += String.format("\nExpecting value (%s) to contain %s", value, element);
        }
        return me();
    }


    /**
     * Assert that actual does not contains an element
     *
     * @param element the element actual has to not contain
     */
    public CollectionAssertion doesNotContain(Object element) {
        if (value.contains(element)) {
            check = false;
            message += String.format("\nExpecting value (%s) not to contain %s", value, element);
        }
        return me();
    }


    /**
     * Assert that actual is empty
     */
    public CollectionAssertion isEmpty() {
        if (!value.isEmpty()) {
            check = false;
            message += String.format("\nExpecting value (%s) to be empty", value);
        }
        return me();
    }

    /**
     * Assert that actual is not empty
     */
    public CollectionAssertion isNotEmpty() {
        if (value.isEmpty()) {
            check = false;
            message += String.format("\nExpecting value (%s) not to be empty", value);
        }
        return me();
    }

    /**
     * Assert that actual contains all elements from a collection
     *
     * @param collection the collection actual has to contain
     */
    public CollectionAssertion contains(Collection collection) {
        if (!value.containsAll(collection)) {
            check = false;
            message += String.format("\nExpecting value (%s) to contain %s", value, collection);
        }
        return me();
    }

    /**
     * Assert that actual contains no elements from a collection
     *
     * @param collection the collection actual has to contain no element from
     */
    public CollectionAssertion doesNotContain(Collection collection) {
        if (value.containsAll(collection)) {
            check = false;
            message += String.format("\nExpecting value (%s) not to contain %s", value, collection);
        }
        return me();
    }


    @Override
    Myself me() {
        return (Myself) this;
    }
}
