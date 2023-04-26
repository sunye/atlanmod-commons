package org.atlanmod.commons.assertions;

public class BooleanAssertion extends Assertion implements BooleanAssertionInterface{
    private boolean value;

    private BooleanAssertion(boolean actual)
    {
        super();
        value = actual;
    }


    public static BooleanAssertion boolAssertThat(boolean actual) {
        new BooleanAssertion(actual);
        return (BooleanAssertion) assertion();
    }

    @Override
    public BooleanAssertion isTrue() {
        if(value != true)
        {
            check = false;
            message += String.format(PATTERN, value, true, "");
        }

        return this;
    }

    @Override
    public BooleanAssertion isFalse() {
        if(value == true)
        {
            check = false;
            message += String.format(PATTERN, value, false, "");
        }

        return this;
    }
}
