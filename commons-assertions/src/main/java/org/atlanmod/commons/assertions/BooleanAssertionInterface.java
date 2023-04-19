package org.atlanmod.commons.assertions;

public interface BooleanAssertionInterface extends AssertionInterface{


    public BooleanAssertionInterface assertThat(boolean actual);
    public BooleanAssertionInterface isTrue();
    public BooleanAssertionInterface isFalse();
}
