/*
 * Copyright (c) 2017-23 Atlanmod.
 *
 * All rights reserved. This program and the accompanying materials are made
 * available under the terms of the Eclipse Public License v2.0 which accompanies
 * this distribution, and is available at https://www.eclipse.org/legal/epl-2.0/
 */

package org.atlanmod.commons.assertions;

import java.util.regex.Pattern;

public class StringPredicateNoCase extends StringPredicate {

    private final String value;

    StringPredicateNoCase(String str) {
        super(str);
        value = str.toLowerCase();
    }

    /**
     * Assert that actual contains substring; ignoring case
     *
     * @param substring the substring actual should contain
     */
    @Override
    public StringPredicate contains(String substring) {
        return super.contains(substring.toLowerCase());
    }

    /**
     * Assert that actual does not contain substring; ignoring case
     *
     * @param substring the substring actual should not contain
     */
    @Override
    public StringPredicate doesNotcontain(String substring) {
        return super.doesNotcontain(substring.toLowerCase());
    }

    /**
     * Assert that actual starts with start; ignoring case
     *
     * @param start the substring actual should start with
     */
    @Override
    public StringPredicate startsWith(String start) {
        return super.startsWith(start.toLowerCase());
    }

    /**
     * Assert that actual ends with end; ignoring case
     *
     * @param end the substring actual should end with
     */
    @Override
    public StringPredicate endsWith(String end) {
        return super.endsWith(end.toLowerCase());
    }

    /**
     * Assert that actual does not start with start; ignoring case
     *
     * @param start the substring actual should not start with
     */
    @Override
    public StringPredicate doesNotStartWith(String start) {
        return super.doesNotStartWith(start.toLowerCase());
    }

    /**
     * Assert that actual does not end with end; ignoring case
     *
     * @param end the substring actual should not end with
     */
    @Override
    public StringPredicate doesNotEndWith(String end) {
        return super.doesNotEndWith(end.toLowerCase());
    }

    /**
     * Assert that actual matches the regularExpression; ignoring case
     *
     * @param regularExpression the regular expression actual should match with
     */
    @Override
    public StringPredicate matches(Pattern regularExpression) {
        return super.matches(Pattern.compile(regularExpression.toString().toLowerCase()));
    }

    /**
     * Assert that actual matches the regularExpression; ignoring case
     *
     * @param regularExpression the regular expression actual should match with
     */
    @Override
    public StringPredicate matches(String regularExpression) {
        return super.matches(regularExpression.toLowerCase());
    }

    /**
     * Assert that actual does not match the regularExpression; ignoring case
     *
     * @param regularExpression the regular expression actual should not match with
     */
    @Override
    public StringPredicate doesNotMatch(Pattern regularExpression) {
        return super.doesNotMatch(Pattern.compile(regularExpression.toString().toLowerCase()));
    }

    /**
     * Assert that actual does not match the regularExpression; ignoring case
     *
     * @param regularExpression the regular expression actual should not match with
     */
    @Override
    public StringPredicate doesNotMatch(String regularExpression) {
        return super.doesNotMatch(regularExpression.toLowerCase());
    }
}
