/*
 * Copyright (c) 2023 Atlanmod.
 *
 * All rights reserved. This program and the accompanying materials are made
 * available under the terms of the Eclipse Public License v2.0 which accompanies
 * this distribution, and is available at https://www.eclipse.org/legal/epl-2.0/
 */

package org.atlanmod.commons.collect.internal;

import org.atlanmod.commons.Guards;
import org.atlanmod.commons.collect.ListListener;
import org.jetbrains.annotations.NotNull;

import java.util.Collection;
import java.util.LinkedList;

import static org.atlanmod.commons.Guards.checkThat;

public class CompositeListListener<E> implements ListListener<E> {

    private final LinkedList<ListListener<E>> listeners = new LinkedList<>();

    public void addListener(@NotNull ListListener<E> listener) {
        checkThat(listener).isNotNull();

        listeners.add(listener);
    }

    public void removeListener(ListListener<E> listener) {
        listeners.remove(listener);
    }

    @Override
    public void onAdd(E e) {
        listeners.forEach(each -> each.onAdd(e));
    }

    @Override
    public void onBulkAdd(Collection<? extends E> addedElements) {
        listeners.forEach(each -> each.onBulkAdd(addedElements));
    }

    @Override
    public void onBulkRemove(Collection<?> removedElements) {
        listeners.forEach(each -> each.onBulkRemove(removedElements));
    }

    @Override
    public void onRemove(E e) {
        listeners.forEach(each -> each.onRemove(e));
    }

    @Override
    public void onRemoveAt(int index, E removedElement) {
        listeners.forEach(each -> each.onRemoveAt(index, removedElement));
    }

    @Override
    public void onClear() {
        listeners.forEach(each -> each.onClear());
    }

    @Override
    public void onInsert(int index, E element) {
        listeners.forEach(each -> each.onInsert(index, element));
    }

    @Override
    public void onBulkInsert(int index, Collection<? extends E> insertedElements) {
        listeners.forEach(each -> each.onBulkInsert(index, insertedElements));
    }

    @Override
    public void onReplace(int index, E oldElement, E newElement) {
        listeners.forEach(each -> each.onReplace(index, oldElement, newElement));
    }
}
