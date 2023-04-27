package org.atlanmod.commons.assertions;

import java.util.Collection;

public class CollectionAssertion<Myself extends CollectionAssertion, T extends Collection> extends ObjectAssertion<Myself, T> {


    private T value;

    private CollectionAssertion(T actual) {
        super(actual);
        value = actual;
    }

    public CollectionAssertion contains(Object element) {
        return null;
    }


    public CollectionAssertion doesNotContain(Object element) {
        return null;
    }


    public CollectionAssertion isEmpty() {
        return null;
    }


    public CollectionAssertion isNotEmpty() {
        return null;
    }


    public CollectionAssertion doesNotContain(Collection collection) {
        return null;
    }


    public CollectionAssertion contains(Collection collection) {
        return null;
    }


    private Myself me() {
        return (Myself) this;
    }
}
