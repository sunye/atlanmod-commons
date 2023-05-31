/*
 * Copyright (c) 2017-23 Atlanmod.
 *
 * All rights reserved. This program and the accompanying materials are made
 * available under the terms of the Eclipse Public License v2.0 which accompanies
 * this distribution, and is available at https://www.eclipse.org/legal/epl-2.0/
 */

package org.atlanmod.commons.assertions;
/**
 * A simple wrapper class that allows you to store a value of type E and check if the value is set or not.
 */
public class UnidirectionalWrapper<E> {

    /**
     * The value stored in the wrapper.
     */
    private E value = null;

    /**
     * Returns the value stored in the wrapper.
     *
     * @return the value stored in the wrapper
     */
    public E get() {
        return value;
    }

    /**
     * Sets the value stored in the wrapper to a new value.
     *
     * @param newVal the new value to store in the wrapper
     */
    public void set(E newVal) {
        value = newVal;
    }

    /**
     * Unsets the value stored in the wrapper by setting it to null.
     */
    public void unset() {
        value = null;
    }

    /**
     * Checks if the value stored in the wrapper is set or not.
     *
     * @return true if the value is set, false otherwise
     */
    public boolean isSet() {
        return value != null;
    }
}
