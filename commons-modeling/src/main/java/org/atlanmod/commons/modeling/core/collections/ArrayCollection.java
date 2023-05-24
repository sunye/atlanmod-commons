package org.atlanmod.commons.modeling.core.collections;

import org.atlanmod.commons.modeling.core.Any;

import javax.annotation.Nonnull;
import javax.annotation.concurrent.Immutable;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.function.Function;
import java.util.function.Predicate;

@Immutable
public class ArrayCollection<E extends Any<E>> implements OCLCollection<ArrayCollection<E>, E> {

    private final E[] data;

    public ArrayCollection(@Nonnull E[] values) {
        E[] empty = (E[]) new Object[values.length];
        System.arraycopy(values, 0, empty, 0, values.length);
        data = empty;
    }

    public ArrayCollection(@Nonnull List<E> others) {
        E[] empty = (E[]) new Object[0];
        data = others.toArray(empty);
    }

    @Override
    public ArrayCollection<E> select(@Nonnull Predicate<E> expression) {
        LinkedList<E> others = new LinkedList<>();
        for (E each : data) {
            if (expression.test(each)) {
                others.add(each);
            }
        }
        return new ArrayCollection<>(others);
    }

    public <R extends Any<R>> Bag<R> collect(Function<E, R> function) {
        R[] collected = (R[]) new Object[data.length];
        for (int i = 0; i < data.length; i++) {
            collected[i] = function.apply(data[i]);
        }

        return new ArrayBag<>(collected);
    }

    @Override
    public boolean forAll(Predicate<E> expression) {
        for (E each : data) {
            if (!expression.test(each)) {
                return false;
            }
        }
        return true;
    }

    protected E[] toArray() {
        return data;
    }

    @Override
    public int size() {
        return data.length;
    }

    @Override
    public boolean includes(@Nonnull E element) {
        return indexOf(element) >= 0;
    }

    @Override
    public boolean excludes(@Nonnull E element) {
        return indexOf(element) < 0;
    }

    @Override
    public int count(@Nonnull E element) {
        int occurrences = 0;
        for (int i = 0; i < data.length; i++) {
            if (data[i].equals(element)) {
                occurrences++;
            }
        }
        return occurrences;
    }

    @Override
    public boolean isEmpty() {
        return data.length == 0;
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

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        ArrayCollection<?> that = (ArrayCollection<?>) o;

        return Arrays.equals(data, that.data);
    }

    @Override
    public int hashCode() {
        return Arrays.hashCode(data);
    }

    private int indexOf(E element) {
        assert element != null : "Element should not be null";

        for (int i = 0; i < data.length; i++) {
            if (data[i].equals(element)) {
                return i;
            }
        }
        return -1;
    }
}