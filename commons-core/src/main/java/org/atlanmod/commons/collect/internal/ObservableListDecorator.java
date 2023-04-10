/*
 * Copyright (c) 2023 Atlanmod.
 *
 * All rights reserved. This program and the accompanying materials are made
 * available under the terms of the Eclipse Public License v2.0 which accompanies
 * this distribution, and is available at https://www.eclipse.org/legal/epl-2.0/
 */

package org.atlanmod.commons.collect.internal;

import org.atlanmod.commons.Throwables;
import org.atlanmod.commons.collect.ListListener;
import org.atlanmod.commons.collect.ObservableList;
import org.jetbrains.annotations.NotNull;

import java.util.*;

/**
 * A <I>Decorator</I> for creating observable lists
 * @param <E> The type of the decorated list elements
 */
public class ObservableListDecorator<E> implements ObservableList<E> {

    private final CompositeListListener<E> listener = new CompositeListListener<>();
    private final List<E> component;

    public ObservableListDecorator(List<E> list) {
        this.component = list;
    }

    @Override
    public void addListener(@NotNull ListListener<E> listListener) {
        listener.addListener(listListener);
    }

    @Override
    public void removeListener(@NotNull ListListener<E> listListener) {
        listener.removeListener(listListener);
    }

    @Override
    public int size() {
        return component.size();
    }

    @Override
    public boolean isEmpty() {
        return component.isEmpty();
    }

    @Override
    public boolean contains(Object o) {
        return component.contains(o);
    }

    @NotNull
    @Override
    public Iterator<E> iterator() {
        return new ObservableIterator(component.iterator());
    }

    @NotNull
    @Override
    public Object[] toArray() {
        return component.toArray();
    }

    @NotNull
    @Override
    public <T> T[] toArray(@NotNull T[] a) {
        return component.toArray(a);
    }

    @Override
    public boolean add(E e) {
        if (component.add(e)) {
            listener.onAdd(e);
            return true;
        }
        return false;
    }

    @Override
    public boolean remove(Object o) {
        if (component.remove(o)) {
            E casted = (E) o;
            listener.onRemove(casted);
            return true;
        }
        return false;
    }

    @Override
    public boolean containsAll(@NotNull Collection<?> c) {
        return component.containsAll(c);
    }

    @Override
    public boolean addAll(@NotNull Collection<? extends E> toAdd) {
        if (component.addAll(toAdd)) {
            // Check if some elements were not added
            List<? extends E> added = new ArrayList<>(toAdd);
            added.retainAll(component);
            listener.onBulkAdd(added);
            return true;
        }
        return false;
    }

    @Override
    public boolean addAll(int index, @NotNull Collection<? extends E> toAdd) {
        if (component.addAll(index, toAdd)) {
            // Check if some elements were not added
            List<? extends E> added = new ArrayList<>(toAdd);
            added.retainAll(component);
            listener.onBulkInsert(index, added);
            return true;
        }
        return false;
    }

    @Override
    public boolean removeAll(@NotNull Collection<?> toRemove) {
        Collection<?> actuallyRemoved = new ArrayList<>(toRemove);
        actuallyRemoved.retainAll(component);

        if (component.removeAll(actuallyRemoved)) {
            listener.onBulkRemove(actuallyRemoved);
            return true;
        }
        return false;
    }

    @Override
    public boolean retainAll(@NotNull Collection<?> toRetain) {
        Collection<?> removedElements = new ArrayList<>(component);
        removedElements.removeAll(toRetain);
        if (component.retainAll(toRetain)) {
            listener.onBulkRemove(removedElements);
            return true;
        }
        return false;
    }

    @Override
    public void clear() {
        component.clear();
        listener.onClear();
    }

    @Override
    public E get(int index) {
        return component.get(index);
    }

    @Override
    public E set(int index, E element) {
        E oldElement = component.set(index, element);
        listener.onReplace(index, oldElement, element);
        return oldElement;
    }

    @Override
    public void add(int index, E element) {
        component.add(index, element);
        listener.onInsert(index, element);
    }

    @Override
    public E remove(int index) {
        E removedElement = component.remove(index);
        listener.onRemoveAt(index, removedElement);
        return removedElement;
    }

    @Override
    public int indexOf(Object o) {
        return component.indexOf(o);
    }

    @Override
    public int lastIndexOf(Object o) {
        return component.lastIndexOf(o);
    }

    @NotNull
    @Override
    public ListIterator<E> listIterator() {
        return new ObservableListIterator(component.listIterator());
    }

    @NotNull
    @Override
    public ListIterator<E> listIterator(int index) {
        return new ObservableListIterator(component.listIterator(index),index);
    }

    @NotNull
    @Override
    public List<E> subList(int fromIndex, int toIndex) {
        // TODO Implement ObservableSubList class
        throw Throwables.notImplementedYet("subList");
    }

    private class ObservableIterator<I extends Iterator<E>> implements Iterator<E> {

        final I decoratedIterator;

        public ObservableIterator(I decoratedIterator) {
            this.decoratedIterator = decoratedIterator;
        }

        @Override
        public boolean hasNext() {
            return decoratedIterator.hasNext();
        }

        @Override
        public E next() {
            return decoratedIterator.next();
        }
    }

    private class ObservableListIterator
            extends ObservableIterator<ListIterator<E>>
            implements ListIterator<E> {

        private int lastIndex;

        public ObservableListIterator(ListIterator<E> decorated) {
            this(decorated, -1);
        }

        public ObservableListIterator(ListIterator<E> decorated, int index) {
            super(decorated);
            lastIndex = index;
        }

        @Override
        public boolean hasNext() {
            return decoratedIterator.hasNext();
        }

        @Override
        public E next() {
            return decoratedIterator.next();
        }

        @Override
        public boolean hasPrevious() {
            return decoratedIterator.hasPrevious();
        }

        @Override
        public E previous() {
            return decoratedIterator.previous();
        }

        @Override
        public int nextIndex() {
            return decoratedIterator.nextIndex();
        }

        @Override
        public int previousIndex() {
            return decoratedIterator.previousIndex();
        }

        @Override
        public void remove() {
            ObservableListDecorator.this.remove(lastIndex);
            lastIndex = -1;
        }

        @Override
        public void set(E e) {
            ObservableListDecorator.this.set(lastIndex,e);
        }

        @Override
        public void add(E e) {
            ObservableListDecorator.this.add(lastIndex,e);
        }
    }
}
