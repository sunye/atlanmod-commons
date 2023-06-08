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

import static org.atlanmod.commons.assertions.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class ObjectPredicateImplTest {

    @Test
    @DisplayName("Should pass when the object has the specified property")
    void hasPropertyWhenObjectHasSpecifiedProperty() {
        class Person {
            private String name;
            private int age;

            public String getName() {
                return name;
            }

            public void setName(String name) {
                this.name = name;
            }

            public int getAge() {
                return age;
            }

            public void setAge(int age) {
                this.age = age;
            }
        }

        Person person = new Person();
        person.setName("John");
        person.setAge(30);

        ObjectPredicateImpl assertion = assertThat(person).hasProperty("name");

        assertTrue(assertion.check, assertion.message);
    }

    @Test
    @DisplayName("Should fail when the object does not have the specified property")
    void hasPropertyWhenObjectDoesNotHaveSpecifiedProperty() {
        class Person {
            private String name;
            private int age;

            public String getName() {
                return name;
            }

            public void setName(String name) {
                this.name = name;
            }

            public int getAge() {
                return age;
            }

            public void setAge(int age) {
                this.age = age;
            }
        }

        Person person = new Person();
        person.setName("John");
        person.setAge(30);

        ObjectPredicateImpl<?, Person> assertion = assertThat(person);
        assertion.hasProperty("email");

        assertFalse(assertion.check());
        assertTrue(assertion.toString().contains("Expecting property \"email\" to exist, but it does not"));
    }


    @Test
    @DisplayName("Should fail when the object has at least one null property")
    void hasNoNullPropertiesWhenObjectHasNullProperty() {
        class Person {
            private final String name;
            private final Integer age;
            private final String address;

            public Person(String name, Integer age, String address) {
                this.name = name;
                this.age = age;
                this.address = address;
            }

            public String getName() {
                return name;
            }

            public Integer getAge() {
                return age;
            }

            public String getAddress() {
                return address;
            }
        }

        Person person = new Person("John Doe", null, "123 Main St");

        ObjectPredicateImpl assertion =
                assertThat(person).hasNoNullProperties();

        assertFalse(assertion.check());
        assertTrue(
                assertion
                        .toString()
                        .contains("Expecting property \"age\" to be non-null, but it is null"));
    }

    @Test
    @DisplayName("Should fail when the object is not an instance of the expected class")
    void isInstanceOfWhenObjectIsNotInstanceOfExpectedClass() {
        ObjectPredicateImpl assertion = assertThat((Object) 123);
        assertFalse(assertion.isInstanceOf(String.class).check());
    }

    @Test
    @DisplayName("Should pass when the object is an instance of the expected class")
    void isInstanceOfWhenObjectIsInstanceOfExpectedClass() {
        ObjectPredicateImpl<?, String> objectAssertion = assertThat("test");
        assertTrue(objectAssertion.isInstanceOf(String.class).check());
    }

    @Test
    @DisplayName("Should return the same instance when the actual value is null")
    void isNullWhenActualValueIsNull() {
        Object actualValue = null;
        ObjectPredicateImpl<?, Object> objectAssertion = assertThat(actualValue);
        ObjectPredicateImpl<?, Object> result = objectAssertion.isNull();
        assertTrue(result.check);
    }

    @Test
    @DisplayName(
            "Should return the same instance with a false check and a message when the actual value is not null")
    void isNullWhenActualValueIsNotNull() {
        ObjectPredicateImpl objectAssertion = new ObjectPredicateImpl<>("test");

        ObjectPredicateImpl result = objectAssertion.isNull();

        assertFalse(result.check());
        assertTrue(result.message.contains("Expecting value (test) to be null"));
    }

    @Test
    @DisplayName("Should return false when the actual value is not equal to the expected value")
    void isEqualToWhenActualValueNotEqualsExpectedValue() {
        String actualValue = "Hello";
        String expectedValue = "World";
        ObjectPredicateImpl objectAssertion =
                assertThat(actualValue);

        assertFalse(objectAssertion.isEqualTo(expectedValue).check);
    }

    @Test
    @DisplayName("Should pass when the two instances are the same")
    void isSameInstanceAsWhenInstancesAreSame() {
        Object actual = "test";
        Object expected = actual;

        assertTrue(assertThat(actual).isSameInstanceAs(expected).check());

    }

    @Test
    @DisplayName("Should fail when the two instances are not the same")
    void isSameInstanceAsWhenInstancesAreNotSame() {
        ObjectPredicateImpl objectAssertion1 =
                assertThat("test");
        ObjectPredicateImpl objectAssertion2 =
                assertThat("test");

        assertFalse(objectAssertion1.isSameInstanceAs(objectAssertion2).check());
    }

    @Test
    @DisplayName("Should fail when the actual value is not an instance of the expected class")
    void isInstanceOfWhenActualValueIsNotInstanceOfExpectedClass() {
        ObjectPredicateImpl assertion = assertThat((Object)123);
        assertFalse(assertion.isInstanceOf(String.class).check());
    }

    @Test
    @DisplayName("Should pass when the actual value is an instance of the expected class")
    void isInstanceOfWhenActualValueIsInstanceOfExpectedClass() {
        ObjectPredicateImpl assertion =
                assertThat("test");
        assertion.isInstanceOf(String.class);
        assertTrue(assertion.check());
    }

    @Test
    @DisplayName("Should fail when the actual value is null")
    void isNotNullWhenActualValueIsNull() {
        Object actual = null;
        ObjectPredicateImpl objectAssertion = assertThat(actual);

        assertFalse(objectAssertion.isNotNull().check());
    }
}