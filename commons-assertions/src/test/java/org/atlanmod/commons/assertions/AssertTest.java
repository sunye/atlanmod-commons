package org.atlanmod.commons.assertions;

import org.junit.jupiter.api.Test;

import static org.atlanmod.commons.assertions.Assertion.assertion;
import static org.junit.jupiter.api.Assertions.*;
import static org.atlanmod.commons.assertions.ObjectAssertion.assertThat;

class AssertTest {


    @Test
    public void test()
    {
        Integer a = 7;
        Integer b = 10;

        assert assertThat(a).isNull().isEqualTo(b).check() : assertion.message();
    }

    @Test
    public void test1()
    {
        Integer a = 7;
        Integer b = 10;

        assert assertThat(a).isNotNull().check() : assertion.message();
        assert assertThat(a).isNotEqualTo(b).check : assertion.message();

    }

    @Test
    public void test2()
    {
        Integer a = 7;
        Integer b = 10;


        assert assertThat(a).isInstanceOf( Long.TYPE ).isNull().isEqualTo(b).check() : assertion.message();
    }
}