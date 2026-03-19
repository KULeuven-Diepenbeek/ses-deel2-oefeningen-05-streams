package exercises;

import java.lang.reflect.InvocationTargetException;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

import static exercises.Data.DATASET;

public class Main {
    public static void main(String[] args) {
        IntStream.range(1, 26).forEach(n -> executeAndPrint("exercise%02d".formatted(n)));
    }

    public static List<String> exercise01(List<Data.Adult> dataset) {
        return dataset.stream()
                .map(a -> a.firstName() + " " + a.lastName())
                .toList();
    }

    public static boolean exercise02(List<Data.Adult> dataset) {
        return dataset.stream()
                .allMatch(a -> a.age() >= 18);
    }

    public static boolean exercise03(List<Data.Adult> dataset) {
        return dataset.stream()
                .anyMatch(a -> a.firstName().equals("Joseph"));
    }

    public static IntSummaryStatistics exercise04(List<Data.Adult> dataset) {
        return dataset.stream()
                .mapToInt(Data.Adult::age)
                .filter(a -> a >= 30)
                .summaryStatistics();
    }

    public static Optional<Data.Adult> exercise05(List<Data.Adult> dataset) {
        return dataset.stream()
                .max(Comparator.comparingInt(a -> a.lastName().length()));
    }

    public static Map<String, List<Data.Adult>> exercise06(List<Data.Adult> dataset) {
        return dataset.stream()
                .collect(Collectors.groupingBy(Data.Adult::zipCode));
    }

    public static String exercise07(List<Data.Adult> dataset) {
        return dataset.stream()
                .sorted(Comparator.comparing(Data.Adult::age).reversed())
                .limit(5)
                .sorted(Comparator.comparing(Data.Adult::firstName))
                .map(a -> a.firstName() + " " + a.lastName() + " " + a.age())
                .collect(Collectors.joining("\n"));

    }

    public static long exercise08(List<Data.Adult> dataset) {
        return dataset.stream().mapToInt(a -> a.children().size()).sum();
    }

    public static long exercise09(List<Data.Adult> dataset) {
        return dataset.stream()
                .filter(a -> !a.children().isEmpty())
                .count();
    }

    public static IntSummaryStatistics exercise10(List<Data.Adult> dataset) {
        return dataset.stream()
                .mapToInt(a -> a.children().size())
                .summaryStatistics();
    }

    public static List<Data.Adult> exercise11(List<Data.Adult> dataset) {
        return dataset.stream()
                .filter(a -> a.children().stream().anyMatch(c -> a.age() == 6 * c.age()))
                .toList();
    }

    public static List<Data.Child> exercise12(List<Data.Adult> dataset) {
        return dataset.stream()
                .flatMap(a -> a.children().stream())
                .toList();
    }

    public static List<String> exercise13(List<Data.Adult> dataset) {
        return dataset.stream()
                .flatMap(a -> a.children().stream())
                .map(Data.Child::firstName)
                .distinct()
                .sorted()
                .toList();
    }

    public static OptionalDouble exercise14(List<Data.Adult> dataset) {
        return dataset.stream()
                .filter(a -> a.age() >= 40)
                .flatMap(a -> a.children().stream())
                .mapToLong(Data.Child::age)
                .average();
    }

    public static List<Data.Person> exercise15(List<Data.Adult> dataset) {
        return Stream.<Data.Person>concat(
                dataset.stream(),
                dataset.stream().flatMap(a -> a.children().stream()))
                .sorted(Comparator.comparing(Data.Person::firstName)
                                  .thenComparing(Data.Person::lastName))
                .toList();
    }

    public static OptionalDouble exercise16(List<Data.Adult> dataset) {
        return Stream.concat(
                dataset.stream(),
                dataset.stream().flatMap(a -> a.children().stream()))
                .mapToInt(Data.Person::age)
                .average();
    }

    public static long exercise17(List<Data.Adult> dataset) {
        return dataset.stream().map(Data.Adult::zipCode).distinct().count();
    }

    public static Map<String, Long> exercise18(List<Data.Adult> dataset) {
        return dataset.stream().collect(Collectors.groupingBy(Data.Adult::zipCode, Collectors.counting()));
    }

    public static List<String> exercise19(List<Data.Adult> dataset) {
        return dataset.stream()
                .collect(Collectors.groupingBy(Data.Adult::lastName, Collectors.counting()))
                .entrySet().stream()
                .filter(e -> e.getValue() >= 2)
                .map(Map.Entry::getKey)
                .sorted()
                .toList();
    }

    public static Optional<Data.Adult> exercise20(List<Data.Adult> dataset) {
        return dataset.stream()
                .filter(a -> a.children().isEmpty())
                .min(Comparator.comparing(Data.Adult::age));
    }

    public static Map<Data.Adult, Integer> exercise21(List<Data.Adult> dataset) {
        return dataset.stream()
                .collect(Collectors.toMap(a -> a, a -> a.children().size()));
    }

    public static Map<String, Long> exercise22(List<Data.Adult> dataset) {
        return dataset.stream()
                .flatMap(a -> a.children().stream())
                .collect(Collectors.groupingBy(c -> c.firstName().toLowerCase(), Collectors.counting()));
    }

    public static List<String> exercise23(List<Data.Adult> dataset) {
        return dataset.stream()
                .collect(Collectors.groupingBy(Data.Adult::zipCode, Collectors.summingInt(a -> a.children().size())))
                .entrySet().stream()
                .sorted(Map.Entry.<String, Integer>comparingByValue().reversed())
                .limit(2)
                .map(Map.Entry::getKey)
                .toList();
    }

    public static List<Data.Adult> exercise24(List<Data.Adult> dataset) {
        return dataset.stream()
                .filter(a -> a.children().stream()
                                    .collect(Collectors.groupingBy(Data.Child::age, Collectors.counting()))
                                    .values().stream()
                                    .anyMatch(c -> c >= 2))
                .toList();
    }

    public record AvgAgeZip(String zipCode, double averageAge) {}

    public static List<AvgAgeZip> exercise25(List<Data.Adult> dataset) {
        return dataset.stream()
                .filter(a -> !a.children().isEmpty())
                .collect(Collectors.groupingBy(Data.Adult::zipCode, Collectors.flatMapping(a -> a.children().stream(), Collectors.averagingInt(Data.Child::age))))
                .entrySet().stream()
                .sorted(Map.Entry.comparingByKey())
                .map(e -> new AvgAgeZip(e.getKey(), e.getValue()))
                .toList();
    }

    /*
    public static <K, V, R> Map<K, R> mapAllValues(Map<K, V> map, Function<V, R> function) {
        // TODO: think of generic bounds (PECS)
        // TODO: implement with streams
        return Map.of();
    }
    */

    public static <K, V, R> Map<K, R> mapAllValues(
            Map<? extends K, ? extends V> map,
            Function<? super V, ? extends R> function) {
        return map.entrySet().stream()
                .collect(Collectors.toMap(Map.Entry::getKey, e -> function.apply(e.getValue())));
    }

    private static void executeAndPrint(String exercise) {
        try {
            var method = Main.class.getDeclaredMethod(exercise, List.class);
            var value = method.invoke(Main.class, DATASET);
            if (value instanceof Optional<?> o) {
                if (o.isPresent())
                    value = o.get();
                else
                    value = "Nothing found.";
            } else if (value instanceof OptionalDouble o) {
                if (o.isPresent()) {
                    value = o.getAsDouble();
                } else {
                    value = "Nothing found.";
                }
            } else if (value == null) {
                value = "(null)";
            }
            System.out.println("\n- " + exercise + ":\n" +
                    value.toString().lines().map(l -> "  " + l).collect(Collectors.joining("\n")));
        } catch (InvocationTargetException | IllegalAccessException | NoSuchMethodException e) {
            throw new RuntimeException(e);
        }
    }

}