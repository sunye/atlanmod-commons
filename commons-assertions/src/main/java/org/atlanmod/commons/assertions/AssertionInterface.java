package org.atlanmod.commons.assertions;

/**
 * An interface for implementing assertion instances.
 */
public interface AssertionInterface {

    /**
     * Returns the assertion message.
     *
     * @return the assertion message
     */
    String message();

    /**
     * Returns true if the assertion passed, false otherwise.
     *
     * @return true if the assertion passed, false otherwise
     */
    boolean check();
}
