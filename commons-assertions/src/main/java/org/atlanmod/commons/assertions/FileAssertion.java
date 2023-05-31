/*
 * Copyright (c) 2017-23 Atlanmod.
 *
 * All rights reserved. This program and the accompanying materials are made
 * available under the terms of the Eclipse Public License v2.0 which accompanies
 * this distribution, and is available at https://www.eclipse.org/legal/epl-2.0/
 */

package org.atlanmod.commons.assertions;

import java.io.File;

/**
 * AbstractAssertion class for files.
 */
public class FileAssertion<Myself extends FileAssertion<Myself, T>, T extends File>
        extends ObjectAssertion<Myself, T> {

    private final File actualFile;

    /**
     * Constructor for the FileAssertion class.
     *
     * @param actual the file to be asserted
     */
    FileAssertion(T actual) {
        super(actual);
        this.actualFile = actual;
    }

    /**
     * Static factory method that returns a new instance of the FileAssertion class.
     *
     * @param actual the file to be asserted
     * @return a new instance of the FileAssertion class
     */
    static FileAssertion FileAssertThat(File actual) {
        new FileAssertion(actual);
        return (FileAssertion) assertion();
    }

    /**
     * Asserts that the file exists.
     */
    public FileAssertion exists() {
        if (!actualFile.exists()) {
            check = false;
            message += String.format("%nExpecting file (%s) to exist but it does not", actualFile);
        }
        return me();
    }

    /**
     * Asserts that the file does not exist.
     */
    public FileAssertion doesNotExist() {
        if (actualFile.exists()) {
            check = false;
            message += String.format("%nExpecting file (%s) not to exist but it does", actualFile);
        }
        return me();
    }

    /**
     * Asserts that the file is readable.
     */
    public FileAssertion isReadable() {
        if (!actualFile.canRead()) {
            check = false;
            message += String.format("%nExpecting file (%s) to be readable but it isn't", actualFile);
        }
        return me();
    }

    /**
     * Asserts that the file is not readable.
     */
    public FileAssertion isNotReadable() {
        if (actualFile.canRead()) {
            check = false;
            message += String.format("%nExpecting file (%s) not to be readable but it is", actualFile);
        }
        return me();
    }

    /**
     * Asserts that the file is writable.
     */
    public FileAssertion isWriteable() {
        if (!actualFile.canWrite()) {
            check = false;
            message += String.format("%nExpecting file (%s) to be writeable but it isn't", actualFile);
        }
        return me();
    }

    /**
     * Asserts that the file is not writable.
     */
    public FileAssertion isNotWriteable() {
        if (actualFile.canWrite()) {
            check = false;
            message += String.format("%nExpecting file (%s) not to be writeable but it is", actualFile);
        }
        return me();
    }

    /**
     * Asserts that the file is a directory.
     */
    public FileAssertion isDirectory() {
        if (!actualFile.isDirectory()) {
            check = false;
            message += String.format("%nExpecting file (%s) not to be a directory but it is", actualFile);
        }
        return me();
    }

    /**
     * Asserts that the file is not a directory.
     */
    public FileAssertion isNotDirectory() {
        if (actualFile.isDirectory()) {
            check = false;
            message += String.format("%nExpecting file (%s) not to be a directory but it is", actualFile);
        }
        return me();
    }

    /**
     * Asserts that the file is hidden.
     */
    public FileAssertion isHidden() {
        if (!actualFile.isHidden()) {
            check = false;
            message += String.format("%nExpecting file (%s) to be hidden but it is not", actualFile);
        }
        return me();
    }

    /**
     * Asserts that the file is not hidden.
     */
    public FileAssertion isNotHidden() {
        if (actualFile.isHidden()) {
            check = false;
            message += String.format("%nExpecting file (%s) not to be hidden but it is", actualFile);
        }
        return me();
    }

    /**
     * Asserts that the file path is absolute.
     */
    public FileAssertion isAbsolute() {
        if (!actualFile.isAbsolute()) {
            check = false;
            message += String.format("%nExpecting file (%s) to be absolute but it is not", actualFile);
        }
        return me();
    }


    /**
     * Asserts that the file path is not absolute.
     */
    public FileAssertion isNotAbsolute() {
        if (actualFile.isAbsolute()) {
            check = false;
            message += String.format("%nExpecting file (%s) not to be absolute but it is", actualFile);
        }
        return me();
    }


}
