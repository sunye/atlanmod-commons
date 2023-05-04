package org.atlanmod.commons.assertions;

public interface BooleanAssertionInterface extends AssertionInterface {


    public static BooleanAssertionInterface boolAssertThat(boolean actual) {
        return null;
    }

    public BooleanAssertionInterface isTrue();

    public BooleanAssertionInterface isFalse();
}
