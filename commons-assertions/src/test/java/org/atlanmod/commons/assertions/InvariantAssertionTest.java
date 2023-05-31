/*
 * Copyright (c) 2017-23 Atlanmod.
 *
 * All rights reserved. This program and the accompanying materials are made
 * available under the terms of the Eclipse Public License v2.0 which accompanies
 * this distribution, and is available at https://www.eclipse.org/legal/epl-2.0/
 */

package org.atlanmod.commons.assertions;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class InvariantAssertionTest {

    private Person p1;

    @BeforeEach
    void setup() {
        p1 = new Person(14);
    }

    @Test
    void testInvariantTrue() {
        Invariant invariant;
        invariant = Assertions.createInv((Person p1) -> p1.age == 14);

        assertTrue(invariant.test(p1));
    }

    @Test
    void testInvariantFalse() {
        Invariant invariant;
        invariant = Assertions.createInv((Person p1) -> p1.age == 15);

        assertFalse(invariant.test(p1));
    }

    static class Person {
        public int age;

        public Person(int age) {
            this.age = age;
            Invariant<Person> inv = Assertions.createInv(p -> p.age > 0);
            assert inv.test(this) : inv;
        }

        public void setAge(int age) {
            Invariant<Person> inv = Assertions.createInv(p -> age > 0);
            this.age = age;
            assert inv.test(this) : inv;
        }

        public int getAge() {
            return this.age;
        }
    }
}
