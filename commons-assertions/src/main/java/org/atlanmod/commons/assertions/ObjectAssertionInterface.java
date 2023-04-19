package org.atlanmod.commons.assertions;

public interface ObjectAssertionInterface<Myself extends ObjectAssertion, T> extends AssertionInterface {
    Assertion assertThat(T actual);

    @Override
    boolean check();

    Myself isNotNull();

    Myself isNull();

    Myself isInstanceOf(Class<T> expected);

    Myself isSameInstanceAs(T other);

    Myself isEqualTo(T expected);

    Myself isNotEqualTo(T expected);
}
