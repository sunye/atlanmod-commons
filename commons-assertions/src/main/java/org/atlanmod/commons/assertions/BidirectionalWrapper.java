/*
 * Copyright (c) 2017-23 Atlanmod.
 *
 * All rights reserved. This program and the accompanying materials are made
 * available under the terms of the Eclipse Public License v2.0 which accompanies
 * this distribution, and is available at https://www.eclipse.org/legal/epl-2.0/
 */


package org.atlanmod.commons.assertions;

/**
 * A wrapper class that allows you to store a value of type E and link it to another BidirectionalWrapper object.
 */
public class BidirectionalWrapper<E> {

    /**
     * The value stored in the wrapper.
     */
    private final E value;

    /**
     * The other BidirectionalWrapper object linked to this one.
     */
    private BidirectionalWrapper other;

    /**
     * Creates a new BidirectionalWrapper object with the given value.
     *
     * @param value the value to store in the wrapper
     */
    public BidirectionalWrapper(E value) {
        this.value = value;
    }

    /**
     * Sets the other BidirectionalWrapper object linked to this one.
     *
     * @param object the other BidirectionalWrapper object to link to this one
     */
    public void basicSet(BidirectionalWrapper object) {
        other = object;
    }

    /**
     * Unsets the other BidirectionalWrapper object linked to this one.
     */
    public void basicUnset() {
        other = null;
    }

    /**
     * Checks if the other BidirectionalWrapper object linked to this one is set or not.
     *
     * @return true if the other object is set, false otherwise
     */
    public boolean isSet() {
        return other != null;
    }

    /**
     * Links this BidirectionalWrapper object to another one.
     * <p>
     * If this object is already linked to another object, the link is broken before the new link is established.
     *
     * @param object the other BidirectionalWrapper object to link to this one
     */
    public void set(BidirectionalWrapper object) {
        if (this.isSet()) {
            other.unset();
        }
        this.basicSet(object);
        object.basicSet(this);
    }

    /**
     * Unlinks this BidirectionalWrapper object from the other one it is linked to.
     */
    public void unset() {
        if (this.isSet()) {
            other.basicUnset();
        }
        this.basicUnset();
    }

    /**
     * Returns the value stored in the wrapper.
     *
     * @return the value stored in the wrapper
     */
    public E value() {
        return value;
    }

    /**
     * Returns the other BidirectionalWrapper object linked to this one.
     *
     * @return the other BidirectionalWrapper object linked to this one
     */
    public BidirectionalWrapper get() {
        return other;
    }
}
