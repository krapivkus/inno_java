package lession23;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.stream.Collectors;

public class Main {
    private static <T> List<T> uniq(List<T> value) {
        return value.stream().distinct().collect(Collectors.toList());
    }

    private static boolean is_anagram(String first, String second) {
        if (first == null || second == null) {
            throw new IllegalArgumentException("Аргументы не должны быть null");
        }

        return Arrays.equals(
            first.toLowerCase().chars().sorted().toArray(),
            second.toLowerCase().chars().sorted().toArray()
        );
    }

    public static void main(String[] args) {
        System.out.println("\n====== Задание 1 ======");
        System.out.println(Main.uniq(new ArrayList<>(Arrays.asList(1, 2, 3, 2, 1, 4))));
        System.out.println(Main.uniq(new ArrayList<>(Arrays.asList("a", "b", "a", "c", "aaa", "b"))));

        System.out.println("\n====== Задание 2 ======");
        System.out.println(Main.is_anagram("Бейсбол", "бобслей"));
        System.out.println(Main.is_anagram("Героин", "регион"));
        System.out.println(Main.is_anagram("Клоака", "околка"));
        System.out.println(Main.is_anagram("Вася", "Джон"));

        System.out.println("\n====== Задание 3 ======");
        System.out.println(PowerfulSet.intersection(
            new HashSet<>(Arrays.asList(1, 2, 3)),
            new HashSet<>(Arrays.asList(0, 1, 2, 4))
        ));
        System.out.println(PowerfulSet.union(
            new HashSet<>(Arrays.asList(1, 2, 3)),
            new HashSet<>(Arrays.asList(0, 1, 2, 4))
        ));
        System.out.println(PowerfulSet.relativeComplement(
            new HashSet<>(Arrays.asList(1, 2, 3)),
            new HashSet<>(Arrays.asList(0, 1, 2, 4))
        ));
    }
}
