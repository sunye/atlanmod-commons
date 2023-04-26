package org.atlanmod.commons.assertions;

import java.util.regex.Pattern;

public class StringAssertionNoCase extends StringAssertion{

    private String value;

    StringAssertionNoCase(String str)
    {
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
    public StringAssertion endsWith(String ends) {
        return super.endsWith(ends.toLowerCase());
    }

    @Override
    public StringAssertion doesNotStartWith(String start) {
        return super.doesNotStartWith(start.toLowerCase());
    }

    @Override
    public StringAssertion DoesNotEndWith(String ends) {
        return super.DoesNotEndWith(ends.toLowerCase());
    }
}
