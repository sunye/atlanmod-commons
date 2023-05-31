/*
 * Copyright (c) 2017-23 Atlanmod.
 *
 * All rights reserved. This program and the accompanying materials are made
 * available under the terms of the Eclipse Public License v2.0 which accompanies
 * this distribution, and is available at https://www.eclipse.org/legal/epl-2.0/
 */

package org.atlanmod.commons.assertions;

import java.util.*;

/**
 * The CollectionAssertion class provides a set of methods for performing assertions on collections.
 * Assertions are used to check that certain conditions are met during the execution of a program.
 *
 * @param <Myself> the type of the subclass of CollectionAssertion
 * @param <T>      the type of the collection being asserted
 */
public class CollectionAssertion<Myself extends CollectionAssertion<Myself, T>, T extends Collection>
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
    static <T> CollectionAssertion<?, Collection<? extends T>> collectionAssertThat(Collection<?> actual) {
        new CollectionAssertion<>(actual);
        return (CollectionAssertion) assertion();
    }

    /**
     * Asserts that the actual collection contains an element.
     *
     * @param element the element that the actual collection has to contain
     */
    public CollectionAssertion contains(Object element) {
        if (!value().contains(element)) {
            check = false;
            message += String.format("\nExpecting collection (%s) to contain element (%s)", value(), element);
        }
        return me();
    }

    /**
     * Asserts that the actual collection does not contain an element.
     *
     * @param element the element that the actual collection has to not contain
     */
    public CollectionAssertion doesNotContain(Object element) {
        if (value().contains(element)) {
            check = false;
            message += String.format("\nExpecting collection (%s) not to contain element (%s)", value(), element);
        }
        return me();
    }

    /**
     * Asserts that the actual collection is empty.
     */
    public CollectionAssertion isEmpty() {
        if (!value().isEmpty()) {
            check = false;
            message += String.format("\nExpecting collection (%s) to be empty", value());
        }
        return me();
    }

    /**
     * Asserts that the actual collection is not empty.
     */
    public CollectionAssertion isNotEmpty() {
        if (value().isEmpty()) {
            check = false;
            message += String.format("\nExpecting collection (%s) not to be empty", value());
        }
        return me();
    }

    /**
     * Asserts that the actual collection contains all elements from another collection.
     *
     * @param collection the collection that the actual collection has to contain
     */
    public CollectionAssertion contains(Collection collection) {
        if (!value().containsAll(collection)) {
            check = false;
            message += String.format("\nExpecting collection (%s) to contain all elements from collection (%s)", value(), collection);
        }
        return me();
    }

    /**
     * Asserts that the actual collection does not contain any element from another collection.
     *
     * @param collection the collection that the actual collection has to not contain any element from
     */
    public CollectionAssertion doesNotContain(Collection collection) {
        if (value().containsAll(collection)) {
            check = false;
            message += String.format("\nExpecting collection (%s) not to contain any element from collection (%s)", value(), collection);
        }
        return me();
    }

    /**
     * Asserts that the collection has the specified size.
     *
     * @param size the expected size of the collection
     */
    public CollectionAssertion hasSize(int size) {
        if (!(this.value().size() == size)) {
            check = false;
            message += String.format("\nExpecting collection (%s) to have size (%s)", value(), size);
        }
        return me();
    }

    /**
     * Asserts that the actual and expected iterators are equal.
     *
     * @param expected the expected iterator
     */

    public CollectionAssertion areIteratorsEquals(Iterator expected) {
        Iterator actual = value().iterator();
        while (actual.hasNext() && expected.hasNext()) {
            Object actualItem = actual.next();
            Object expectedItem = expected.next();
            if (!actualItem.equals(expectedItem)) {
                check = false;
                message += String.format("\nExpecting Collection (%s) to have Iterator (%s) equal to iterator (%s)", value(), actualItem, expectedItem);
                return this;
            }
        }
        if (actual.hasNext() || expected.hasNext()) {
            check = false;
            message += String.format("\nExpecting Collection (%s) to have the same number of items as iterator (%s)", value(), expected);
        }
        return me();
    }


    /**
     * Asserts that the collection has the same size as the specified collection.
     *
     * @param collection the collection to compare sizes with
     */
    public CollectionAssertion hasSameSizeAs(Collection collection) {
        if (this.value().size() != collection.size()) {
            check = false;
            message += String.format("\nExpecting Collection (%s) to have same size as (%s)", this.value(), collection);
        }
        return me();
    }

    /**
     * Asserts that the collection contains exactly the same elements as the specified collection, it's an alternative to the use of isEqualTo.
     *
     * @param expected the collection to compare elements with
     */
    public CollectionAssertion containsExactly(Collection expected) {
        Iterator<?> actualIterator = value().iterator();
        Iterator<?> expectedIterator = expected.iterator();
        int index = 0;
        while (actualIterator.hasNext() && expectedIterator.hasNext()) {
            Object actualItem = actualIterator.next();
            Object expectedItem = expectedIterator.next();
            if (!Objects.equals(actualItem, expectedItem)) {
                check = false;
                message += String.format("\nExpecting Collection (%s) to contain element (%s) at index (%s), but found (%s)", value(), expectedItem, index, actualItem);
            }
            index++;
        }
        if (actualIterator.hasNext() || expectedIterator.hasNext()) {
            check = false;
            if (actualIterator.hasNext()) {
                message += String.format("\nExpecting Collection (%s) to contain exactly (%s) elements, but found more", value(), expected.size());
            } else {
                message += String.format("\nExpecting Collection (%s) to contain exactly (%s) elements, but found less", value(), expected.size());
            }
        }
        return me();
    }

    /**
     * Asserts that the actual collection contains no duplicate elements.
     */
    public CollectionAssertion hasNoDuplicates() {
        Set<Object> seen = new HashSet<>();
        for (Object element : value()) {
            if (!seen.add(element)) {
                check = false;
                message += String.format("\nExpecting collection (%s) to contain no duplicate elements, but found duplicate element (%s)", value(), element);
                break;
            }
        }
        return me();
    }


    /**
     * Asserts that the actual collection contains duplicate elements.
     */
    public CollectionAssertion hasDuplicates() {
        Set<Object> seen = new HashSet<>();
        for (Object element : value()) {
            if (!seen.add(element)) {
                check = true;
                message += String.format("\nExpecting collection (%s) to contain duplicate elements, but found duplicate element (%s)", value(), element);
                break;
            }
        }
        return me();
    }

    /**
     * Asserts that the index is valid for the actual collection.
     *
     * @param index the index to check
     */
    public CollectionAssertion isValidIndex(int index) {
        if (index < 0 || index >= value().size()) {
            check = false;
            message += String.format("\nExpecting index (%d) to be valid for collection (%s)", index, value());
        }
        return me();
    }


}
