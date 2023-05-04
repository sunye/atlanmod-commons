package org.atlanmod.commons.assertions;

/**
 * An interface that provides assertion methods for objects.
 *
 * @param <Myself> the type of the subclass that extends ObjectAssertionInterface
 * @param <T>      the type of the object being asserted
 */
public interface ObjectAssertionInterface<Myself extends ObjectAssertionInterface, T> extends AssertionInterface {

    /**
     * Checks if the assertion is true.
     *
     * @return true if the assertion is true, false otherwise
     */
    @Override
    boolean check();

    /**
     * Asserts that the actual value is not null.
     *
     * @return this ObjectAssertionInterface object
     */
    Myself isNotNull();

    /**
     * Asserts that the actual value is null.
     *
     * @return this ObjectAssertionInterface object
     */
    Myself isNull();

    /**
     * Asserts that the actual value is an instance of the specified class.
     *
     * @param expected the expected class
     * @return this ObjectAssertionInterface object
     */
    Myself isInstanceOf(Class<T> expected);

    /**
     * Asserts that the actual value is the same instance as the specified object.
     *
     * @param other the expected object
     * @return this ObjectAssertionInterface object
     */
    Myself isSameInstanceAs(T other);

    /**
     * Asserts that the actual value is equal to the specified object.
     *
     * @param expected the expected object
     * @return this ObjectAssertionInterface object
     */
    Myself isEqualTo(T expected);

    /**
     * Asserts that the actual value is not equal to the specified object.
     *
     * @param expected the expected object
     * @return this ObjectAssertionInterface object
     */
    Myself isNotEqualTo(T expected);
}