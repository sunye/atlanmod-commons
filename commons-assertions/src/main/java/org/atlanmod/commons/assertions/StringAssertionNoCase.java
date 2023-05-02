package org.atlanmod.commons.assertions;

import java.util.regex.Pattern;

public class StringAssertionNoCase extends StringAssertion {

    private String value;

    StringAssertionNoCase(String str) {
        super(str);
        value = str.toLowerCase();
    }

    @Override
    public StringAssertion contains(String substring) {
        return super.contains(substring.toLowerCase());
    }

    @Override
    public StringAssertion doesNotcontain(String substring) {
        return super.doesNotcontain(substring.toLowerCase());
    }

    @Override
    public StringAssertion startsWith(String start) {
        return super.startsWith(start.toLowerCase());
    }

    @Override
    public StringAssertion endsWith(String end) {
        return super.endsWith(end.toLowerCase());
    }

    @Override
    public StringAssertion doesNotStartWith(String start) {
        return super.doesNotStartWith(start.toLowerCase());
    }

    @Override
    public StringAssertion doesNotEndWith(String end) {
        return super.doesNotEndWith(end.toLowerCase());
    }

    @Override
    public StringAssertion matches(Pattern regularExpression) {
        return super.matches(Pattern.compile(regularExpression.toString().toLowerCase()));
    }

    @Override
    public StringAssertion matches(String regularExpression) {
        return super.matches(regularExpression.toLowerCase());
    }

    @Override
    public StringAssertion doesNotMatch(Pattern regularExpression) {
        return super.doesNotMatch(Pattern.compile(regularExpression.toString().toLowerCase()));
    }

    @Override
    public StringAssertion doesNotMatch(String regularExpression) {
        return super.doesNotMatch(regularExpression.toLowerCase());
    }
}
