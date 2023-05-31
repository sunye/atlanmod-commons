package org.atlanmod.commons.assertions;

public class ArrayAssertion extends AbstractAssertion {
    /**
     * Constructs a new AbstractAssertion object and associates it with the current thread.
     *
     * @param values
     */
    ArrayAssertion(Object[] values) {
        super(values);
    }

    public CollectionAssertion contains(Object element) {

        /*
        if (!actualValue.contains(element)) {
            check = false;
            message += String.format("\nExpecting collection (%s) to contain element (%s)", actualValue, element);
        }
        return me();*/
        return null;
    }
}
