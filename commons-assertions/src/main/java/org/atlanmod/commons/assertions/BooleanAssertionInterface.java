package org.atlanmod.commons.assertions;

/**
 * The BooleanAssertionInterface interface provides a set of methods for performing assertions on boolean values.
 * Assertions are used to check that certain conditions are met during the execution of a program.
 */
public interface BooleanAssertionInterface extends AssertionInterface {

    /**
     * Returns a new BooleanAssertion object with the specified actual value.
     *
     * @param actual the actual value of the boolean variable being asserted
     * @return a new BooleanAssertion object
     */
    public static BooleanAssertionInterface boolAssertThat(boolean actual) {
        return null;
    }

    /**
     * Asserts that the actual value is true.
     *
     * @return this BooleanAssertionInterface object
     */
    public BooleanAssertionInterface isTrue();

    /**
     * Asserts that the actual value is false.
     *
     * @return this BooleanAssertionInterface object
     */
    public BooleanAssertionInterface isFalse();
}