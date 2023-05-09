package org.atlanmod.commons.assertions;

public class UnidirectionalAssertion<YOURSELF extends ObjectAssertion<YOURSELF, T>, T extends UnidirectionalWrapper> extends ObjectAssertion<YOURSELF, T> {

    UnidirectionalAssertion(T actual) {
        super(actual);
    }

    static UnidirectionalAssertion<?, UnidirectionalWrapper> assertThatAssociation(UnidirectionalWrapper<?> actual) {
        new UnidirectionalAssertion<>(actual);
        return (UnidirectionalAssertion) assertion();
    }

    public YOURSELF isSet() {
        if (!actualValue.isSet()) {
            check = false;
            message += String.format("\nExpecting value (%s) to be set (%s)", actualValue, "");
        }
        return me();
    }

    public YOURSELF isNotSet() {
        if (actualValue.isSet()) {
            check = false;
            message += String.format("\nExpecting value (%s) not to be set (%s)", actualValue, "");
        }
        return me();
    }

    public YOURSELF isAssociatedTo(Object object) {
        if (actualValue.get() != object) {
            check = false;
            message += String.format("\nExpecting value (%s) to be associated to %s (%s)", actualValue, object, "");
        }
        return me();
    }

    public YOURSELF isNotAssociatedTo(Object object) {
        if (actualValue.get() == object) {
            check = false;
            message += String.format("\nExpecting value (%s) not to be associated to %s (%s)", actualValue, object, "");
        }
        return me();
    }
}
