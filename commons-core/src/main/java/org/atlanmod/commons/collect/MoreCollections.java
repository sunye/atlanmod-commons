/*
 * Copyright (c) 2023 Atlanmod.
 *
 * All rights reserved. This program and the accompanying materials are made
 * available under the terms of the Eclipse Public License v2.0 which accompanies
 * this distribution, and is available at https://www.eclipse.org/legal/epl-2.0/
 */

package org.atlanmod.commons.collect;

import org.atlanmod.commons.Throwables;
import org.atlanmod.commons.annotation.Static;
import org.atlanmod.commons.collect.internal.ObservableListDecorator;

import java.util.List;

/**
 * Static utility methods related Collections.
 */
@Static
public class MoreCollections {

    private MoreCollections() {
        throw Throwables.notInstantiableClass(getClass());
    }

    /**
     * Returns an observable version of the given list.
     * This allows clients to observe any modification of the observed list through
     * a {@link ListListener}.
     *
     * @param l the list to wrap
     * @return an observable version of the list
     * @param <E> the type of the collection elements
     */
    public static <E> ObservableList<E> observableList(List<E> l) {
        return new ObservableListDecorator<E>(l);
    }
}
