package org.atlanmod.commons.assertions;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.atlanmod.commons.assertions.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ArrayPredicateTest {

    private String[] elements = {"un", "dos", "tres"};

    @Test
    @DisplayName("Should pass when the array contains the specified element")
    void containsWhenCollectionContainsElement() {
        ArrayPredicate assertion = assertThat(elements);
        assertion.contains("dos");

        assertTrue(assertion.check());
    }

    @Test
    @DisplayName("Should fail when the array does not contain the specified element")
    void containsWhenCollectionDoesNotContainElement() {
        ArrayPredicate assertion = assertThat(elements);
        assertion.contains("element2");

        assertFalse(assertion.check());
    }

    @Test
    @DisplayName("Should pass when the array does not contain the specified element")
    void doesNotContainWhenCollectionContainsElement() {
        ArrayPredicate assertion = assertThat(elements);
        assertion.doesNotContain("element2");

        assertTrue(assertion.check());
    }

    @Test
    @DisplayName("Should fail when the array contains the specified element")
    void oesNotContainWhenCollectionDoesNotContainElement() {
        ArrayPredicate assertion = assertThat(elements);
        assertion.doesNotContain("dos");

        assertFalse(assertion.check());
    }

}