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

import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;

public class ObservableListIteratorTest {

    private List<Integer> decoratedList;
    private ObservableListDecorator<Integer> observableList;
    private ListListener<Integer> mock;

    @BeforeEach
    void setup() {
        decoratedList = new ArrayList<>(List.of(0,1,2,3,4,5,6,7,8,9));
        observableList = new ObservableListDecorator<>(decoratedList);
        mock = mock(ListListener.class);
        observableList.addListener(mock);
    }


    @Test
    void next() {
        int expected = 0;
        ListIterator<Integer> it = observableList.listIterator();
        while (it.hasNext()) {
            assert Integer.valueOf(expected++) == it.next();
        }
    }

    @Test
    void remove() {
        ListIterator<Integer> it = observableList.listIterator(4);
        it.remove();

        verify(mock).onRemoveAt(4, Integer.valueOf(4));
        assert !decoratedList.contains(Integer.valueOf(4));
    }

    @Test
    void set() {
        ListIterator<Integer> it = observableList.listIterator(4);
        it.set(Integer.valueOf(99));

        verify(mock).onReplace(4, Integer.valueOf(4), Integer.valueOf(99));
        assert !decoratedList.contains(Integer.valueOf(4));
    }

    @Test
    void add() {
        ListIterator<Integer> it = observableList.listIterator(4);
        it.add(Integer.valueOf(99));

        verify(mock).onInsert(4, Integer.valueOf(99));
        assert decoratedList.contains(Integer.valueOf(99));
    }

    @Test
    void iteration() {
        ListIterator<Integer> it = observableList.listIterator();
        Integer lastElement = Integer.valueOf(-1);

        while (it.hasNext()) {
            lastElement = it.next();
        }

        assert lastElement == Integer.valueOf(9);
    }

    @Test
    void backwardsIteration() {
        ListIterator<Integer> it = observableList.listIterator(decoratedList.size());
        Integer lastElement = Integer.valueOf(-1);

        while (it.hasPrevious()) {
            lastElement = it.previous();
        }

        assert lastElement == Integer.valueOf(0);
    }

    @Test
    void previousAndNextIndexes() {
        ListIterator<Integer> it = observableList.listIterator();

        while (it.next() != Integer.valueOf(5));

        assert it.nextIndex() == 6 : "Next index should be 6";
        assert it.previousIndex() == 5 : "Previous index should be 5";
    }
}
