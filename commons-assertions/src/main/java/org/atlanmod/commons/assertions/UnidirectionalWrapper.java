package org.atlanmod.commons.assertions;

public class UnidirectionalWrapper<E> {

    private E value = null;

    public E get () {
        return value;
    }

    public void set (E newVal) {
        value = newVal;
    }

    public void unset () {
        value = null;
    }

    public boolean isSet () {
        return value != null;
    }
}
