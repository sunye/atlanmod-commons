/*
 * Copyright (c) 2017 Atlanmod.
 *
 * All rights reserved. This program and the accompanying materials are made
 * available under the terms of the Eclipse Public License v2.0 which accompanies
 * this distribution, and is available at https://www.eclipse.org/legal/epl-2.0/
 */

package org.atlanmod.commons.service;

import java.util.function.Supplier;

import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.NullMarked;

/**
 * Represents a service definition.
 */
// TODO Can be replace by `ServiceLoader.Provider` with Java 9
@NullMarked
public interface ServiceDefinition<T> extends Supplier<T> {

    /**
     * Returns the service type.
     *
     * @return the service type
     */
    @NonNull
    Class<? extends T> type();

    /**
     * Returns an instance of the service.
     *
     * @return an instance of the service
     */
    @NonNull
    @Override
    T get();
}
