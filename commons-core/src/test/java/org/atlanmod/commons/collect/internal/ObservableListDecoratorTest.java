/*
 * Copyright (c) 2023 Atlanmod.
 *
 * All rights reserved. This program and the accompanying materials are made
 * available under the terms of the Eclipse Public License v2.0 which accompanies
 * this distribution, and is available at https://www.eclipse.org/legal/epl-2.0/
 */

package org.atlanmod.commons.collect.internal;

import org.atlanmod.commons.collect.ListListener;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;

class ObservableListDecoratorTest {

    private List<Integer> wrapped;
    private ObservableListDecorator<Integer> observable;
    ListListener<Integer> mock;

    @BeforeEach
    void setup() {
        wrapped = new ArrayList<>(List.of(0, 1, 2, 3, 4, 5, 6, 7, 8, 9));
        observable = new ObservableListDecorator<>(wrapped);
        mock = mock(ListListener.class);
        observable.addListener(mock);
    }

    @Test
    void testSize() {
        ObservableListDecorator decorator = new ObservableListDecorator(List.of(1, 2, 3));
        assert decorator.size() == 3;
    }

    @Test
    void testEmptyListIsEmpty() {
        ObservableListDecorator decorator = new ObservableListDecorator(Collections.emptyList());

        assert decorator.isEmpty();
        assert decorator.size() == 0;
    }

    @Test
    void testOneElementListIsNotEmpty() {
        ObservableListDecorator decorator = new ObservableListDecorator(List.of(1));

        assert !decorator.isEmpty();
    }

    @Test
    void testContainsExistingElementIsTrue() {
        ObservableListDecorator decorator = new ObservableListDecorator(List.of("42"));
        assert decorator.contains("42");
    }

    @Test
    void testContainsNonExistingElementIsFalse() {
        ObservableListDecorator decorator = new ObservableListDecorator(List.of("42"));
        assert !decorator.contains("88");
    }

    @Test
    void testIterator() {
        int size = wrapped.size();
        int actual = 0;
        Iterator<Integer> it = observable.iterator();
        while (it.hasNext()) {
            actual++;
            it.next();
        }
        assert size == actual : "Iterator allows to iterate all elements";
    }

    /**
     * Method under test: {@link ObservableListDecorator#toArray()}
     */
    @Test
    void testToArrayNoArgs() {
        Integer[] expected = new Integer[]{0, 1, 2, 3, 4, 5, 6, 7, 8, 9};
        Object[] actual = observable.toArray();

        assert Arrays.equals(expected, actual);
    }

    /**
     * Method under test: {@link ObservableListDecorator#toArray(Object[] array)}
     */
    @Test
    void testToArrayWithArgs() {
        Integer[] expected = new Integer[]{0, 1, 2, 3, 4, 5, 6, 7, 8, 9};
        Integer[] actual = observable.toArray(new Integer[]{});

        assert Arrays.equals(expected, actual);
    }


    /**
     * Method under test: {@link ObservableListDecorator#add(int, Object)}
     */
    @Test
    void testInsert() {
        ObservableListDecorator<Integer> decorator = new ObservableListDecorator<>(new ArrayList<>());
        ListListener<Integer> mock = mock(ListListener.class);
        decorator.addListener(mock);
        decorator.add(0, 1);

        assert decorator.contains(1);
        verify(mock).onInsert(0, 1);
    }

    /**
     * Method under test: {@link ObservableListDecorator#add(Object)}
     */
    @Test
    void testAdd() {
        ListListener<Integer> mock = mock(ListListener.class);
        observable.addListener(mock);
        observable.add(42);

        assert observable.contains(42);
        verify(mock).onAdd(42);
    }

    /**
     * Method under test: {@link ObservableListDecorator#remove(int)}
     */
    @Test
    void testRemoveAtPosition() {
        observable.remove(0);

        assert !observable.contains(Integer.valueOf(0));
        verify(mock).onRemoveAt(0, Integer.valueOf(0));
    }

    /**
     * Method under test: {@link ObservableListDecorator#remove(Object)}
     */
    @Test
    void testRemove() {
        observable.remove(Integer.valueOf(5));

        assert !observable.contains(Integer.valueOf(5));
        verify(mock).onRemove(Integer.valueOf(5));
    }

    /**
     * Method under test: {@link ObservableListDecorator#indexOf(Object)}
     */
    @Test
    void testIndexOf() {
        int expected = wrapped.indexOf(4);
        int actual = observable.indexOf(4);

        assert expected == actual;
    }

    /**
     * Method under test: {@link ObservableListDecorator#lastIndexOf(Object)}
     */
    @Test
    void testLastIndexOf() {
        List<Integer> list = List.of(1, 2, 3, 2, 1);
        ObservableListDecorator<Integer> decorator = new ObservableListDecorator<>(list);
        int expected = list.lastIndexOf(2);
        int actual = decorator.lastIndexOf(2);

        assert expected == actual;
    }

    /**
     * Method under test: {@link ObservableListDecorator#listIterator()}
     */
    @Test
    void testListIterator() {
        assertThrows(UnsupportedOperationException.class, () -> {
            observable.listIterator();
        });
    }

    /**
     * Method under test: {@link ObservableListDecorator#listIterator(int)}
     */
    @Test
    void testListIteratorOneArgument() {
        assertThrows(UnsupportedOperationException.class, () -> {
            observable.listIterator(2);
        });
    }

    /**
     * Method under test: {@link ObservableListDecorator#subList(int, int)}
     */
    @Test
    void testSubList() {
        assertThrows(UnsupportedOperationException.class, () -> {
            observable.subList(0, 2);
        });
    }

    /**
     * Method under test: {@link ObservableListDecorator#containsAll(Collection)}
     */
    @Test
    void testContainsAll() {
        assert observable.containsAll(List.of(3, 4, 5));
    }

    /**
     * Method under test: {@link ObservableListDecorator#containsAll(Collection)}
     */
    @Test
    void testNotContainsAll() {
        assert !observable.containsAll(List.of(2, 3, 4, 99));
    }

    /**
     * Method under test: {@link ObservableListDecorator#addAll(Collection)}
     */
    @Test
    void testBulkAdd() {
        List<Integer> expected = List.of(40, 41, 42);
        observable.addAll(expected);

        assert observable.containsAll(expected);
        verify(mock).onBulkAdd(expected);
    }

    /**
     * Method under test: {@link ObservableListDecorator#addAll(int, Collection)}
     */
    @Test
    void testBulkInsert() {
        List<Integer> expected = List.of(40, 41, 42);
        observable.addAll(4, expected);

        assert observable.containsAll(expected);
        verify(mock).onBulkInsert(4, expected);
    }

    /**
     * Method under test: {@link ObservableListDecorator#removeAll(Collection)}
     */
    @Test
    void testRemoveAll() {
        List<Integer> toRemove = List.of(0, 1, 2);
        observable.removeAll(toRemove);

        assert !observable.containsAll(toRemove);
        verify(mock).onBulkRemove(toRemove);
    }

    /**
     * Method under test: {@link ObservableListDecorator#removeAll(Collection)}
     */
    @Test
    void testRemoveAllShouldNotNotifyAbsentElement() {
        List<Integer> expected = List.of(0, 1, 2);
        observable.removeAll(List.of(0, 1, 2, 99));

        assert !observable.containsAll(expected);
        verify(mock).onBulkRemove(expected);
    }

    /**
     * Method under test: {@link ObservableListDecorator#retainAll(Collection)}
     */
    @Test
    void testRetainAll() {
        List<Integer> toRetain = List.of(0, 1, 2);
        observable.retainAll(toRetain);

        assert wrapped.equals(toRetain);
        verify(mock).onBulkRemove(List.of(3, 4, 5, 6, 7, 8, 9));
    }

    /**
     * Method under test: {@link ObservableListDecorator#clear()}
     */
    @Test
    void testClear() {
        observable.clear();

        assert observable.isEmpty();
        verify(mock).onClear();
    }

    /**
     * Method under test: {@link ObservableListDecorator#get(int)}
     */
    @Test
    void testGet() {
        assert observable.get(4) == wrapped.get(4);
    }

    /**
     * Method under test: {@link ObservableListDecorator#set(int, Object)}
     */
    @Test
    void testSet() {
        observable.set(4, Integer.valueOf(99));

        assert observable.contains(Integer.valueOf(99));
        assert !observable.contains(Integer.valueOf(4));
        verify(mock).onReplace(4, Integer.valueOf(4), Integer.valueOf(99));
    }
}

