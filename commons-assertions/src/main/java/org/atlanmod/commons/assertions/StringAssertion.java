package org.atlanmod.commons.assertions;

import java.util.regex.Pattern;

public class StringAssertion extends ComparableAssertion<StringAssertion, String> {

    private String value;

    StringAssertion(String actual)
    {
        super(actual);
        value = actual;
    }

    public static StringAssertion stringAssertThat(String actual)
    {
        new StringAssertion(actual);
        return (StringAssertion) assertion();
    }


    public StringAssertionNoCase ignoringCase() {
        return new StringAssertionNoCase(this.value);
    }


    public StringAssertion contains(String substring) {
        if(! value.contains(substring))
        {
            check = false;
            message += String.format("\nExpecting string (%s) to contain %s but it does not", value, substring);
        }


        return this;
    }

    public StringAssertion doesNotcontain(String substring) {
        if( value.contains(substring))
        {
            check = false;
            message += String.format("\nExpecting string (%s) not to contain %s but it does", value, substring);
        }


        return this;
    }


    public StringAssertion startsWith(String start) {
        if(! value.startsWith(start))
        {
            check = false;
            message += String.format("\nExpecting string (%s) to start with %s but it does not", value, start);
        }
        return this;
    }


    public StringAssertion endsWith(String ends) {
        if(! value.endsWith(ends))
        {
            check = false;
            message += String.format("\nExpecting string (%s) to end with %s but it does not", value, ends);
        }
        return this;
    }


    public StringAssertion doesNotStartWith(String start) {
        if(value.startsWith(start))
        {
            check = false;
            message += String.format("\nExpecting string (%s) not to start with %s but it does", value, start);
        }
        return this;
    }


    public StringAssertion DoesNotEndWith(String ends) {
        if(value.endsWith(ends))
        {
            check = false;
            message += String.format("\nExpecting string (%s) not to end with %s but it does", value, ends);
        }
        return this;
    }


    public StringAssertion matches(Pattern regularExpression) {
        if(! regularExpression.matcher(value).matches())
        {
            check = false;
            message += String.format("\nExpecting string (%s) to match the following regex: {%s} but it does not", value, regularExpression.toString());
        }


        return this;
    }


    public StringAssertion matches(String regularExpression) {
        return matches(Pattern.compile(regularExpression));
    }


    public StringAssertion doesNotMatch(Pattern regularExpression) {
        if(regularExpression.matcher(value).matches())
        {
            check = false;
            message += String.format("\nExpecting string (%s) not to match the following regex: {%s} but it does ", value, regularExpression.toString());
        }


        return this;
    }


    public StringAssertion doesNotMatch(String regularExpression) {
        return doesNotMatch(Pattern.compile(regularExpression));
    }


    public StringAssertion isEmpty() {
        if(!value.isEmpty())
        {
            check = false;
            message += "\nExpecting string (%s) to be empty";
        }

        return this;
    }


    public StringAssertion isNotEmpty() {
        if(value.isEmpty())
        {
            check = false;
            message += "\nExpecting string to not be empty";
        }

        return this;
    }


    public StringAssertion hasLength(int length) {
        if(value.length() != length)
        {
            check = false;
            message += String.format("\nExpecting string (%s) of length $s to have length $s", value, value.length(), length);
        }


        return this;
    }


    public StringAssertion hasLength(long length) {
        if(value.length() != length)
        {
            check = false;
            message += String.format("\nExpecting string (%s) of length $s to have length $s", value, value.length(), length);
        }


        return this;
    }


    public StringAssertion doesNotHaveLength(int length) {
        if(value.length() == length)
        {
            check = false;
            message += String.format("\nExpecting string (%s) of length $s to not have length $s", value, value.length(), length);
        }


        return this;
    }


    public StringAssertion doesNotHaveLength(long length) {
        if(value.length() == length)
        {
            check = false;
            message += String.format("\nExpecting string (%s) of length $s to not have length $s", value, value.length(), length);
        }


        return this;
    }
}
