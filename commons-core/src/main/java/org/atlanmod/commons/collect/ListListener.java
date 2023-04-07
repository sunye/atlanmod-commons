/*
 * Copyright (c) 2023 Atlanmod.
 *
 * All rights reserved. This program and the accompanying materials are made
 * available under the terms of the Eclipse Public License v2.0 which accompanies
 * this distribution, and is available at https://www.eclipse.org/legal/epl-2.0/
 */

package org.atlanmod.commons.collect;

import java.util.Collection;

/**
 * An interface for creating list listeners
 * @param <E> The type of the listened list elements
 */
public interface ListListener<E> {

    /**
     * Called when an element is added to the listened list
     *
     * @param element the added element
     */
    void onAdd(E element);

    /**
     * Called when several elements are added to the listened list, when the {@code addAll()}
     * method is called and that the listened list was modified.
     *
     * @param addedElements the elements that were effectively added to the list.
     */
    void onBulkAdd(Collection<? extends E> addedElements);

    /**
     * Called when an element is removed from the listened list.
     *
     * @param element the element that was removed from the list.
     */
    void onRemove(E element);

    /**
     * Called when an element is removed from the listened list.
     *
     * @param index The position of the removed element
     * @param removedElement The removed element
     */
    default void onRemoveAt(int index, E removedElement) {
        onRemove(removedElement);
    }

    /**
     *  Called when several elements are removed from the listened list, when the {@code removeAll()}
     *  method is called and that the listened list was modified.
     *
     * @param removedElements the elements that were effectively removed from the list.
     */
    void onBulkRemove(Collection<?> removedElements);

    /**
     * Called when an element is inserted into the listened list, after that the method
     * {@code add(int, E)} is called.
     *
     * @param index The position where an element was added
     * @param element The added element
     */
    default void onInsert(int index, E element) {
        onAdd(element);
    }

    default void onBulkInsert(int index, Collection<? extends E> insertedElements) {
        onBulkAdd(insertedElements);
    }

    /**
     * Called when the method {@code clear()} is called on the listened list
     */
    void onClear();


    /**
     * Called when an element is replaced in the listened list.
     *
     * @param index the position of the replaced element
     * @param oldElement the element that was replaced
     * @param newElement the new element that replaces
     */
    default void onReplace(int index, E oldElement, E newElement) {
        onRemove(oldElement);
        onAdd(newElement);
    }
}
