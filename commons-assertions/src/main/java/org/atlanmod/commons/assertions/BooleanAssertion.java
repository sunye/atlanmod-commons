package org.atlanmod.commons.assertions;

/**
 * The BooleanAssertion class provides a set of methods for performing assertions on boolean values.
 * Assertions are used to check that certain conditions are met during the execution of a program.
 */
public class BooleanAssertion extends Assertion implements BooleanAssertionInterface {

    /**
     * The actual value of the boolean variable being asserted.
     */
    private boolean value;

    /**
     * Constructs a new BooleanAssertion object with the specified actual value.
     *
     * @param actual the actual value of the boolean variable being asserted
     */
    private BooleanAssertion(boolean actual) {
        super();
        value = actual;
    }

    /**
     * Returns a new BooleanAssertion object with the specified actual value.
     *
     * @param actual the actual value of the boolean variable being asserted
     * @return a new BooleanAssertion object
     */
    public static BooleanAssertion boolAssertThat(boolean actual) {
        new BooleanAssertion(actual);
        return (BooleanAssertion) assertion();
    }

    /**
     * Asserts that the actual value is true.
     *
     * @return this BooleanAssertion object
     */
    @Override
    public BooleanAssertion isTrue() {
        if (value != true) {
            check = false;
            message += String.format(PATTERN, value, true, "");
        }

        return this;
    }

    /**
     * Asserts that the actual value is false.
     *
     * @return this BooleanAssertion object
     */
    @Override
    public BooleanAssertion isFalse() {
        if (value == true) {
            check = false;
            message += String.format(PATTERN, value, false, "");
        }

        return this;
    }
}