package org.atlanmod.commons.assertions;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.atlanmod.commons.assertions.Assertion.assertThat;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class ObjectAssertionTest {

    @Test
    @DisplayName("Should return false when the actual value is not equal to the expected value")
    void isEqualToWhenActualValueNotEqualsExpectedValue() {
        String actualValue = "Hello";
        String expectedValue = "World";
        ObjectAssertion objectAssertion =
                ObjectAssertion.ObjectAssertThat(actualValue);

        assertFalse(objectAssertion.isEqualTo(expectedValue).check);
        assertTrue(
                objectAssertion.message.contains(
                        String.format("%s should be equal to %s", actualValue, expectedValue)));
    }

    @Test
    @DisplayName("Should return true when the actual value is equal to the expected value")
    void isEqualToWhenActualValueEqualsExpectedValue() {
        String expected = "Hello";
        String actual = "Hello";
        ObjectAssertion assertion =
                ObjectAssertion.ObjectAssertThat(actual);

        assertTrue(assertion.isEqualTo(expected).check());
        assertFalse(assertion.isNotEqualTo(expected).check());
        assertFalse(assertion.isNull().check());
        assertTrue(assertion.isNotNull().check());
        assertFalse(assertion.isSameInstanceAs(expected).check());
        assertTrue(assertion.isInstanceOf(String.class).check());
    }

    @Test
    @DisplayName("Should pass when the two instances are the same")
    void isSameInstanceAsWhenInstancesAreSame() {
        Object actual = new String("test");
        Object expected = actual;

        assertTrue(assertThat(actual).isSameInstanceAs(expected).check());

    }

    @Test
    @DisplayName("Should fail when the two instances are not the same")
    void isSameInstanceAsWhenInstancesAreNotSame() {
        ObjectAssertion objectAssertion1 =
                ObjectAssertion.ObjectAssertThat("test");
        ObjectAssertion objectAssertion2 =
                ObjectAssertion.ObjectAssertThat("test");

        assertFalse(objectAssertion1.isSameInstanceAs(objectAssertion2).check);
    }

    @Test
    @DisplayName("Should fail when the actual value is not an instance of the expected class")
    void isInstanceOfWhenActualValueIsNotInstanceOfExpectedClass() {
        ObjectAssertion assertion = ObjectAssertion.ObjectAssertThat(123);
        assertFalse(assertion.isInstanceOf(String.class).check());
    }

    @Test
    @DisplayName("Should pass when the actual value is an instance of the expected class")
    void isInstanceOfWhenActualValueIsInstanceOfExpectedClass() {
        ObjectAssertion assertion =
                ObjectAssertion.ObjectAssertThat("test");
        assertion.isInstanceOf(String.class);
        assertTrue(assertion.check());
    }

    @Test
    @DisplayName("Should fail when the actual value is null")
    void isNotNullWhenActualValueIsNull() {
        ObjectAssertion objectAssertion =
                ObjectAssertion.ObjectAssertThat(null);

        assertFalse(objectAssertion.isNotNull().check());
    }
}