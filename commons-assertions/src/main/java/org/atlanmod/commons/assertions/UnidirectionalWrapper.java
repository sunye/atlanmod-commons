/*
 * Copyright (c) 2017-23 Atlanmod.
 *
 * All rights reserved. This program and the accompanying materials are made
 * available under the terms of the Eclipse Public License v2.0 which accompanies
 * this distribution, and is available at https://www.eclipse.org/legal/epl-2.0/
 */

package org.atlanmod.commons.assertions;

public class UnidirectionalWrapper<E> {

    private E value = null;

    public E get () {
        return value;
    }

    public void set (E newVal) {
        value = newVal;
    }

    public void unset () {
        value = null;
    }

    public boolean isSet () {
        return value != null;
    }
}
