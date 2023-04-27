package org.atlanmod.commons.assertions;

import org.junit.jupiter.api.Test;

import java.util.HashSet;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.atlanmod.commons.assertions.Assertion.*;

class AssertTest {

    @Test
    public void AssertionTest() {

        assertTrue(new Assertion().check());

    }

    @Test
    public void BooleanAssertionTest() {
        assertTrue(assertThat(true).isTrue().check());
        assertTrue(assertThat(false).isFalse().check());

    }

    @Test
    public void CollectionAssertionTest() {
        HashSet<Integer> set;
        set = new HashSet<Integer>();
        set.add(1);
        set.add(2);
        set.add(3);
        set.add(4);

        HashSet<Integer> set2;
        set2 = new HashSet<Integer>();
        set2.add(1);
        set2.add(2);

        assertTrue(assertThat(set).contains(1).check());
        assertTrue(assertThat(set).doesNotContain(10).check());
        assertTrue(assertThat(set).isNotEmpty().check());
        assertTrue(assertThat(set).contains(set2).check());
        assertFalse(assertThat(set).isEmpty().check());


    }

    @Test
    public void ComparableAssertionTest() {
        Integer i = 1;
        Integer j = 1;
        Integer k = 2;

        assertTrue(assertThat(i).isEqualTo(j).check());
        assertTrue(assertThat(i).isGreaterThan(-1).check());
        assertTrue(assertThat(i).isGreaterOrEqualThan(j).check());
        assertTrue(assertThat(i).isLessThan(k).check());
        assertTrue(assertThat(i).isLessOrEqualThan(i).check());
        assertTrue(assertThat(i).isIn(-10, 10).check());
        assertTrue(assertThat(i).isNotIn(-10, -5).check());


    }

    @Test
    public void DoubleAssertionTest() {
        double i = 1.0;
        double j = 1.0;
        double k = 2.0;

        assertTrue(assertThat(i).isEqualTo(j).check());
        assertTrue(assertThat(i).isGreaterThan(-1).check());
        assertTrue(assertThat(i).isGreaterOrEqualThan(j).check());
        assertTrue(assertThat(i).isLessThan(k).check());
        assertTrue(assertThat(i).isLessOrEqualThan(i).check());
        assertTrue(assertThat(i).isIn(-10, 10).check());
        assertTrue(assertThat(i).isNotIn(-10, -5).check());


        assertTrue(assertThat(i).usingToleranceOf(10.0).isEqualTo(2.0).check());

    }

    @Test
    public void FloatAssertionTest() {
        float i = 1.0f;
        float j = 1.0f;
        float k = 2.0f;

        assertTrue(assertThat(i).isEqualTo(j).check());
        assertTrue(assertThat(i).isGreaterThan(-1).check());
        assertTrue(assertThat(i).isGreaterOrEqualThan(j).check());
        assertTrue(assertThat(i).isLessThan(k).check());
        assertTrue(assertThat(i).isLessOrEqualThan(i).check());
        assertTrue(assertThat(i).isIn(-10, 10).check());
        assertTrue(assertThat(i).isNotIn(-10, -5).check());


        assertTrue(assertThat(i).usingToleranceOf(10.0f).isEqualTo(2.0f).check());

    }

    @Test
    public void IntAssertionTest() {
        int i = 1;
        int j = 1;
        int k = 2;

        assertTrue(assertThat(i).isEqualTo(j).check());
        assertTrue(assertThat(i).isGreaterThan(-1).check());
        assertTrue(assertThat(i).isGreaterOrEqualThan(j).check());
        assertTrue(assertThat(i).isLessThan(k).check());
        assertTrue(assertThat(i).isLessOrEqualThan(i).check());
        assertTrue(assertThat(i).isIn(-10, 10).check());
        assertTrue(assertThat(i).isNotIn(-10, -5).check());
    }

    @Test
    public void LongAssertionTest() {
        long i = 1;
        long j = 1;
        long k = 2;

        assertTrue(assertThat(i).isEqualTo(j).check());
        assertTrue(assertThat(i).isGreaterThan(-1).check());
        assertTrue(assertThat(i).isGreaterOrEqualThan(j).check());
        assertTrue(assertThat(i).isLessThan(k).check());
        assertTrue(assertThat(i).isLessOrEqualThan(i).check());
        assertTrue(assertThat(i).isIn(-10, 10).check());
        assertTrue(assertThat(i).isNotIn(-10, -5).check());
    }

    @Test
    public void ObjectAssertionTest() {

    }

    @Test
    public void StringAssertionTest() {

    }


}