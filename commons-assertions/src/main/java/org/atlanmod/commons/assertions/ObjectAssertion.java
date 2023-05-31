/*
 * Copyright (c) 2017-23 Atlanmod.
 *
 * All rights reserved. This program and the accompanying materials are made
 * available under the terms of the Eclipse Public License v2.0 which accompanies
 * this distribution, and is available at https://www.eclipse.org/legal/epl-2.0/
 */

package org.atlanmod.commons.assertions;

import java.beans.BeanInfo;
import java.beans.IntrospectionException;
import java.beans.Introspector;
import java.beans.PropertyDescriptor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Objects;

public class ObjectAssertion<Myself extends ObjectAssertion<Myself, T>, T>
        extends AbstractAssertion {

    final T actualValue;

    ObjectAssertion(T obj) {
        super(obj);
        actualValue = obj;
    }

    /**
     * Returns a new ObjectAssertion object for the specified actual value.
     *
     * @param actual the actual value being compared
     */
    public static <T> ObjectAssertion<?, T> ObjectAssertThat(Object actual) {


        new ObjectAssertion(actual);


        return (ObjectAssertion) AbstractAssertion.assertion();
    }

    /**
     * Assert that actual is not null
     */
    public Myself isNotNull() {
        if (Objects.isNull(actualValue)) {
            check = false;
            message += String.format(PATTERN, "null", "non null", "");
        }

        return me();
    }

    /**
     * Assert that actual is null
     */
    public Myself isNull() {
        if (!Objects.isNull(actualValue)) {
            check = false;
            message += String.format(PATTERN, actualValue, "null", "");
        }

        return me();
    }

    /**
     * Asserts that actual is an instance of expected
     *
     * @param expected A class (get by using {type}.class; for example: Integer.class)
     */
    public Myself isInstanceOf(Class<?> expected) {
        if (!Objects.equals(actualValue.getClass(), expected)) {
            check = false;
            message += String.format("%nExpecting %s to an instance of %s , but it is an instance of (%s)", actualValue, expected.getClass().getName(), actualValue.getClass().getName());
        }

        return me();
    }

    /**
     * Asserts that actual and other are the same object
     *
     * @param other the object actual should be the same as
     */
    public Myself isSameInstanceAs(T other) {
        if (actualValue != other) {
            check = false;
            message += String.format(PATTERN, actualValue, other, "");
        }
        return me();
    }

    /**
     * Asserts that actual and expected are equal, using the .equals method of actual
     *
     * @param expected the object actual should be equal to
     */
    public Myself isEqualTo(T expected) {
        if (!actualValue.equals(expected)) {
            check = false;
            message += String.format(PATTERN, actualValue, expected, "");
        }

        return me();
    }

    /**
     * Asserts that actual and expected are equal, using the .equals method of actual
     *
     * @param expected the object actual should not be equal to
     */
    public Myself isNotEqualTo(T expected) {
        if (actualValue.equals(expected)) {
            check = false;
            message += String.format("%nExpecting value (%s) to be different than %s (%s)", actualValue, expected, "");
        }

        return me();
    }

    /**
     * Asserts that all properties of the actual object are not null.
     */
    public Myself hasNoNullProperties() {
        try {
            BeanInfo beanInfo = Introspector.getBeanInfo(actualValue.getClass());
            PropertyDescriptor[] propertyDescriptors = beanInfo.getPropertyDescriptors();
            for (PropertyDescriptor propertyDescriptor : propertyDescriptors) {
                Method readMethod = propertyDescriptor.getReadMethod();
                if (readMethod != null && !Modifier.isStatic(readMethod.getModifiers())) {
                    Object propertyValue = readMethod.invoke(actualValue);
                    if (propertyValue == null) {
                        check = false;
                        message += String.format("%nExpecting property \"%s\" to be non-null, but it is null", propertyDescriptor.getName());
                    }
                }
            }
        } catch (IllegalAccessException | InvocationTargetException | IntrospectionException e) {

        }
        return me();
    }

    /**
     * Asserts that the actual object has a property with the specified name.
     *
     * @param propertyName the name of the property to check
     */
    public Myself hasProperty(String propertyName) {
        try {
            BeanInfo beanInfo = Introspector.getBeanInfo(actualValue.getClass());
            PropertyDescriptor[] propertyDescriptors = beanInfo.getPropertyDescriptors();
            for (PropertyDescriptor propertyDescriptor : propertyDescriptors) {
                if (propertyDescriptor.getName().equals(propertyName)) {
                    Method readMethod = propertyDescriptor.getReadMethod();
                    if (readMethod != null && !Modifier.isStatic(readMethod.getModifiers())) {
                        Object propertyValue = readMethod.invoke(actualValue);
                        if (propertyValue == null) {
                            check = false;
                            message += String.format("%nExpecting property \"%s\" to be non-null, but it is null", propertyDescriptor.getName());
                        }
                    }
                    return me();
                }
            }
            // If we got here, the property was not found
            check = false;
            message += String.format("%nExpecting property \"%s\" to exist, but it does not", propertyName);
        } catch (IllegalAccessException | InvocationTargetException | IntrospectionException e) {
            // Empty on purpose
        }
        return me();
    }


    Myself me() {
        return (Myself) this;
    }

}
