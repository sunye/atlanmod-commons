package org.atlanmod.commons.assertions;

import java.util.Collection;
import java.util.HashMap;

/**
 * The Assertion class provides a set of methods for performing assertions on various types of values.
 * Assertions are used to check that certain conditions are met during the execution of a program.
 */
public class Assertion implements AssertionInterface {

    /**
     * A map of Assertion objects associated with each thread.
     */
    public static HashMap<Thread, Assertion> assertions = new HashMap<Thread, Assertion>();

    /**
     * The result of the assertion check.
     */
    protected boolean check;

    /**
     * The message associated with the assertion.
     */
    protected String message;

    /**
     * The pattern used to format assertion messages.
     */
    static final String PATTERN = "\nExpecting value (%s) to be %s (%s)";

    /**
     * The pattern used to format assertion messages when the assertion fails.
     */
    static final String PATTERNFALSE = "\nExpecting value (%s) not to be %s (%s)";

    /**
     * Constructs a new Assertion object and associates it with the current thread.
     */
    Assertion() {
        assertions.put(Thread.currentThread(), this);
        check = true;
        message = String.format("Assertion failures in thread %s : \n", Thread.currentThread().getName());
    }

    /**
     * Returns the current Assertion object associated with the current thread.
     *
     * @return the current Assertion object
     */
    public static Assertion assertion() {
        return assertions.get(Thread.currentThread());
    }

    /**
     * Returns the message associated with the assertion.
     *
     * @return the assertion message
     */
    public String message() {
        String msg = this.message;
        Assertion.assertions.remove(Thread.currentThread());
        return msg;
    }

    /**
     * Returns the result of the assertion check.
     *
     * @return true if the assertion passed, false otherwise
     */
    public boolean check() {
        return check;
    }

    /**
     * Returns a BooleanAssertion object for performing assertions on boolean values.
     *
     * @param actual the actual value of the variable
     * @return a BooleanAssertion object
     */
    public static BooleanAssertion assertThat(boolean actual) {
        return BooleanAssertion.boolAssertThat(actual);
    }

    /**
     * Returns an IntAssertion object for performing assertions on int values.
     *
     * @param actual the actual value of the variable
     * @return an IntAssertion object
     */
    public static IntAssertion assertThat(int actual) {
        return IntAssertion.intAssertThat(actual);
    }

    /**
     * Returns a LongAssertion object for performing assertions on long values.
     *
     * @param actual the actual value of the variable
     * @return a LongAssertion object
     */
    public static LongAssertion assertThat(long actual) {
        return LongAssertion.longAssertThat(actual);
    }

    /**
     * Returns a ComparableAssertion object for performing assertions on Comparable values.
     *
     * @param actual the actual value of the variable
     * @return a ComparableAssertion object
     */
    public static ComparableAssertion assertThat(Comparable<?> actual) {
        return ComparableAssertion.comparableAssertThat(actual);
    }

    /**
     * Returns a DoubleAssertion object for performing assertions on double values.
     *
     * @param actual the actual value of the variable
     * @return a DoubleAssertion object
     */
    public static DoubleAssertion assertThat(double actual) {
        return DoubleAssertion.doubleAssertThat(actual);
    }

    /**
     * Returns a FloatAssertion object for performing assertions on float values.
     *
     * @param actual the actual value of the variable
     * @return a FloatAssertion object
     */
    public static FloatAssertion assertThat(float actual) {
        return FloatAssertion.floatAssertThat(actual);
    }

    /**
     * Returns a StringAssertion object for performing assertions on String values.
     *
     * @param actual the actual value of the variable
     * @return a StringAssertion object
     */
    public static StringAssertion assertThat(String actual) {
        return StringAssertion.stringAssertThat(actual);
    }

    /**
     * Returns a CollectionAssertion object for performing assertions on Collection values.
     *
     * @param actual the actual value of the variable
     * @return a CollectionAssertion object
     */
    public static CollectionAssertion assertThat(Collection<?> actual) {
        return CollectionAssertion.collectionAssertThat(actual);
    }

    /**
     * Returns an ObjectAssertion object for performing assertions on Object values.
     *
     * @param actual the actual value of the variable
     * @return an ObjectAssertion object
     */
    public static ObjectAssertion assertThat(Object actual) {
        return ObjectAssertion.ObjectAssertThat(actual);
    }

}