package org.atlanmod.commons.assertions;

public class ArrayAssertion extends AbstractAssertion<ArrayAssertion> {

    private final Object[] values;

    /**
     * Constructs a new AbstractAssertion object and associates it with the current thread.
     *
     * @param values
     */
    ArrayAssertion(Object[] values) {
        this.values = values;
    }

    public ArrayAssertion contains(Object element) {
        if (!doesContain(element)) {
            check = false;
            message += String.format("\nExpecting array (%s) to contain element (%s)", values, element);
        }
        return me();
    }

    private boolean doesContain(Object element) {
        for (Object each: values) {
            if (each.equals(element)) return true;
        }
        return false;
    }
}
