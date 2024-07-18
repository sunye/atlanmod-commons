/*
 * Copyright (c) 2017 Atlanmod.
 *
 * All rights reserved. This program and the accompanying materials are made
 * available under the terms of the Eclipse Public License v2.0 which accompanies
 * this distribution, and is available at https://www.eclipse.org/legal/epl-2.0/
 */

package org.atlanmod.commons.extension;

import org.junit.jupiter.api.extension.ExtensionContext;

import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.NullMarked;

import static java.util.Objects.nonNull;

/**
 * A JUnit {@link org.junit.jupiter.api.extension.Extension} that logs each test-case calls, with memory usage
 * analysis.
 */
@NullMarked
public class LoggingWithMemoryExtension extends LoggingExtension {

    /**
     * The namespace of this extension.
     */
    //@NonNull
    private static final ExtensionContext.Namespace NS = ExtensionContext.Namespace.create("atlanmod.logging");

    @Override
    public void beforeEach(ExtensionContext context) throws Exception {
        super.beforeEach(context);

        context.getStore(NS).put("memory.usage", MemoryUsage.now());
    }

    @NonNull
    @Override
    protected String additionalDetails(ExtensionContext context) {
        final MemoryUsage endUsage = MemoryUsage.now();
        final MemoryUsage startUsage = context.getStore(NS).remove("memory.usage", MemoryUsage.class);

        String baseDetails = super.additionalDetails(context);

        return nonNull(startUsage)
                ? baseDetails + String.format(" [%s]", MemoryUsage.Diff.between(startUsage, endUsage))
                : baseDetails;
    }
}
