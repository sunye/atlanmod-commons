/*
 * Copyright (c) 2017-23 Atlanmod.
 *
 * All rights reserved. This program and the accompanying materials are made
 * available under the terms of the Eclipse Public License v2.0 which accompanies
 * this distribution, and is available at https://www.eclipse.org/legal/epl-2.0/
 */

package org.atlanmod.commons.assertions;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

import java.io.File;

import static org.junit.jupiter.api.Assertions.assertNotNull;

public class FilePredicateTest {

    private File existingtestfile;
    private File nonexistenttestfile;
    private File directory;
    private File hiddenTestfile;

    @BeforeEach
    public void setup() {
        existingtestfile = new File("src/test/resources/testfile.txt");
        nonexistenttestfile = new File("src/test/resources/void.txt");
        directory = new File("src/test/resources");
        hiddenTestfile = new File("src/test/resources/.hiddentestfile.txt");
    }

    @Test
    public void testAssertThat() {
        assertNotNull(Assertions.assertThat(existingtestfile));
    }

    @Test
    public void testExist() {

        assertTrue(Assertions.assertThat(existingtestfile).exists().check());

    }

    @Test
    public void testDoesNotExist() {
        assertTrue(Assertions.assertThat(nonexistenttestfile).doesNotExist().check());
    }

    @Test
    public void testIsReadable() {
        assertTrue(Assertions.assertThat(existingtestfile).isReadable().check());
    }

    @Test
    public void testIsNotReadable() {
        assertFalse(Assertions.assertThat(existingtestfile).isNotReadable().check());
    }

    @Test
    public void testIsWriteable() {
        assertTrue(Assertions.assertThat(existingtestfile).isWriteable().check());
    }

    @Test
    public void testIsNotWriteable() {
        assertFalse(Assertions.assertThat(existingtestfile).isNotWriteable().check());
    }

    @Test
    public void testisDirectory() {
        assertTrue(Assertions.assertThat(directory).isDirectory().check());
    }

    @Test
    public void testIsNotDirectory() {
        assertTrue(Assertions.assertThat(existingtestfile).isNotDirectory().check());
    }

    @Test
    public void testIsHidden() {
        assertTrue(Assertions.assertThat(hiddenTestfile).isHidden().check());
    }

    @Test
    public void testIsNotHidden() {
        assertTrue(Assertions.assertThat(existingtestfile).isNotHidden().check());
    }

    @Test
    public void testIsAbsolute() {
        assertFalse(Assertions.assertThat(existingtestfile).isAbsolute().check());
    }

    @Test
    public void testIsNotAbsolute() {
        assertTrue(Assertions.assertThat(existingtestfile).isNotAbsolute().check());
    }
}