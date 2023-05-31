/*
 * Copyright (c) 2017-23 Atlanmod.
 *
 * All rights reserved. This program and the accompanying materials are made
 * available under the terms of the Eclipse Public License v2.0 which accompanies
 * this distribution, and is available at https://www.eclipse.org/legal/epl-2.0/
 */

package org.atlanmod.commons.assertions;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Collection;

import static org.atlanmod.commons.assertions.Assertions.assertThat;
import static org.atlanmod.commons.assertions.CollectionAssertion.collectionAssertThat;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class CollectionAssertionTest {

    @Test
    @DisplayName("Should return true when the index is valid for the collection")
    void isValidIndexWhenIndexIsValid() {
        Collection<String> collection = new ArrayList<>();
        collection.add("element1");
        collection.add("element2");
        collection.add("element3");

        CollectionAssertion<?, Collection<?>> collectionAssertion = collectionAssertThat(collection);
        assertTrue(collectionAssertion.isValidIndex(0).check());
        assertTrue(collectionAssertion.isValidIndex(1).check());
        assertTrue(collectionAssertion.isValidIndex(2).check());
    }

    @Test
    @DisplayName("Should return false when the index is negative")
    void isValidIndexWhenIndexIsNegative() {
        Collection<String> collection = new ArrayList<>();
        collection.add("element1");
        collection.add("element2");
        collection.add("element3");

        CollectionAssertion<?, Collection<?>> collectionAssertion = collectionAssertThat(collection);
        collectionAssertion.isValidIndex(-1);

        assertFalse(collectionAssertion.check());
        assertTrue(collectionAssertion.message().contains("\nExpecting index (-1) to be valid for collection ([element1, element2, element3])"));
    }

    @Test
    @DisplayName("Should return false when the index is greater than the collection size")
    void isValidIndexWhenIndexIsGreaterThanCollectionSize() {
        Collection<String> collection = new ArrayList<>();
        collection.add("element1");
        collection.add("element2");
        collection.add("element3");

        CollectionAssertion<?, Collection<?>> collectionAssertion = collectionAssertThat(collection);
        collectionAssertion.isValidIndex(5);

        assertFalse(collectionAssertion.check());
        assertTrue(collectionAssertion.message().contains("Expecting index (5) to be valid for collection ([element1, element2, element3])"));
    }

    @Test
    @DisplayName("Should return false when the index is equal to the collection size")
    void isValidIndexWhenIndexIsEqualToCollectionSize() {
        Collection<String> collection = new ArrayList<>();
        collection.add("element1");
        collection.add("element2");
        collection.add("element3");

        CollectionAssertion<?, Collection<?>> collectionAssertion = collectionAssertThat(collection);

        assertFalse(collectionAssertion.isValidIndex(collection.size()).check);
        assertTrue(collectionAssertion.message().contains("\nExpecting index (3) to be valid for collection ([element1, element2, element3])")
        );
    }

    @Test
    @DisplayName(
            "Should fail when the actual collection has more elements than the expected collection")
    void containsExactlyWhenActualCollectionHasMoreElements() {
        Collection<String> actual = new ArrayList<>();
        actual.add("one");
        actual.add("two");
        actual.add("three");
        Collection<String> expected = new ArrayList<>();
        expected.add("one");
        expected.add("two");

        CollectionAssertion<?, Collection<?>> assertion = collectionAssertThat(actual);

        assertion.containsExactly(expected);

        assertFalse(assertion.check);
        assertTrue(
                assertion.message.contains(
                        "Expecting Collection ([one, two, three]) to contain exactly (2) elements, but found more"));
    }

    @Test
    @DisplayName(
            "Should pass when the actual collection contains exactly the same elements as the expected collection in the same order")
    void containsExactlyWhenActualAndExpectedCollectionsMatch() {
        Collection<Integer> actual = new ArrayList<>();
        actual.add(1);
        actual.add(2);
        actual.add(3);

        Collection<Integer> expected = new ArrayList<>();
        expected.add(1);
        expected.add(2);
        expected.add(3);

        CollectionAssertion<?, Collection<?>> assertion = collectionAssertThat(actual);
        assertion.containsExactly(expected);

        assertTrue(assertion.check());
    }

    @Test
    @DisplayName(
            "Should fail when the actual collection has fewer elements than the expected collection")
    void containsExactlyWhenActualCollectionHasFewerElements() {
        Collection<Integer> actual = new ArrayList<>();
        actual.add(1);
        actual.add(2);
        actual.add(3);

        Collection<Integer> expected = new ArrayList<>();
        expected.add(1);
        expected.add(2);
        expected.add(3);
        expected.add(4);

        CollectionAssertion<?, Collection<?>> assertion = collectionAssertThat(actual);

        assertion.containsExactly(expected);

        assertFalse(assertion.check);
        assertTrue(
                assertion.message.contains(
                        "Expecting Collection ([1, 2, 3]) to contain exactly (4) elements, but found less"));
    }

    @Test
    @DisplayName(
            "Should fail when the actual collection contains different elements than the expected collection")
    void containsExactlyWhenActualAndExpectedCollectionsHaveDifferentElements() {
        Collection<Integer> actual = new ArrayList<>();
        actual.add(1);
        actual.add(2);
        actual.add(3);

        Collection<Integer> expected = new ArrayList<>();
        expected.add(1);
        expected.add(3);

        CollectionAssertion<?, Collection<?>> assertion = collectionAssertThat(actual);

        assertion.containsExactly(expected);

        assertFalse(assertion.check);
        assertTrue(
                assertion.message.contains(
                        "Expecting Collection ([1, 2, 3]) to contain element (3) at index (1), but found (2)"));
        assertTrue(
                assertion.message.contains(
                        "Expecting Collection ([1, 2, 3]) to contain exactly (2) elements, but found more"));
    }

    @Test
    @DisplayName(
            "Should fail when the actual collection contains the same elements as the expected collection but in a different order")
    void containsExactlyWhenActualAndExpectedCollectionsHaveSameElementsInDifferentOrder() {
        Collection<Integer> actual = new ArrayList<>();
        actual.add(1);
        actual.add(2);
        actual.add(3);

        Collection<Integer> expected = new ArrayList<>();
        expected.add(3);
        expected.add(2);
        expected.add(1);

        CollectionAssertion<?, Collection<?>> assertion = collectionAssertThat(actual);

        assertFalse(assertion.containsExactly(expected).check);
        assertTrue(
                assertion
                        .message()
                        .contains(
                                "Expecting Collection ([1, 2, 3]) to contain element (3) at index (0), but found (1)"));
        assertTrue(
                assertion
                        .message()
                        .contains(
                                "Expecting Collection ([1, 2, 3]) to contain element (1) at index (2), but found (3)"));
    }

    @Test
    @DisplayName("Should pass when the actual collection has the same size as the given collection")
    void hasSameSizeAsWhenActualCollectionHasSameSizeAsGivenCollection() {
        Collection<String> actualCollection = new ArrayList<>();
        actualCollection.add("one");
        actualCollection.add("two");
        actualCollection.add("three");

        Collection<String> expectedCollection = new ArrayList<>();
        expectedCollection.add("one");
        expectedCollection.add("two");
        expectedCollection.add("three");

        CollectionAssertion<?, Collection<?>> collectionAssertion = collectionAssertThat(actualCollection);
        collectionAssertion.hasSameSizeAs(expectedCollection);

        assertTrue(collectionAssertion.check());
    }

    @Test
    @DisplayName(
            "Should fail when the actual collection has a different size than the given collection")
    void hasSameSizeAsWhenActualCollectionHasDifferentSizeThanGivenCollection() {
        Collection<String> actualCollection = new ArrayList<>();
        actualCollection.add("one");
        actualCollection.add("two");
        actualCollection.add("three");

        Collection<String> givenCollection = new ArrayList<>();
        givenCollection.add("one");
        givenCollection.add("two");

        CollectionAssertion<?, Collection<?>> collectionAssertion = collectionAssertThat(actualCollection);
        collectionAssertion.hasSameSizeAs(givenCollection);

        assertFalse(collectionAssertion.check());
        assertTrue(
                collectionAssertion
                        .message()
                        .contains(
                                "Expecting Collection ([one, two, three]) to have same size as ([one, two])"));
    }

    @Test
    @DisplayName("Should pass when iterators of the actual and expected collections are equal")
    void areIteratorsEqualsWhenIteratorsAreEqual() {
        Collection<String> actual = new ArrayList<>();
        actual.add("one");
        actual.add("two");
        actual.add("three");

        Collection<String> expected = new ArrayList<>();
        expected.add("one");
        expected.add("two");
        expected.add("three");

        assertTrue(assertThat(actual).areIteratorsEquals(expected.iterator()).check());
    }

    @Test
    @DisplayName(
            "Should fail when iterators of the actual and expected collections have different sizes")
    void areIteratorsEqualsWhenIteratorsHaveDifferentSizes() {
        Collection<Integer> actual = new ArrayList<>();
        actual.add(1);
        actual.add(2);
        actual.add(3);

        Collection<Integer> expected = new ArrayList<>();
        expected.add(1);
        expected.add(2);

        assertFalse(assertThat(actual).areIteratorsEquals(expected.iterator()).check());
    }

    @Test
    @DisplayName(
            "Should fail when iterators of the actual and expected collections have different elements")
    void areIteratorsEqualsWhenIteratorsHaveDifferentElements() {
        Collection<Integer> actual = new ArrayList<>();
        actual.add(1);
        actual.add(2);
        actual.add(3);

        Collection<Integer> expected = new ArrayList<>();
        expected.add(1);
        expected.add(4);
        expected.add(3);

        assertFalse(assertThat(actual).areIteratorsEquals(expected.iterator()).check());
    }

    @Test
    @DisplayName("Should return false when iterators are not equal")
    void areIteratorsEqualsWhenIteratorsAreNotEqual() {
        Collection<String> actual = new ArrayList<>();
        actual.add("one");
        actual.add("two");
        actual.add("three");

        Collection<String> expected = new ArrayList<>();
        expected.add("one");
        expected.add("two");
        expected.add("four");

        CollectionAssertion<?, Collection<?>> collectionAssertion = collectionAssertThat(actual);

        assertFalse(collectionAssertion.areIteratorsEquals(expected.iterator()).check);
    }

    @Test
    @DisplayName("Should fail when the collection does not have the expected size")
    void hasSizeWhenCollectionDoesNotHaveExpectedSize() {
        Collection<String> collection = new ArrayList<>();
        collection.add("element1");
        collection.add("element2");
        collection.add("element3");

        CollectionAssertion<?, Collection<?>> collectionAssertion =
                collectionAssertThat(collection);

        assertFalse(collectionAssertion.hasSize(2).check);
    }

    @Test
    @DisplayName("Should pass when the collection has the expected size")
    void hasSizeWhenCollectionHasExpectedSize() {
        Collection<String> collection = new ArrayList<>();
        collection.add("one");
        collection.add("two");
        collection.add("three");

        assertThat(collection).hasSize(3).check();
        assertTrue(assertThat(collection).check);
    }

    @Test
    @DisplayName("Should pass when the collection contains the specified element")
    void containsWhenCollectionContainsElement() {
        Collection<String> collection = new ArrayList<>();
        collection.add("element1");
        collection.add("element2");
        collection.add("element3");

        CollectionAssertion<?, Collection<?>> assertion = collectionAssertThat(collection);
        assertion.contains("element2");

        assertTrue(assertion.check());
    }

    @Test
    @DisplayName("Should fail when the collection does not contain the specified element")
    void containsWhenCollectionDoesNotContainElement() {
        Collection<String> collection = new ArrayList<>();
        collection.add("element1");
        collection.add("element2");
        collection.add("element3");

        CollectionAssertion<?, Collection<?>> assertion = collectionAssertThat(collection);
        assertion.contains("element4");

        assertFalse(assertion.check());
    }
}