/*
 * Copyright (c) 2017-23 Atlanmod.
 *
 * All rights reserved. This program and the accompanying materials are made
 * available under the terms of the Eclipse Public License v2.0 which accompanies
 * this distribution, and is available at https://www.eclipse.org/legal/epl-2.0/
 */

package org.atlanmod.commons.assertions;

public class UnidirectionalAssertion<YOURSELF extends ObjectAssertion<YOURSELF, T>, T extends UnidirectionalWrapper> extends ObjectAssertion<YOURSELF, T> {

    UnidirectionalAssertion(T actual) {
        super(actual);
    }

    /**
     * Returns a new UnidirectionalAssertion object for the specified actual value.
     *
     * @param actual the actual wrapper being compared
     */
    static UnidirectionalAssertion<?, UnidirectionalWrapper> assertThatAssociation(UnidirectionalWrapper<?> actual) {
        new UnidirectionalAssertion<>(actual);
        return (UnidirectionalAssertion) assertion();
    }

    /**
     * Assert that actual is associated to another object
     */
    public YOURSELF isSet() {
        if (!actualValue.isSet()) {
            check = false;
            message += String.format("%nExpecting value (%s) to be set (%s)", actualValue, "");
        }
        return me();
    }

    /**
     * Assert that actual is not associated to another object
     */
    public YOURSELF isNotSet() {
        if (actualValue.isSet()) {
            check = false;
            message += String.format("%nExpecting value (%s) not to be set (%s)", actualValue, "");
        }
        return me();
    }

    /**
     * Assert that actual is associated to a specified object
     *
     * @param object the object actual should be associated with
     */
    public YOURSELF isAssociatedTo(Object object) {
        if (actualValue.get() != object) {
            check = false;
            message += String.format("%nExpecting value (%s) to be associated to %s (%s)", actualValue, object, "");
        }
        return me();
    }

    /**
     * Assert that actual is not associated to a specified object
     *
     * @param object the object actual should not be associated with
     */
    public YOURSELF isNotAssociatedTo(Object object) {
        if (actualValue.get() == object) {
            check = false;
            message += String.format("%nExpecting value (%s) not to be associated to %s (%s)", actualValue, object, "");
        }
        return me();
    }
}
