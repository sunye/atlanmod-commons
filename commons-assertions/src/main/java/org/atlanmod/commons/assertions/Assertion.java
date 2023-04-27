package org.atlanmod.commons.assertions;

import java.util.Collection;
import java.util.HashMap;

public class Assertion implements AssertionInterface {

    public static HashMap<Thread, Assertion> assertions = new HashMap<Thread, Assertion>();

    protected boolean check;
    protected String message;

    static final String PATTERN = "\nExpecting value (%s) to be %s (%s)";
    static final String PATTERNFALSE = "\nExpecting value (%s) not to be %s (%s)";

    Assertion() {
        assertions.put(Thread.currentThread(), this);
        check = true;
        message = String.format("Assertion failures in thread %s : \n", Thread.currentThread().getName());

    }

    public static Assertion assertion() {
        return assertions.get(Thread.currentThread());
    }


    public String message() {
        String msg = this.message;
        Assertion.assertions.remove(Thread.currentThread());
        return msg;
    }

    public boolean check() {
        return check;
    }


    public static BooleanAssertion assertThat(boolean actual) {
        return BooleanAssertion.boolAssertThat(actual);
    }

    public static IntAssertion assertThat(int actual) {
        return IntAssertion.intAssertThat(actual);
    }

    public static LongAssertion assertThat(long actual) {
        return LongAssertion.longAssertThat(actual);
    }

    public static ComparableAssertion assertThat(Comparable<?> actual) {
        return ComparableAssertion.comparableAssertThat(actual);
    }

    public static DoubleAssertion assertThat(double actual) {
        return DoubleAssertion.doubleAssertThat(actual);
    }

    public static FloatAssertion assertThat(float actual) {
        return FloatAssertion.floatAssertThat(actual);
    }

    public static StringAssertion assertThat(String actual) {
        return StringAssertion.stringAssertThat(actual);
    }

    public static CollectionAssertion assertThat(Collection<?> actual) {
        return CollectionAssertion.collectionAssertThat(actual);
    }

    public static ObjectAssertion assertThat(Object actual) {
        return ObjectAssertion.ObjectAssertThat(actual);
    }

}
