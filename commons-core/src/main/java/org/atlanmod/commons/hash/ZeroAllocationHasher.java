/*
 * Copyright (c) 2017 Atlanmod.
 *
 * All rights reserved. This program and the accompanying materials are made
 * available under the terms of the Eclipse Public License v2.0 which accompanies
 * this distribution, and is available at https://www.eclipse.org/legal/epl-2.0/
 */

package org.atlanmod.commons.hash;

import net.openhft.hashing.LongHashFunction;

import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.NullMarked;

/**
 * A {@link Hasher} that delegate its calls to a {@link LongHashFunction}.
 *
 * @see <a href="https://github.com/OpenHFT/Zero-Allocation-Hashing">OpenHFT/Zero-Allocation-Hashing</a>.
 */
@NullMarked
final class ZeroAllocationHasher implements Hasher {

    /**
     * The delegated hash function.
     */
    @NonNull
    private final LongHashFunction delegate;

    /**
     * Constructs a new {@code ZeroAllocationHasher}.
     *
     * @param delegate he delegated hash function
     */
    public ZeroAllocationHasher(LongHashFunction delegate) {
        this.delegate = delegate;
    }

    @NonNull
    @Override
    public HashCode hash(byte data) {
        return createHashCode(delegate.hashByte(data));
    }

    @NonNull
    @Override
    public HashCode hash(boolean data) {
        return createHashCode(delegate.hashBoolean(data));
    }

    @NonNull
    @Override
    public HashCode hash(char data) {
        return createHashCode(delegate.hashChar(data));
    }

    @NonNull
    @Override
    public HashCode hash(short data) {
        return createHashCode(delegate.hashShort(data));
    }

    @NonNull
    @Override
    public HashCode hash(int data) {
        return createHashCode(delegate.hashInt(data));
    }

    @NonNull
    @Override
    public HashCode hash(long data) {
        return createHashCode(delegate.hashLong(data));
    }

    @NonNull
    @Override
    public HashCode hash(float data) {
        return createHashCode(delegate.hashInt(Float.floatToRawIntBits(data)));
    }

    @NonNull
    @Override
    public HashCode hash(double data) {
        return createHashCode(delegate.hashLong(Double.doubleToRawLongBits(data)));
    }

    @NonNull
    @Override
    public HashCode hash(String data) {
        return createHashCode(delegate.hashChars(data));
    }

    @NonNull
    @Override
    public HashCode hash(byte[] data) {
        return createHashCode(delegate.hashBytes(data));
    }

    /**
     * Creates a new {@link HashCode} from a long {@code hashCode}.
     *
     * @param hashCode the result of the hash function
     *
     * @return a new {@link HashCode} instance
     */
    @NonNull
    private HashCode createHashCode(long hashCode) {
        return new LongHashCode(hashCode);
    }
}
