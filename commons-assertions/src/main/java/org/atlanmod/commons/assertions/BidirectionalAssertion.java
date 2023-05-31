/*
 * Copyright (c) 2017-23 Atlanmod.
 *
 * All rights reserved. This program and the accompanying materials are made
 * available under the terms of the Eclipse Public License v2.0 which accompanies
 * this distribution, and is available at https://www.eclipse.org/legal/epl-2.0/
 */


package org.atlanmod.commons.assertions;

public class BidirectionalAssertion<YOURSELF extends ObjectAssertion<YOURSELF, T>, T extends BidirectionalWrapper> extends ObjectAssertion<YOURSELF, T> {

    BidirectionalAssertion(T actual) {
        super(actual);
    }

    /**
     * Returns a new BidirectionalAssertion object for the specified actual value.
     *
     * @param actual the actual wrapper being compared
     */
    static BidirectionalAssertion<?, BidirectionalWrapper> assertThatAssociation(BidirectionalWrapper<?> actual) {
        new BidirectionalAssertion<>(actual);
        return (BidirectionalAssertion) assertion();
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
            message += String.format("\nExpecting value (%s) not to be set (%s)", actualValue, "");
        }
        return me();
    }

    /**
     * Assert that actual is associated to a specified object
     *
     * @param object the object actual should be associated with
     */
    public YOURSELF hasValue(Object object) {
        if (actualValue.value() != object) {
            check = false;
            message += String.format("\nExpecting value (%s) to be %s (%s)", actualValue, object, "");
        }
        return me();
    }

    /**
     * Assert that actual is not associated to a specified object
     *
     * @param object the object actual should not be associated with
     */
    public YOURSELF hasNotValue(Object object) {
        if (actualValue.value() == object) {
            check = false;
            message += String.format("\nExpecting value (%s) not to be %s (%s)", actualValue, object, "");
        }
        return me();
    }

    /**
     * Assert that actual is correctly linked with another Bidirectional association,
     * ensuring handshake
     *
     * @param other the BidirectionalWrapper actual should validate handshake with
     */
    public YOURSELF ensureHandshakeWith(BidirectionalWrapper other) {
        if (!(actualValue.get() == other && other.get() == actualValue)) {
            check = false;
            message += String.format("\nExpecting value (%s) to validate handshake with (%s)", actualValue, other, "");
        }
        return me();
    }
}
