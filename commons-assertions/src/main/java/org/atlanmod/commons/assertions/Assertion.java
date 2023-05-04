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

    /**
     * Get the current assertion
     *
     * @return current assertion
     */
    public static Assertion assertion() {
        return assertions.get(Thread.currentThread());
    }

    /**
     * The message associated with the assertion
     *
     * @return Assertion message
     */
    public String message() {
        String msg = this.message;
        Assertion.assertions.remove(Thread.currentThread());
        return msg;
    }

    /**
     * Wether the assertion failed or not
     *
     * @return a boolean, indicating assertion success or failure
     */
    public boolean check() {
        return check;
    }


    /**
     * Assert that actual is...
     *
     * @param actual the actual value of the variable
     */
    public static BooleanAssertion assertThat(boolean actual) {
        return BooleanAssertion.boolAssertThat(actual);
    }

    /**
     * Assert that actual is...
     *
     * @param actual the actual value of the variable
     */
    public static IntAssertion assertThat(int actual) {
        return IntAssertion.intAssertThat(actual);
    }

    /**
     * Assert that actual is...
     *
     * @param actual the actual value of the variable
     */
    public static LongAssertion assertThat(long actual) {
        return LongAssertion.longAssertThat(actual);
    }

    /**
     * Assert that actual is...
     *
     * @param actual the actual value of the variable
     */
    public static ComparableAssertion assertThat(Comparable<?> actual) {
        return ComparableAssertion.comparableAssertThat(actual);
    }

    /**
     * Assert that actual is...
     *
     * @param actual the actual value of the variable
     */
    public static DoubleAssertion assertThat(double actual) {
        return DoubleAssertion.doubleAssertThat(actual);
    }

    /**
     * Assert that actual is...
     *
     * @param actual the actual value of the variable
     */
    public static FloatAssertion assertThat(float actual) {
        return FloatAssertion.floatAssertThat(actual);
    }

    /**
     * Assert that actual is...
     *
     * @param actual the actual value of the variable
     */
    public static StringAssertion assertThat(String actual) {
        return StringAssertion.stringAssertThat(actual);
    }

    /**
     * Assert that actual is...
     *
     * @param actual the actual value of the variable
     */
    public static CollectionAssertion assertThat(Collection<?> actual) {
        return CollectionAssertion.collectionAssertThat(actual);
    }

    /**
     * Assert that actual is...
     *
     * @param actual the actual value of the variable
     */
    public static ObjectAssertion assertThat(Object actual) {
        return ObjectAssertion.ObjectAssertThat(actual);
    }

}
