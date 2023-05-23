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

import static org.atlanmod.commons.assertions.UnidirectionalAssertion.assertThatAssociation;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class UnidirectionalAssertionTest {

    @Test
    @DisplayName("Should pass when the actual value is associated to the given object")
    void isAssociatedToWhenActualValueIsAssociatedToGivenObject() {
        UnidirectionalWrapper<String> wrapper = new UnidirectionalWrapper<>();
        wrapper.set("test");

        UnidirectionalAssertion<?, UnidirectionalWrapper> assertion =
                assertThatAssociation(wrapper);

        assertion.isAssociatedTo("test");

        assertTrue(assertion.check());
    }

    @Test
    @DisplayName("Should fail when the actual value is not associated to the given object")
    void isAssociatedToWhenActualValueIsNotAssociatedToGivenObject() {
        UnidirectionalWrapper<String> wrapper = new UnidirectionalWrapper<>();
        wrapper.set("test");

        UnidirectionalAssertion<?, UnidirectionalWrapper> assertion =
                assertThatAssociation(wrapper);

        assertFalse(assertion.isAssociatedTo("notTest").check());
    }

    @Test
    @DisplayName("Should pass when the value is set")
    void isSetWhenValueIsSet() {
        UnidirectionalWrapper<String> wrapper = new UnidirectionalWrapper<>();
        wrapper.set("test");

        UnidirectionalAssertion<?, UnidirectionalWrapper> assertion =
                assertThatAssociation(wrapper);

        assertTrue(assertion.isSet().check());
    }

    @Test
    @DisplayName("Should fail when the value is not set")
    void isSetWhenValueIsNotSet() {
        UnidirectionalWrapper<String> wrapper = new UnidirectionalWrapper<>();
        UnidirectionalAssertion<?, UnidirectionalWrapper> assertion =
                assertThatAssociation(wrapper);

        assertion.isSet();

        assertFalse(assertion.check());
    }
}