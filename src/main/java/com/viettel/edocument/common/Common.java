package com.viettel.edocument.common;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Common {
    /**
     * Returns a map where each entry is an item of {@code list} mapped by the
     * key produced by applying {@code mapper} to the item.
     *
     * @param list the list to map
     * @param mapper the function to produce the key from a list item
     * @return the resulting map
     * @throws IllegalStateException on duplicate key
     */
    public static <K, T> Map<K, T> toMapBy(List<T> list,
                                           Function<? super T, ? extends K> mapper) {
        return list.stream().collect(Collectors.toMap(mapper, Function.identity()));
    }
}
