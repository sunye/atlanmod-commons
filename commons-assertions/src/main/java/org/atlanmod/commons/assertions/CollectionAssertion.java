package org.atlanmod.commons.assertions;

import java.util.Collection;

public class CollectionAssertion<Myself extends CollectionAssertion, T extends Collection> extends ObjectAssertion<Myself, T> {


    private T value;

    private CollectionAssertion(T actual) {
        super(actual);
        value = actual;
    }

    public static CollectionAssertion collectionAssertThat(Collection<?> actual) {
        new CollectionAssertion<>(actual);
        return (CollectionAssertion) assertion();
    }

    public CollectionAssertion contains(Object element) {
        if (!value.contains(element)) {
            check = false;
            message += String.format("\nExpecting value (%s) to contain %s", value, element);
        }
        return me();
    }


    public CollectionAssertion doesNotContain(Object element) {
        if (value.contains(element)) {
            check = false;
            message += String.format("\nExpecting value (%s) not to contain %s", value, element);
        }
        return me();
    }


    public CollectionAssertion isEmpty() {
        if (!value.isEmpty()) {
            check = false;
            message += String.format("\nExpecting value (%s) to be empty", value);
        }
        return me();
    }


    public CollectionAssertion isNotEmpty() {
        if (value.isEmpty()) {
            check = false;
            message += String.format("\nExpecting value (%s) not to be empty", value);
        }
        return me();
    }

    public CollectionAssertion contains(Collection collection) {
        if (!value.containsAll(collection)) {
            check = false;
            message += String.format("\nExpecting value (%s) to contain %s", value, collection);
        }
        return me();
    }

    public CollectionAssertion doesNotContain(Collection collection) {
        if (value.containsAll(collection)) {
            check = false;
            message += String.format("\nExpecting value (%s) not to contain %s", value, collection);
        }
        return me();
    }


    private Myself me() {
        return (Myself) this;
    }
}
