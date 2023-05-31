/*
 * Copyright (c) 2017-23 Atlanmod.
 *
 * All rights reserved. This program and the accompanying materials are made
 * available under the terms of the Eclipse Public License v2.0 which accompanies
 * this distribution, and is available at https://www.eclipse.org/legal/epl-2.0/
 */

package org.atlanmod.commons.assertions;


import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.atlanmod.commons.assertions.Assertions.assertThat;
import static org.atlanmod.commons.assertions.BidirectionalAssertion.assertThatAssociation;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class BidirectionalAssertionTest {

    @Test
    @DisplayName("Should pass when the actual value is not equal to the given object")
    void hasNotValueWhenActualValueIsNotEqualToGivenObject() {
        BidirectionalWrapper<String> wrapper = new BidirectionalWrapper<>("Hello");
        BidirectionalAssertion<?, BidirectionalWrapper> assertion =
                BidirectionalAssertion.assertThatAssociation(wrapper);

        assertion.hasNotValue("World");

        assertTrue(assertion.check, assertion.message);
    }

    @Test
    @DisplayName("Should fail when the actual value is equal to the given object")
    void hasNotValueWhenActualValueIsEqualToGivenObject() {
        String expectedValue = "test";
        BidirectionalWrapper<String> actualValue = new BidirectionalWrapper<>(expectedValue);
        BidirectionalAssertion<?, BidirectionalWrapper> assertion =
                assertThatAssociation(actualValue);

        assertion.hasNotValue(expectedValue);

        assertFalse(assertion.check);
        assertTrue(
                assertion.message.contains(
                        String.format(
                                "Expecting value (%s) not to be %s", actualValue, expectedValue)));
    }

    @Test
    @DisplayName("Should validate handshake when both values are equal")
    void ensureHandshakeWithWhenValuesAreEqual() {
        BidirectionalWrapper<Integer> wrapper1 = new BidirectionalWrapper<>(1);
        BidirectionalWrapper<Integer> wrapper2 = new BidirectionalWrapper<>(2);

        wrapper1.set(wrapper2);

        assertTrue(assertThat(wrapper1).ensureHandshakeWith(wrapper2).check());
    }

    @Test
    @DisplayName("Should not validate handshake when values are not equal")
    void ensureHandshakeWithWhenValuesAreNotEqual() {
        BidirectionalWrapper<Integer> wrapper1 = new BidirectionalWrapper<>(1);
        BidirectionalWrapper<Integer> wrapper2 = new BidirectionalWrapper<>(2);
        BidirectionalWrapper<Integer> wrapper3 = new BidirectionalWrapper<>(3);

        wrapper1.set(wrapper2);

        BidirectionalAssertion<?, BidirectionalWrapper> assertion =
                assertThatAssociation(wrapper1);

        assertFalse(assertion.ensureHandshakeWith(wrapper3).check());
    }
}