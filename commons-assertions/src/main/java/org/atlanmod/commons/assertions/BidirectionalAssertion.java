package org.atlanmod.commons.assertions;

public class BidirectionalAssertion<YOURSELF extends ObjectAssertion<YOURSELF, T>, T extends BidirectionalWrapper> extends ObjectAssertion<YOURSELF, T> {

    BidirectionalAssertion(T actual) {
        super(actual);
    }

    static BidirectionalAssertion<?, BidirectionalWrapper> assertThatAssociation(BidirectionalWrapper<?> actual) {
        new BidirectionalAssertion<>(actual);
        return (BidirectionalAssertion) assertion();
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

    public YOURSELF hasValue(Object object) {
        if (actualValue.value() != object) {
            check = false;
            message += String.format("\nExpecting value (%s) to be %s (%s)", actualValue, object, "");
        }
        return me();
    }

    public YOURSELF hasNotValue(Object object) {
        if (actualValue.value() == object) {
            check = false;
            message += String.format("\nExpecting value (%s) not to be %s (%s)", actualValue, object, "");
        }
        return me();
    }

    public YOURSELF ensureHandshakeWith(BidirectionalWrapper other) {
        if (!(actualValue.value() == other && other.value() == actualValue)) {
            check = false;
            message += String.format("\nExpecting value (%s) to validate handshake with %s (%s)", actualValue, other, "");
        }
        return me();
    }
}
