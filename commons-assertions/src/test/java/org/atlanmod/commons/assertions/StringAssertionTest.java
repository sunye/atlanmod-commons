/*
 * Copyright (c) 2017-23 Atlanmod.
 *
 * All rights reserved. This program and the accompanying materials are made
 * available under the terms of the Eclipse Public License v2.0 which accompanies
 * this distribution, and is available at https://www.eclipse.org/legal/epl-2.0/
 */

package org.atlanmod.commons.assertions;

import org.junit.jupiter.api.Test;

import static org.atlanmod.commons.assertions.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class StringAssertionTest {

    @Test
    public void StringTesting() {
        String str1 = "aa";
        String str2 = "aa";
        String str3 = "Aa";
        String str4 = "ab";
        String str5 = "john-abe-the-third";

        assertTrue(Assertions.assertThat(str5).contains(str4).check());
        assertTrue(assertThat(str1).doesNotcontain(str5).check());
        assertTrue(assertThat(str5).startsWith("john").check());
        assertTrue(assertThat(str5).endsWith("third").check());
        assertTrue(assertThat(str2).doesNotEndWith(str3).check());
        assertTrue(assertThat(str2).doesNotStartWith(str3).check());
        assertTrue(assertThat(str1).matches("a*").check());
        assertTrue(assertThat(str1).doesNotMatch("b*").check());
        assertTrue(assertThat(str1).isNotEmpty().check());
        assertFalse(assertThat(str1).isEmpty().check());
        assertTrue(assertThat(str1).hasLength(2).check());
        assertTrue(assertThat(str1).hasLength(Long.valueOf(2)).check());
        assertTrue(assertThat(str1).doesNotHaveLength(10).check());
        assertTrue(assertThat(str1).doesNotHaveLength(Long.valueOf(20)).check());


        assertTrue(assertThat(str1).ignoringCase().contains(str3).check());
        assertTrue(assertThat(str1).ignoringCase().startsWith("a").check());
        assertTrue(assertThat(str1).ignoringCase().endsWith("A").check());
        assertTrue(assertThat(str1).ignoringCase().doesNotcontain(str5).check());
        assertTrue(assertThat(str2).ignoringCase().doesNotEndWith(str5).check());
        assertTrue(assertThat(str2).ignoringCase().doesNotStartWith(str5).check());
    }
}