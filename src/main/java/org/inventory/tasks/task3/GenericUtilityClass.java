package org.inventory.tasks.task3;

import java.util.*;
import java.util.function.Predicate;

public class GenericUtilityClass {
    // sorting method
    public static <T> List<T> sortCollection(
            Collection<T> collection,
            Comparator<? super T> comparator) {

        List<T> list = new ArrayList<>(collection);
        list.sort(comparator);
        return list;
    }

    // search method
    public static <T> Optional<T> findFirst(
            Collection<T> collection,
            Predicate<T> predicate) {

        for (T element : collection) {
            if (predicate.test(element)) {
                return Optional.of(element);
            }
        }
        return Optional.empty();
    }
}
