/*
 * Copyright (c) 2017-23 Atlanmod.
 *
 * All rights reserved. This program and the accompanying materials are made
 * available under the terms of the Eclipse Public License v2.0 which accompanies
 * this distribution, and is available at https://www.eclipse.org/legal/epl-2.0/
 */

package org.atlanmod.commons.assertions;

import org.junit.jupiter.api.Test;

import static org.atlanmod.commons.assertions.AbstractAssertion.*;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class InvariantAssertionTest {
    public class Person {
        public int age;

        public Person(int age) {
            this.age = age;
            Invariant<Person> inv = Assertions.createInv(p -> p.age > 0);
            Assertions.assertThat(this).checkInvariant(inv);
        }

        public void setAge(int age) {
            Invariant<Person> inv = Assertions.createInv(p -> age > 0);
            Assertions.assertThat(this).checkInvariant(inv);
            this.age = age;
        }

        public int getAge() {
            return this.age;
        }
    }


    Person p1 = new Person(14);

    @Test
    void testInvariantTrue() {
        Invariant i;
        i = Assertions.createInv((Person p1) -> {
            boolean b = p1.age == 14;
            return b;
        });
        Assertions.assertThat(p1).checkInvariant(i);

        assertTrue(assertion().check());
    }

    @Test
    void testInvariantFalse() {
        Invariant i;
        i = Assertions.createInv((Person p1) -> {
            boolean b = p1.age == 15;
            return b;
        });
        Assertions.assertThat(p1).checkInvariant(i);

        assertFalse(assertion().check());
    }
}
