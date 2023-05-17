package org.atlanmod.commons.assertions;

import org.junit.jupiter.api.Test;

import static org.atlanmod.commons.assertions.Assertion.*;

public class InvariantAssertionTest {
    public class Person {
        public int age;

        public Person(int age) {
            this.age = age;
            Assertion.Invariant<Person> inv = Assertion.createInv(p -> p.age > 0);
            assertThat(this).checkInvariant(inv);
        }

        public void setAge(int age) {
            Assertion.Invariant<Person> inv = Assertion.createInv(p -> age > 0);
            assertThat(this).checkInvariant(inv);
            this.age = age;
        }

        public int getAge() {
            return this.age;
        }
    }


    Person p1 = new Person(14);

    @Test
    void testInvariantTrue() {
        Assertion.Invariant i;
        i = Assertion.createInv((Person p1) -> {
            boolean b = p1.age == 15;
            return b;
        });
        assertThat(p1).checkInvariant(i);
    }
}
