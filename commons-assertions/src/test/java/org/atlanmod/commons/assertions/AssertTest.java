package org.atlanmod.commons.assertions;

import org.junit.jupiter.api.Test;

import java.util.concurrent.TimeUnit;

import static org.atlanmod.commons.assertions.Assertion.assertion;
import static org.junit.jupiter.api.Assertions.*;
import static org.atlanmod.commons.assertions.Assertion.*;

class AssertTest {


    @Test
    public void test() {
        Integer a = 7;
        Integer b = 10;

        assert assertThat(a).isNull().isEqualTo(b).check() : assertion().message();
    }

    @Test
    public void test1() {
        Integer a = 7;
        Integer b = 10;

        assert assertThat(a).isNotNull().check() : assertion().message();
        assert assertThat(a).isNotEqualTo(b).check : assertion().message();

    }

    @Test
    public void test2() {
        Integer a = 7;
        Integer b = 10;


        assert assertThat(a).isInstanceOf(Long.TYPE).isNull().isEqualTo(b).check() : assertion().message();
    }


    @Test
    public void ThreadTest() {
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


        thread1.start();
        thread2.start();

        try {
            TimeUnit.SECONDS.sleep(1);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    @Test
    public void boolTest()
    {
        assert  assertThat(true).isFalse().check() : assertion().message();
        assert  assertThat(false).isTrue().check() : assertion().message();
    }

}