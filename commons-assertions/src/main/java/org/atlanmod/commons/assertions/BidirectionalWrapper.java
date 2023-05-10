package org.atlanmod.commons.assertions;

public class BidirectionalWrapper<E> {

    private BidirectionalWrapper other;
    private final E value;

    public BidirectionalWrapper (E value) {
        this.value = value;
    }

    public void basicSet (BidirectionalWrapper object) {
        other = object;
    }

    public void  basicUnset () {
        other = null;
    }

    public boolean isSet () {
        return other != null;
    }

    public void set (BidirectionalWrapper object) {
        if (this.isSet()) {
            if (other.isSet()) {
                other.get().basicUnset();
            }
            other.basicUnset();
        }
        this.basicSet(object);
        object.basicSet(this);
    }

    public void unset () {
        if (this.isSet()) {
            other.basicUnset();
        }
        this.basicUnset();
    }

    public E value () {
        return value;
    }

    public BidirectionalWrapper get () {
        return other;
    }
}
