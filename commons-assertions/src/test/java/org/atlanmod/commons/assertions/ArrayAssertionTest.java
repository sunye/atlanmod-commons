package org.atlanmod.commons.assertions;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.atlanmod.commons.assertions.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ArrayAssertionTest {

    private String[] elements = {"un", "dos", "tres"};

    @Test
    @DisplayName("Should pass when the array contains the specified element")
    void containsWhenCollectionContainsElement() {
        ArrayAssertion assertion = assertThat(elements);
        assertion.contains("dos");

        assertTrue(assertion.check());
    }

    @Test
    @DisplayName("Should fail when the array does not contain the specified element")
    void containsWhenCollectionDoesNotContainElement() {
        ArrayAssertion assertion = assertThat(elements);
        assertion.contains("element2");

        assertFalse(assertion.check());
    }

}