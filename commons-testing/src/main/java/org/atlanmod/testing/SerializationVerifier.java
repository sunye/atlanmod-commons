/*
 * Copyright (c) 2022 Naomod.
 *
 * All rights reserved. This program and the accompanying materials are made
 * available under the terms of the Eclipse Public License v2.0 which accompanies
 * this distribution, and is available at https://www.eclipse.org/legal/epl-2.0/
 */
package org.atlanmod.testing;

import org.atlanmod.commons.reflect.MoreReflection;

import java.io.*;
import java.util.function.Function;
import java.util.stream.Stream;



public class SerializationVerifier<T extends Serializable> {
    private Class<T> type;
    private Object[] arguments;
    private  static  final  long serialVersionUID = 1623437;

    SerializationVerifier(Class<T> type) {
        this.type = type;
    }

    public SerializationVerifier<T> withArguments(Object... arguments) {
        this.arguments = arguments;
        return this;
    }

    private static Class[] mapToClasses(Object[] objects) {
        return Stream.of(objects)
                .map(Object::getClass)
                .toArray(Class[]::new);
    }

    public void check() throws IOException, ClassNotFoundException {
        Class[] argumentTypes = mapToClasses(arguments);
        Function<Object[], T> instantiator = MoreReflection.getInstantiator(type, argumentTypes);
        Object expected = instantiator.apply(arguments);

        ByteArrayOutputStream boos = serializeToByteArray(expected);
        Object actual = deserializeFromByteArray(boos);
        assertIsEqual(expected,actual);
    }

    private static Object deserializeFromByteArray(ByteArrayOutputStream boos) throws IOException, ClassNotFoundException {
        ObjectInputStream ois = new ObjectInputStream(new ByteArrayInputStream(boos.toByteArray()));
        Object deserialized = (Object) ois.readObject();
        return deserialized;
    }

    private static ByteArrayOutputStream serializeToByteArray(Object object) throws IOException {
        ByteArrayOutputStream boos = new ByteArrayOutputStream();
        ObjectOutputStream oos = new ObjectOutputStream(boos);
        oos.writeObject(object);
        return boos;
    }

    public static void assertIsEqual(Object expected, Object actual) {
        if (!expected.equals(actual)) {
            throw new AssertionError("Expecting objects to be equal");
        } else if (!actual.equals(expected)) {
            throw new AssertionError("Equals is supposed to be symmetric");
        } else if (expected.hashCode() != actual.hashCode()) {
            throw new AssertionError("Equal objects must have the same hash code");
        }
    }
}
