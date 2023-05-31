/*
 * Copyright (c) 2017-23 Atlanmod.
 *
 * All rights reserved. This program and the accompanying materials are made
 * available under the terms of the Eclipse Public License v2.0 which accompanies
 * this distribution, and is available at https://www.eclipse.org/legal/epl-2.0/
 */

package org.atlanmod.commons.assertions;

import java.util.regex.Pattern;

public class StringAssertion extends ComparableAssertion<StringAssertion, String> {

    private String value;

    StringAssertion(String actual) {
        super(actual);
        value = actual;
    }

    /**
     * Returns a new StringAssertion object for the specified actual value.
     *
     * @param actual the actual value being compared
     */
    public static StringAssertion stringAssertThat(String actual) {
        new StringAssertion(actual);
        return (StringAssertion) assertion();
    }

    /**
     * Will make all further assertion ignore case
     */
    public StringAssertionNoCase ignoringCase() {
        value = value.toLowerCase();
        return new StringAssertionNoCase(this.value.toLowerCase());
    }

    /**
     * Assert that actual contains substring
     *
     * @param substring the substring that actual should contain
     */
    public StringAssertion contains(String substring) {
        if (!value.contains(substring)) {
            check = false;
            message += String.format("%nExpecting string (%s) to contain %s but it does not", value, substring);
        }


        return this;
    }

    /**
     * Assert that actual does not contain substring
     *
     * @param substring the substring that actual should not contain
     */
    public StringAssertion doesNotcontain(String substring) {
        if (value.contains(substring)) {
            check = false;
            message += String.format("%nExpecting string (%s) not to contain %s but it does", value, substring);
        }


        return this;
    }

    /**
     * Assert that actual starts with start
     *
     * @param start the substring actual should start with
     */
    public StringAssertion startsWith(String start) {
        if (!value.startsWith(start)) {
            check = false;
            message += String.format("%nExpecting string (%s) to start with %s but it does not", value, start);
        }
        return this;
    }

    /**
     * Assert that actual ends with end
     *
     * @param end the substring actual should end with
     */
    public StringAssertion endsWith(String end) {
        if (!value.endsWith(end)) {
            check = false;
            message += String.format("%nExpecting string (%s) to end with %s but it does not", value, end);
        }
        return this;
    }

    /**
     * Assert that actual does not start with start
     *
     * @param start the substring actual should not start with
     */
    public StringAssertion doesNotStartWith(String start) {
        if (value.startsWith(start)) {
            check = false;
            message += String.format("%nExpecting string (%s) not to start with %s but it does", value, start);
        }
        return this;
    }


    /**
     * Assert that actual does not end with end
     *
     * @param end the substring actual should not end with
     */
    public StringAssertion doesNotEndWith(String end) {
        if (value.endsWith(end)) {
            check = false;
            message += String.format("%nExpecting string (%s) not to end with %s but it does", value, end);
        }
        return this;
    }


    /**
     * Assert that actual matches the regularExpression
     *
     * @param regularExpression the regular expression actual should match with
     */
    public StringAssertion matches(Pattern regularExpression) {
        if (!regularExpression.matcher(value).matches()) {
            check = false;
            message += String.format("%nExpecting string (%s) to match the following regex: {%s} but it does not", value, regularExpression);
        }


        return this;
    }

    /**
     * Assert that actual matches the regularExpression
     *
     * @param regularExpression the regular expression actual should match with
     */
    public StringAssertion matches(String regularExpression) {
        return matches(Pattern.compile(regularExpression));
    }

    /**
     * Assert that actual does not match the regularExpression
     *
     * @param regularExpression the regular expression actual should not match with
     */
    public StringAssertion doesNotMatch(Pattern regularExpression) {
        if (regularExpression.matcher(value).matches()) {
            check = false;
            message += String.format("%nExpecting string (%s) not to match the following regex: {%s} but it does ", value, regularExpression);
        }


        return this;
    }

    /**
     * Assert that actual does not match the regularExpression
     *
     * @param regularExpression the regular expression actual should not match with
     */
    public StringAssertion doesNotMatch(String regularExpression) {
        return doesNotMatch(Pattern.compile(regularExpression));
    }

    /**
     * Assert that actual is an empty string
     */
    public StringAssertion isEmpty() {
        if (!value.isEmpty()) {
            check = false;
            message += String.format("%nExpecting string (%s) to be empty", value);
        }

        return this;
    }

    /**
     * Assert that actual is not an empty string
     */
    public StringAssertion isNotEmpty() {
        if (value.isEmpty()) {
            check = false;
            message += String.format("%nExpecting string to not be empty", value);
        }

        return this;
    }

    /**
     * Assert that actual is of length length
     *
     * @param length the length actual should be
     */
    public StringAssertion hasLength(int length) {
        if (value.length() != length) {
            check = false;
            message += String.format("%nExpecting string (%s) of length %s to have length %s", value, value.length(), length);
        }


        return this;
    }

    /**
     * Assert that actual is of length length
     *
     * @param length the length actual should be
     */
    public StringAssertion hasLength(long length) {
        if (value.length() != length) {
            check = false;
            message += String.format("%nExpecting string (%s) of length %s to have length %s", value, value.length(), length);
        }


        return this;
    }

    /**
     * Assert that actual is not of length length
     *
     * @param length the length actual should not be
     */
    public StringAssertion doesNotHaveLength(int length) {
        if (value.length() == length) {
            check = false;
            message += String.format("%nExpecting string (%s) of length %s to not have length %s", value, value.length(), length);
        }


        return this;
    }

    /**
     * Assert that actual is not of length equal to the parameter "length"
     *
     * @param length the length actual should not be
     */
    public StringAssertion doesNotHaveLength(long length) {
        if (value.length() == length) {
            check = false;
            message += String.format("%nExpecting string (%s) of length %s to not have length %s", value, value.length(), length);
        }
        return this;
    }
}
