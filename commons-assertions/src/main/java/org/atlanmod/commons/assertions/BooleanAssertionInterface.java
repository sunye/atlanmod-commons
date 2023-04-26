package org.atlanmod.commons.assertions;

public interface BooleanAssertionInterface extends AssertionInterface{


    public static BooleanAssertionInterface assertThat(boolean actual) {
        return null;
    }

    public BooleanAssertionInterface isTrue();
    public BooleanAssertionInterface isFalse();
}
