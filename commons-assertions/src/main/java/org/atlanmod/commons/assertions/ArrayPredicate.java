package org.atlanmod.commons.assertions;

import java.util.Objects;

public class ArrayPredicate<Myslef extends ArrayPredicate>
        extends AbstractPredicate<Myslef> {

    private final Object[] values;

    /**
     * Constructs a new AbstractPredicate object and associates it with the current thread.
     *
     * @param values
     */
    ArrayPredicate(Object[] values) {
        super();
        this.values = values;
    }

    /**
     * Asserts that the actual array contains a given element.
     *
     * @param element the element that the actual array must contain
     */
    public Myslef contains(Object element) {
        if (!doesContain(Objects.requireNonNull(element))) {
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

    /**
     * Asserts that the actual array does not contain a given element.
     *
     * @param element the element that the actual array must not contain
     */
    public Myslef doesNotContain(Object element) {
        if (doesContain(Objects.requireNonNull(element))) {
            check = false;
            message += String.format("\nExpecting array (%s) to contain element (%s)", values, element);
        }
        return me();
    }

}
