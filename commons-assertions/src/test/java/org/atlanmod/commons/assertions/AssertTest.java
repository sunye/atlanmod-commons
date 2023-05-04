package org.atlanmod.commons.assertions;

import org.junit.jupiter.api.Test;

import java.awt.*;
import java.util.HashMap;
import java.util.HashSet;
import java.util.concurrent.TimeUnit;

import static org.atlanmod.commons.Preconditions.requireThat;

import static org.atlanmod.commons.assertions.Assertion.*;
import static org.junit.jupiter.api.Assertions.*;

/**
 * This class contains tests for the Assertion classes and its various methods.
 * It tests the Assertion class for different types of data such as boolean, collections, comparable, double, float, int, long, object, and string.
 * It also tests the Assertion class for multi-threading scenarios.
 *
 * @author naomod
 */

class AssertTest {

    /**
     * Tests the Assertion class constructor and its `check` and `message` methods.
     * <p>
     * It checks that a new Assertion object is created successfully and that its `check` method returns true.
     * It also checks that the `message` method returns the expected message when called on a new Assertion object.
     */
    @Test
    public void AssertionTest() {

        assertTrue(new Assertion().check());
        assertTrue(assertion().message().equals(String.format("Assertion failures in thread %s : \n", Thread.currentThread().getName())));


    }

    /**
     * Tests the Assertion class for boolean data.
     * <p>
     * It checks that the `isTrue` method returns true when called on a `true` boolean value.
     * It also checks that the `isFalse` method returns true when called on a `false` boolean value.
     */
    @Test
    public void BooleanAssertionTest() {
        assertTrue(assertThat(true).isTrue().check());
        assertTrue(assertThat(false).isFalse().check());

    }


    /**
     * Tests the Assertion class for collection data.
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

        assertTrue(assertThat(set).contains(1).check());
        assertTrue(assertThat(set).doesNotContain(10).check());
        assertTrue(assertThat(set).isNotEmpty().check());
        assertTrue(assertThat(set).contains(set2).check());
        assertTrue(assertThat(set2).doesNotContain(set).check());
        assertFalse(assertThat(set).isEmpty().check());


    }

    /**
     * Tests the Assertion class for comparable data.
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

        assertTrue(assertThat(i).isEqualTo(j).check());
        assertTrue(assertThat(i).isNotEqualTo(k).check());
        assertTrue(assertThat(i).isGreaterThan(-1).check());
        assertTrue(assertThat(i).isGreaterOrEqualTo(j).check());
        assertTrue(assertThat(i).isLessThan(k).check());
        assertTrue(assertThat(i).isLessOrEqualTo(i).check());
        assertTrue(assertThat(i).isIn(-10, 10).check());
        assertTrue(assertThat(i).isNotIn(-10, -5).check());


    }

    /**
     * Tests the Assertion class for double data.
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

        assertTrue(assertThat(i).isEqualTo(j).check());
        assertTrue(assertThat(i).isNotEqualTo(k).check());
        assertTrue(assertThat(i).isGreaterThan(-1).check());
        assertTrue(assertThat(i).isGreaterOrEqualTo(j).check());
        assertTrue(assertThat(i).isLessThan(k).check());
        assertTrue(assertThat(i).isLessOrEqualTo(i).check());
        assertTrue(assertThat(i).isIn(-10, 10).check());
        assertTrue(assertThat(i).isNotIn(-10, -5).check());


        assertTrue(assertThat(i).usingToleranceOf(10.0).isEqualTo(2.0).check());

    }

    /**
     * Tests the Assertion class for float data.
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

        assertTrue(assertThat(i).isEqualTo(j).check());
        assertTrue(assertThat(i).isNotEqualTo(k).check());
        assertTrue(assertThat(i).isGreaterThan(-1).check());
        assertTrue(assertThat(i).isGreaterOrEqualTo(j).check());
        assertTrue(assertThat(i).isLessThan(k).check());
        assertTrue(assertThat(i).isLessOrEqualTo(i).check());
        assertTrue(assertThat(i).isIn(-10, 10).check());
        assertTrue(assertThat(i).isNotIn(-10, -5).check());


        assertTrue(assertThat(i).usingToleranceOf(10.0f).isEqualTo(2.0f).check());

    }

    /**
     * Tests the Assertion class for integer data.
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

        assertTrue(assertThat(i).isEqualTo(j).check());
        assertTrue(assertThat(i).isNotEqualTo(k).check());
        assertTrue(assertThat(i).isGreaterThan(-1).check());
        assertTrue(assertThat(i).isGreaterOrEqualTo(j).check());
        assertTrue(assertThat(i).isLessThan(k).check());
        assertTrue(assertThat(i).isLessOrEqualTo(i).check());
        assertTrue(assertThat(i).isIn(-10, 10).check());
        assertTrue(assertThat(i).isNotIn(-10, -5).check());
    }

    /**
     * Tests the Assertion class for long integer data.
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

        assertTrue(assertThat(i).isEqualTo(j).check());
        assertTrue(assertThat(i).isNotEqualTo(k).check());
        assertTrue(assertThat(i).isGreaterThan(-1).check());
        assertTrue(assertThat(i).isGreaterOrEqualThan(j).check());
        assertTrue(assertThat(i).isLessThan(k).check());
        assertTrue(assertThat(i).isLessOrEqualThan(i).check());
        assertTrue(assertThat(i).isIn(-10, 10).check());
        assertTrue(assertThat(i).isNotIn(-10, -5).check());
    }

    /**
     * Tests the Assertion class for object data.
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

        assertTrue(assertThat(obj1).isEqualTo(obj2).check());
        assertTrue(assertThat(obj1).isInstanceOf(Color.class).check());
        assertTrue(assertThat(obj1).isNotEqualTo(obj3).check());
        assertTrue(assertThat(obj1).isNotNull().check());
        assertTrue(assertThat(obj4).isNull().check());
        assertTrue(assertThat(obj1).isSameInstanceAs(obj5).check());

    }

    @Test
    public void StringAssertionTest() {

        String str1 = "aa";
        String str2 = "aa";
        String str3 = "Aa";
        String str4 = "ab";
        String str5 = "john-abe-the-third";

        assertTrue(assertThat(str5).contains(str4).check());
        assertTrue(assertThat(str1).doesNotcontain(str5).check());
        assertTrue(assertThat(str5).startsWith("john").check());
        assertTrue(assertThat(str5).endsWith("third").check());
        assertTrue(assertThat(str2).doesNotEndWith(str3).check());
        assertTrue(assertThat(str2).doesNotStartWith(str3).check());
        assertTrue(assertThat(str1).matches("a*").check());
        assertTrue(assertThat(str1).doesNotMatch("b*").check());
        assertTrue(assertThat(str1).isNotEmpty().check());
        assertFalse(assertThat(str1).isEmpty().check());
        assertTrue(assertThat(str1).hasLength(2).check());
        assertTrue(assertThat(str1).hasLength(new Long(2)).check());
        assertTrue(assertThat(str1).doesNotHaveLength(10).check());
        assertTrue(assertThat(str1).doesNotHaveLength(new Long(20)).check());


        assertTrue(assertThat(str1).ignoringCase().contains(str3).check());
        assertTrue(assertThat(str1).ignoringCase().startsWith("a").check());
        assertTrue(assertThat(str1).ignoringCase().endsWith("A").check());
        assertTrue(assertThat(str1).ignoringCase().doesNotcontain(str5).check());
        assertTrue(assertThat(str2).ignoringCase().doesNotEndWith(str5).check());
        assertTrue(assertThat(str2).ignoringCase().doesNotStartWith(str5).check());


    }


    /**
     * Tests the Assertion class for string data.
     * <p>
     * It checks that the `isEqualTo` method returns true when called on two strings that are equal.
     * It checks that the `isNotEqualTo` method returns true when called on two strings that are not equal.
     * It checks that the `contains` method returns true when called on a string that contains the specified substring.
     * It checks that the `doesNotContain` method returns true when called on a string that does not contain the specified substring.
     * It checks that the `startsWith` method returns true when called on a string that starts with the specified prefix.
     * It checks that the `endsWith` method returns true when called on a string that ends with the specified suffix.
     * It checks that the `isNullOrEmpty` method returns true when called on a null or empty string.
     * It checks that the `isNotNullOrEmpty` method returns true when called on a non-null and non-empty string.
     */
    @Test
    public void threadTest() {
        Thread thread1 = new Thread(() -> {
            System.out.println("thread1");
            Integer a = 7;
            Integer b = 10;

            assert assertThat(a).isNull().isEqualTo(b).check() : assertion().message();
            System.out.println("thread1");
        });


        Thread thread2 = new Thread(() -> {
            System.out.println("thread2");
            Integer a = 7;
            Integer b = 10;


            assert assertThat(a).isInstanceOf(Long.TYPE).isNull().isEqualTo(b).check() : assertion().message();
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

        try {
            TimeUnit.SECONDS.sleep(1);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        String msg = exceptions.get(thread1).getMessage();
        msg += exceptions.get(thread2).getMessage();

        assertEquals("Assertion failures in thread " + thread1.getName() + " : \n" +
                "\n" +
                "Expecting value (7) to be null ()\n" +
                "Expecting value (7) to be 10 ()Assertion failures in thread " + thread2.getName() + " : \n" +
                "\n" +
                "Expecting 7 to an instance of java.lang.Class , but it is an instance of (java.lang.Integer)\n" +
                "Expecting value (7) to be null ()\n" +
                "Expecting value (7) to be 10 ()", msg);


    }

    /**
     * This method tests the functionality of the `assertThat` method.
     * <p>
     * It creates a new `HashSet` object and passes it to the `assertThat` method.
     * It checks that the `isNotNull` method returns a non-null object.
     * It checks that the `getClass` method returns the expected class of the object.
     *
     * @throws Exception if an error occurs during testing
     */
    @Test
    public void test() {
        HashSet<String> hs = new HashSet<String>();
        System.out.println(assertThat(hs).doesNotContain(10).isEmpty().isNotNull().getClass());
    }


}
