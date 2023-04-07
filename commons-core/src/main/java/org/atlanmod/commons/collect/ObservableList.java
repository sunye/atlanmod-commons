/*
 * Copyright (c) 2023 Atlanmod.
 *
 * All rights reserved. This program and the accompanying materials are made
 * available under the terms of the Eclipse Public License v2.0 which accompanies
 * this distribution, and is available at https://www.eclipse.org/legal/epl-2.0/
 */

package org.atlanmod.commons.collect;

import java.util.List;

/**
 * An Observable List pushes information to its listeners when it is modified.
 *
 * @param <E> The type of the list elements
 */
public interface ObservableList<E> extends List<E> {

    /**
     * Add a listener to this observable list.
     * @param listener the listener for listening to list changes
     */
    void addListener(ListListener<E> listener);

    /**
     * Tries to remove a listener from this observable list.
     * If the listener does not listent to this list, nothing happens.
     *
     * @param listener the listener to remove
     */
    void removeListener(ListListener<E> listener);
}
