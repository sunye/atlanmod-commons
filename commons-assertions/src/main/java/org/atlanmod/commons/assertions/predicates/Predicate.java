/*
 * Copyright (c) 2017-23 Atlanmod.
 *
 * All rights reserved. This program and the accompanying materials are made
 * available under the terms of the Eclipse Public License v2.0 which accompanies
 * this distribution, and is available at https://www.eclipse.org/legal/epl-2.0/
 */

package org.atlanmod.commons.assertions.predicates;

/**
 * An interface for predicates.
 */
public interface Predicate<Myself> {

    /**
     * Returns the value of the predicate
     *
     * @return the value of the predicate
     */
    boolean check();

    /**
     * Adds a custom message to the predicate, in case it is false;
     *
     * @param message the custom message
     * @return a sub-instance of Predicate
     */
    Myself withMessage(String message);
}
