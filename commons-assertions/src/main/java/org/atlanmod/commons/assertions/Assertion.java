package org.atlanmod.commons.assertions;

import java.util.Collection;
import java.util.Date;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.io.File;
import java.util.function.Predicate;

/**
 * The Assertion class provides a set of methods for performing assertions on various types of values.
 * Assertions are used to check that certain conditions are met during the execution of a program.
 */
public class Assertion implements AssertionInterface {

    final Object actualValue;

    /**
     * A map of Assertion objects associated with each thread.
     */
    public static ConcurrentMap<Thread, Assertion> assertions = new ConcurrentHashMap<>();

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
     * Ensure that assertions are enabled using {@code -ea} flag in the JVM
     */
    public static boolean isActive;

    /**
     * Constructs a new Assertion object and associates it with the current thread.
     */
    Assertion(Object actualValue) {
        this.actualValue = actualValue;
        isActive = false;
        assert (isActive = true) == isActive;
        check = true;
        message = String.format("Assertion failures in thread %s : \n", Thread.currentThread().getName());
        if (isActive)
            assertions.put(Thread.currentThread(), this);
    }

    /**
     * Returns the current Assertion object associated with the current thread.
     */
    public static Assertion assertion() {
        if (isActive && assertions.containsKey(Thread.currentThread()))
            return assertions.get(Thread.currentThread());
        else
            return null;
    }

    /**
     * Returns the message associated with the assertion.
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
     */
    public static BooleanAssertion assertThat(boolean actual) {
        return BooleanAssertion.boolAssertThat(actual);
    }

    /**
     * Returns an IntAssertion object for performing assertions on int values.
     *
     * @param actual the actual value of the variable
     */
    public static IntAssertion assertThat(int actual) {
        return IntAssertion.intAssertThat(actual);
    }

    /**
     * Returns a LongAssertion object for performing assertions on long values.
     *
     * @param actual the actual value of the variable
     */
    public static LongAssertion assertThat(long actual) {
        return LongAssertion.longAssertThat(actual);
    }

    /**
     * Returns a ComparableAssertion object for performing assertions on Comparable values.
     *
     * @param actual the actual value of the variable
     */
    public static ComparableAssertion<?, Comparable> assertThat(Comparable<?> actual) {
        return ComparableAssertion.comparableAssertThat(actual);
    }

    /**
     * Returns a DoubleAssertion object for performing assertions on double values.
     *
     * @param actual the actual value of the variable
     */
    public static DoubleAssertion assertThat(double actual) {
        return DoubleAssertion.doubleAssertThat(actual);
    }

    /**
     * Returns a DateAssertion object for performing assertions on Date values.
     *
     * @param actual the actual value of the variable
     */
    public static DateAssertion assertThat(Date actual) {
        return DateAssertion.dateAssertThat(actual);
    }


    /**
     * Returns a FloatAssertion object for performing assertions on float values.
     *
     * @param actual the actual value of the variable
     */
    public static FloatAssertion assertThat(float actual) {
        return FloatAssertion.floatAssertThat(actual);
    }

    /**
     * Returns a StringAssertion object for performing assertions on String values.
     *
     * @param actual the actual value of the variable
     */
    public static StringAssertion assertThat(String actual) {
        return StringAssertion.stringAssertThat(actual);
    }

    /**
     * Returns a CollectionAssertion object for performing assertions on Collection values.
     *
     * @param actual the actual value of the variable
     */
    public static <T> CollectionAssertion<?, Collection<? extends T>> assertThat(Collection<?> actual) {
        return CollectionAssertion.collectionAssertThat(actual);
    }

    /**
     * Returns an ObjectAssertion object for performing assertions on Object values.
     *
     * @param actual the actual value of the variable
     */
    public static <T> ObjectAssertion<?, T> assertThat(Object actual) {
        return ObjectAssertion.ObjectAssertThat(actual);
    }

    /**
     * Return a UnidirectionalAssertion object for performing assertions on UnidirectionalWrapper values.
     *
     * @param actual the actual value
     */
    public static UnidirectionalAssertion<?, UnidirectionalWrapper> assertThat(UnidirectionalWrapper<?> actual) {
        return UnidirectionalAssertion.assertThatAssociation(actual);
    }

    /**
     * Return a BidirectionalAssertion object for performing assertions on BidirectionalWrapper values.
     *
     * @param actual the actual value
     */
    public static BidirectionalAssertion<?, BidirectionalWrapper> assertThat(BidirectionalWrapper<?> actual) {
        return BidirectionalAssertion.assertThatAssociation(actual);
    }

    /**
     * Return a FileAssertion object for performing assertions on File values.
     *
     * @param actual the actual value
     */
    public static FileAssertion assertThat(File actual) {
        return FileAssertion.FileAssertThat(actual);
    }

    @Override
    public String toString() {
        return Objects.requireNonNull(assertion()).message();
    }

    public interface Invariant<T> {
        boolean test(T obj);
    }

    public <T> void checkInvariant(Invariant<T> inv) {
        if (!inv.test((T) actualValue)) {
            check = false;
            message += String.format("\nExpecting actual (%s) to respect invariant (%s), but it does not", actualValue, inv);
        }
    }

    public static <T> Invariant<T> createInv(Predicate<T> predicate) {
        return obj -> predicate.test(obj);
    }

}