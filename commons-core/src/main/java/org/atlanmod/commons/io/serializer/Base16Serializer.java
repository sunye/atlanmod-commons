/*
 * Copyright (c) 2017 Atlanmod.
 *
 * All rights reserved. This program and the accompanying materials are made
 * available under the terms of the Eclipse Public License v2.0 which accompanies
 * this distribution, and is available at https://www.eclipse.org/legal/epl-2.0/
 */

package org.atlanmod.commons.io.serializer;

import org.atlanmod.commons.primitive.Bytes;
import org.atlanmod.commons.primitive.Strings;

import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.NullMarked;

/**
 * A {@link StringSerializer} that encodes and decodes a {@code byte} array to a Base16 representation.
 *
 * @param <T> the type of (de)serialized objects
 *
 * @see Bytes#toStringBinary(byte[])
 * @see Strings#toBytesBinary(String)
 */
@NullMarked
final class Base16Serializer<T> extends AbstractStringSerializer<T> {

    /**
     * Constructs a new {@code Base16Serializer}.
     *
     * @param serializer the serializer to use before applying a {@link String} encoding or decoding
     */
    protected Base16Serializer(@NonNull BinarySerializer<T> serializer) {
        super(serializer);
    }

    @NonNull
    @Override
    protected String encode(byte[] data) {
        return Bytes.toStringBinary(data);
    }

    @NonNull
    @Override
    protected byte[] decode(String data) {
        return Strings.toBytesBinary(data);
    }
}
