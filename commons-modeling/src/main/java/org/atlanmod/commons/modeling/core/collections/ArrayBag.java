package org.atlanmod.commons.modeling.core.collections;

import org.atlanmod.commons.modeling.core.Any;

import java.util.function.Function;
import java.util.function.Predicate;

public class ArrayBag<E extends Any<E>> implements Bag<E> {

    public ArrayBag(E[] collected) {
    }

    @Override
    public Bag<E> select(Predicate<E> expression) {
        return null;
    }

    @Override
    public <R extends Any<R>> Bag<R> collect(Function<E, R> function) {
        return null;
    }

    @Override
    public boolean forAll(Predicate<E> expression) {
        return false;
    }

    @Override
    public int size() {
        return 0;
    }

    @Override
    public boolean includes(E element) {
        return false;
    }

    @Override
    public boolean excludes(E element) {
        return false;
    }

    @Override
    public int count(E element) {
        return 0;
    }

    @Override
    public boolean isEmpty() {
        return false;
    }

    @Override
    public Bag<E> asBag() {
        return null;
    }

    @Override
    public Sequence<E> asSequence() {
        return null;
    }

    @Override
    public Set<E> asSet() {
        return null;
    }

    @Override
    public OrderedSet<E> asOrderedSet() {
        return null;
    }
}
