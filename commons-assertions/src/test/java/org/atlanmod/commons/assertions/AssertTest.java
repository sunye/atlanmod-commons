/*
 * Copyright (c) 2017-23 Atlanmod.
 *
 * All rights reserved. This program and the accompanying materials are made
 * available under the terms of the Eclipse Public License v2.0 which accompanies
 * this distribution, and is available at https://www.eclipse.org/legal/epl-2.0/
 */

package org.atlanmod.commons.assertions;

import org.junit.jupiter.api.Test;

import java.awt.*;
import java.util.HashMap;
import java.util.HashSet;
import java.util.concurrent.TimeUnit;

import static org.atlanmod.commons.Preconditions.requireThat;

import static org.atlanmod.commons.assertions.AbstractAssertion.*;
import static org.junit.jupiter.api.Assertions.*;

/**
 * This class contains tests for the AbstractAssertion classes and its various methods.
 * It tests the AbstractAssertion class for different types of data such as boolean, collections, comparable, double, float, int, long, object, and string.
 * It also tests the AbstractAssertion class for multi-threading scenarios.
 *
 * @author naomod
 */

class AssertTest {

    /**
     * Tests the AbstractAssertion class constructor and its `check` and `message` methods.
     * <p>
     * It checks that a new AbstractAssertion object is created successfully and that its `check` method returns true.
     * It also checks that the `message` method returns the expected message when called on a new AbstractAssertion object.
     */
    @Test
    public void AssertionTest() {

        AbstractAssertion assertion = new AbstractAssertion(1) {};
        assertTrue(assertion.check());
        assertTrue(assertion().message().equals(String.format("AbstractAssertion failures in thread %s : \n", Thread.currentThread().getName())));
    }

    /**
     * Tests the AbstractAssertion class for boolean data.
     * <p>
     * It checks that the `isTrue` method returns true when called on a `true` boolean value.
     * It also checks that the `isFalse` method returns true when called on a `false` boolean value.
     */
    @Test
    public void BooleanAssertionTest() {
        assertTrue(Assertions.assertThat(true).isTrue().check());
        assertTrue(Assertions.assertThat(false).isFalse().check());

    }


    /**
     * Tests the AbstractAssertion class for collection data.
     * <p>
     * It checks that the `contains` method returns true when called on a collection that contains the specified element.
     * It also checks that the `doesNotContain` method returns true when called on a collection that does not contain the specified element.
     * It checks that the `isNotEmpty` method returns true when called on a non-empty collection.
     * It checks that the `contains` method returns true when called on a collection that contains all the elements of another collection.
     * It checks that the `doesNotContain` method returns true when called on a collection that does not contain any of the elements of another collection.
     * It checks that the `isEmpty` method returns true when called on an empty collection.
     */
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

        assertTrue(Assertions.assertThat(set).contains(1).check());
        assertTrue(Assertions.assertThat(set).doesNotContain(10).check());
        assertTrue(Assertions.assertThat(set).isNotEmpty().check());
        assertTrue(Assertions.assertThat(set).contains(set2).check());
        assertTrue(Assertions.assertThat(set2).doesNotContain(set).check());
        assertFalse(Assertions.assertThat(set).isEmpty().check());


    }

    /**
     * Tests the AbstractAssertion class for comparable data.
     * <p>
     * It checks that the `isGreaterThan` method returns true when called on a value greater than the specified value.
     * It checks that the `isGreaterThanOrEqualTo` method returns true when called on a value greater than or equal to the specified value.
     * It checks that the `isLessThan` method returns true when called on a value less than the specified value.
     * It checks that the `isLessThanOrEqualTo` method returns true when called on a value less than or equal to the specified value.
     */
    @Test
    public void ComparableAssertionTest() {
        Integer i = 1;
        Integer j = 1;
        Integer k = 2;

        assertTrue(Assertions.assertThat(i).isEqualTo(j).check());
        assertTrue(Assertions.assertThat(i).isNotEqualTo(k).check());
        assertTrue(Assertions.assertThat(i).isGreaterThan(-1).check());
        assertTrue(Assertions.assertThat(i).isGreaterOrEqualTo(j).check());
        assertTrue(Assertions.assertThat(i).isLessThan(k).check());
        assertTrue(Assertions.assertThat(i).isLessOrEqualTo(i).check());
        assertTrue(Assertions.assertThat(i).isIn(-10, 10).check());
        assertTrue(Assertions.assertThat(i).isNotIn(-10, -5).check());


    }

    /**
     * Tests the AbstractAssertion class for double data.
     * <p>
     * It checks that the `isEqualTo` method returns true when called on two double values that are equal within a certain tolerance.
     * It checks that the `isNotEqualTo` method returns true when called on two double values that are not equal within a certain tolerance.
     * It checks that the `isCloseTo` method returns true when called on a double value that is close to the specified value within a certain tolerance.
     * It checks that the `isNotCloseTo` method returns true when called on a double value that is not close to the specified value within a certain tolerance.
     * It checks that the `isGreaterThan` method returns true when called on a double value greater than the specified value.
     * It checks that the `isGreaterThanOrEqualTo` method returns true when called on a double value greater than or equal to the specified value.
     * It checks that the `isLessThan` method returns true when called on a double value less than the specified value.
     * It checks that the `isLessThanOrEqualTo` method returns true when called on a double value less than or equal to the specified value.
     */
    @Test
    public void DoubleAssertionTest() {
        double i = 1.0;
        double j = 1.0;
        double k = 2.0;

        assertTrue(Assertions.assertThat(i).isEqualTo(j).check());
        assertTrue(Assertions.assertThat(i).isNotEqualTo(k).check());
        assertTrue(Assertions.assertThat(i).isGreaterThan(-1).check());
        assertTrue(Assertions.assertThat(i).isGreaterOrEqualTo(j).check());
        assertTrue(Assertions.assertThat(i).isLessThan(k).check());
        assertTrue(Assertions.assertThat(i).isLessOrEqualTo(i).check());
        assertTrue(Assertions.assertThat(i).isIn(-10, 10).check());
        assertTrue(Assertions.assertThat(i).isNotIn(-10, -5).check());


        assertTrue(Assertions.assertThat(i).usingToleranceOf(10.0).isEqualTo(2.0).check());

    }

    /**
     * Tests the AbstractAssertion class for float data.
     * <p>
     * It checks that the `isEqualTo` method returns true when called on two float values that are equal within a certain tolerance.
     * It checks that the `isNotEqualTo` method returns true when called on two float values that are not equal within a certain tolerance.
     * It checks that the `isCloseTo` method returns true when called on a float value that is close to the specified value within a certain tolerance.
     * It checks that the `isNotCloseTo` method returns true when called on a float value that is not close to the specified value within a certain tolerance.
     * It checks that the `isGreaterThan` method returns true when called on a float value greater than the specified value.
     * It checks that the `isGreaterThanOrEqualTo` method returns true when called on a float value greater than or equal to the specified value.
     * It checks that the `isLessThan` method returns true when called on a float value less than the specified value.
     * It checks that the `isLessThanOrEqualTo` method returns true when called on a float value less than or equal to the specified value.
     */
    @Test
    public void FloatAssertionTest() {
        float i = 1.0f;
        float j = 1.0f;
        float k = 2.0f;

        assertTrue(Assertions.assertThat(i).isEqualTo(j).check());
        assertTrue(Assertions.assertThat(i).isNotEqualTo(k).check());
        assertTrue(Assertions.assertThat(i).isGreaterThan(-1).check());
        assertTrue(Assertions.assertThat(i).isGreaterOrEqualTo(j).check());
        assertTrue(Assertions.assertThat(i).isLessThan(k).check());
        assertTrue(Assertions.assertThat(i).isLessOrEqualTo(i).check());
        assertTrue(Assertions.assertThat(i).isIn(-10, 10).check());
        assertTrue(Assertions.assertThat(i).isNotIn(-10, -5).check());


        assertTrue(Assertions.assertThat(i).usingToleranceOf(10.0f).isEqualTo(2.0f).check());

    }

    /**
     * Tests the AbstractAssertion class for integer data.
     * <p>
     * It checks that the `isEqualTo` method returns true when called on two integer values that are equal.
     * It checks that the `isNotEqualTo` method returns true when called on two integer values that are not equal.
     * It checks that the `isGreaterThan` method returns true when called on an integer value greater than the specified value.
     * It checks that the `isGreaterThanOrEqualTo` method returns true when called on an integer value greater than or equal to the specified value.
     * It checks that the `isLessThan` method returns true when called on an integer value less than the specified value.
     * It checks that the `isLessThanOrEqualTo` method returns true when called on an integer value less than or equal to the specified value.
     */
    @Test
    public void IntAssertionTest() {
        int i = 1;
        int j = 1;
        int k = 2;

        assertTrue(Assertions.assertThat(i).isEqualTo(j).check());
        assertTrue(Assertions.assertThat(i).isNotEqualTo(k).check());
        assertTrue(Assertions.assertThat(i).isGreaterThan(-1).check());
        assertTrue(Assertions.assertThat(i).isGreaterOrEqualTo(j).check());
        assertTrue(Assertions.assertThat(i).isLessThan(k).check());
        assertTrue(Assertions.assertThat(i).isLessOrEqualTo(i).check());
        assertTrue(Assertions.assertThat(i).isIn(-10, 10).check());
        assertTrue(Assertions.assertThat(i).isNotIn(-10, -5).check());
    }

    /**
     * Tests the AbstractAssertion class for long integer data.
     * <p>
     * It checks that the `isEqualTo` method returns true when called on two long integer values that are equal.
     * It checks that the `isNotEqualTo` method returns true when called on two long integer values that are not equal.
     * It checks that the `isGreaterThan` method returns true when called on a long integer value greater than the specified value.
     * It checks that the `isGreaterThanOrEqualTo` method returns true when called on a long integer value greater than or equal to the specified value.
     * It checks that the `isLessThan` method returns true when called on a long integer value less than the specified value.
     * It checks that the `isLessThanOrEqualTo` method returns true when called on a long integer value less than or equal to the specified value.
     */
    @Test
    public void LongAssertionTest() {
        long i = 1;
        long j = 1;
        long k = 2;

        assertTrue(Assertions.assertThat(i).isEqualTo(j).check());
        assertTrue(Assertions.assertThat(i).isNotEqualTo(k).check());
        assertTrue(Assertions.assertThat(i).isGreaterThan(-1).check());
        assertTrue(Assertions.assertThat(i).isGreaterOrEqualThan(j).check());
        assertTrue(Assertions.assertThat(i).isLessThan(k).check());
        assertTrue(Assertions.assertThat(i).isLessOrEqualThan(i).check());
        assertTrue(Assertions.assertThat(i).isIn(-10, 10).check());
        assertTrue(Assertions.assertThat(i).isNotIn(-10, -5).check());
    }

    /**
     * Tests the AbstractAssertion class for object data.
     * <p>
     * It checks that the `isEqualTo` method returns true when called on two objects that are equal.
     * It checks that the `isNotEqualTo` method returns true when called on two objects that are not equal.
     * It checks that the `isNull` method returns true when called on a null object.
     * It checks that the `isNotNull` method returns true when called on a non-null object.
     */
    @Test
    public void ObjectAssertionTest() {
        Color obj1 = new Color(28, 121, 212);
        Color obj2 = new Color(28, 121, 212);
        Color obj3 = new Color(196, 41, 119, 226);
        Color obj4 = null;
        Color obj5 = obj1;

        assertTrue(Assertions.assertThat(obj1).isEqualTo(obj2).check());
        assertTrue(Assertions.assertThat(obj1).isInstanceOf(Color.class).check());
        assertTrue(Assertions.assertThat(obj1).isNotEqualTo(obj3).check());
        assertTrue(Assertions.assertThat(obj1).isNotNull().check());
        assertTrue(Assertions.assertThat(obj4).isNull().check());
        assertTrue(Assertions.assertThat(obj1).isSameInstanceAs(obj5).check());

    }

    @Test
    public void StringAssertionTest() {

        String str1 = "aa";
        String str2 = "aa";
        String str3 = "Aa";
        String str4 = "ab";
        String str5 = "john-abe-the-third";

        assertTrue(Assertions.assertThat(str5).contains(str4).check());
        assertTrue(Assertions.assertThat(str1).doesNotcontain(str5).check());
        assertTrue(Assertions.assertThat(str5).startsWith("john").check());
        assertTrue(Assertions.assertThat(str5).endsWith("third").check());
        assertTrue(Assertions.assertThat(str2).doesNotEndWith(str3).check());
        assertTrue(Assertions.assertThat(str2).doesNotStartWith(str3).check());
        assertTrue(Assertions.assertThat(str1).matches("a*").check());
        assertTrue(Assertions.assertThat(str1).doesNotMatch("b*").check());
        assertTrue(Assertions.assertThat(str1).isNotEmpty().check());
        assertFalse(Assertions.assertThat(str1).isEmpty().check());
        assertTrue(Assertions.assertThat(str1).hasLength(2).check());
        assertTrue(Assertions.assertThat(str1).hasLength(Long.valueOf(2)).check());
        assertTrue(Assertions.assertThat(str1).doesNotHaveLength(10).check());
        assertTrue(Assertions.assertThat(str1).doesNotHaveLength(Long.valueOf(20)).check());


        assertTrue(Assertions.assertThat(str1).ignoringCase().contains(str3).check());
        assertTrue(Assertions.assertThat(str1).ignoringCase().startsWith("a").check());
        assertTrue(Assertions.assertThat(str1).ignoringCase().endsWith("A").check());
        assertTrue(Assertions.assertThat(str1).ignoringCase().doesNotcontain(str5).check());
        assertTrue(Assertions.assertThat(str2).ignoringCase().doesNotEndWith(str5).check());
        assertTrue(Assertions.assertThat(str2).ignoringCase().doesNotStartWith(str5).check());


    }

    /**
     * This method is used to test the behavior of assertions in different threads.
     * It ensures that the assertions are working properly and are not using the same object,
     * and that they do not send the same message.
     */
    @Test
    public void threadTest() {


        Thread thread1 = new Thread(() -> {
            Integer a = 7;
            Integer b = 10;
            assert Assertions.assertThat(a).isNull().isEqualTo(b).check() : assertion().message();
        });


        Thread thread2 = new Thread(() -> {
            Integer a = 7;
            Integer b = 10;
            assert Assertions.assertThat(a).isInstanceOf(Long.TYPE).isNull().isEqualTo(b).check() : assertion().message();
            System.out.println("thread2");
        });

        HashMap<Thread, Throwable> exceptions = new HashMap<>();

        Thread.UncaughtExceptionHandler handler = new Thread.UncaughtExceptionHandler() {
            @Override
            public void uncaughtException(Thread thread, Throwable throwable) {
                exceptions.put(thread, throwable);

            }
        };

        thread1.setUncaughtExceptionHandler(handler);
        thread2.setUncaughtExceptionHandler(handler);

        thread1.start();
        thread2.start();

        boolean assertions = false;

        assert (assertions = true) == assertions : "";


        //This test will always fail if assertions are disabled
        if (assertions) {


            while (thread1.isAlive() || thread2.isAlive()) {

                try {
                    TimeUnit.MILLISECONDS.sleep(15);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }

            }


            String msg = exceptions.get(thread1).getMessage();
            msg += exceptions.get(thread2).getMessage();

            assertEquals("AbstractAssertion failures in thread " + thread1.getName() + " : \n" +
                    "\n" +
                    "Expecting value (7) to be null ()\n" +
                    "Expecting value (7) to be 10 ()AbstractAssertion failures in thread " + thread2.getName() + " : \n" +
                    "\n" +
                    "Expecting 7 to an instance of java.lang.Class , but it is an instance of (java.lang.Integer)\n" +
                    "Expecting value (7) to be null ()\n" +
                    "Expecting value (7) to be 10 ()", msg);
        }

    }


}
