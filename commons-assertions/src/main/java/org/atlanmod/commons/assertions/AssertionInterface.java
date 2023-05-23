/*
 * Copyright (c) 2017-23 Atlanmod.
 *
 * All rights reserved. This program and the accompanying materials are made
 * available under the terms of the Eclipse Public License v2.0 which accompanies
 * this distribution, and is available at https://www.eclipse.org/legal/epl-2.0/
 */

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
