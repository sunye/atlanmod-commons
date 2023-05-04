package org.atlanmod.commons.assertions;

import org.junit.jupiter.api.Test;

import java.awt.*;
import java.util.HashMap;
import java.util.HashSet;
import java.util.concurrent.TimeUnit;

import static org.atlanmod.commons.Preconditions.requireThat;

import static org.atlanmod.commons.assertions.Assertion.*;
import static org.junit.jupiter.api.Assertions.*;


class AssertTest {

    @Test
    public void AssertionTest() {

        assertTrue(new Assertion().check());
        assertTrue(assertion().message().equals(String.format("Assertion failures in thread %s : \n", Thread.currentThread().getName())));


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
        assertTrue(assertThat(set2).doesNotContain(set).check());
        assertFalse(assertThat(set).isEmpty().check());


    }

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


    @Test
    public void test() {
        HashSet<String> hs = new HashSet<String>();
        System.out.println(assertThat(hs).doesNotContain(10).isEmpty().isNotNull().getClass());
    }


}
