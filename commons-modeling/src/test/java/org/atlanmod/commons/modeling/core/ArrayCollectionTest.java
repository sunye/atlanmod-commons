package org.atlanmod.commons.modeling.core;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.function.Predicate;

public class ArrayCollectionTest {

    @Test
    public void testSelect() {
        List<Integer> list = Arrays.asList(1, 2, 3, 4, 5);
        ArrayCollection<Integer> collection = new ArrayCollection<>(list);

        Predicate<Integer> even = n -> n % 2 == 0;
        ArrayCollection<Integer> evenNumbers = collection.select(even);

        assertEquals(Arrays.asList(2, 4), Arrays.asList(evenNumbers.toArray()));
    }

    @Test
    public void testSelectEmpty() {
        List<Integer> list = Arrays.asList(1, 3, 5, 7, 9);
        ArrayCollection<Integer> collection = new ArrayCollection<>(list);

        Predicate<Integer> even = n -> n % 2 == 0;
        ArrayCollection<Integer> evenNumbers = collection.select(even);

        assertEquals(0, evenNumbers.size());
    }
}