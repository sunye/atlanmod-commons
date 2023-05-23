/*
 * Copyright (c) 2017-23 Atlanmod.
 *
 * All rights reserved. This program and the accompanying materials are made
 * available under the terms of the Eclipse Public License v2.0 which accompanies
 * this distribution, and is available at https://www.eclipse.org/legal/epl-2.0/
 */


package org.atlanmod.commons.assertions;

public class BidirectionalWrapper<E> {

    private BidirectionalWrapper other;
    private final E value;

    public BidirectionalWrapper (E value) {
        this.value = value;
    }

    public void basicSet (BidirectionalWrapper object) {
        other = object;
    }

    public void  basicUnset () {
        other = null;
    }

    public boolean isSet () {
        return other != null;
    }

    public void set (BidirectionalWrapper object) {
        if (this.isSet()) {
            other.unset();
        }
        this.basicSet(object);
        object.basicSet(this);
    }

    public void unset () {
        if (this.isSet()) {
            other.basicUnset();
        }
        this.basicUnset();
    }

    public E value () {
        return value;
    }

    public BidirectionalWrapper get () {
        return other;
    }
}
