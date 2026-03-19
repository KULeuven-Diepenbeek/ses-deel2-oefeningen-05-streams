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
        // TODO: implement
        return null;
    }

    public static boolean exercise02(List<Data.Adult> dataset) {
        // TODO: implement
        return false;
    }

    public static boolean exercise03(List<Data.Adult> dataset) {
        // TODO: implement
        return false;
    }

    public static IntSummaryStatistics exercise04(List<Data.Adult> dataset) {
        // TODO: implement
        return null;
    }

    public static Optional<Data.Adult> exercise05(List<Data.Adult> dataset) {
        // TODO: implement
        return null;
    }

    public static Map<String, List<Data.Adult>> exercise06(List<Data.Adult> dataset) {
        // TODO: implement
        return null;
    }

    public static String exercise07(List<Data.Adult> dataset) {
        // TODO: implement
        return null;
    }

    public static long exercise08(List<Data.Adult> dataset) {
        // TODO: implement
        return 0;
    }

    public static long exercise09(List<Data.Adult> dataset) {
        // TODO: implement
        return 0;
    }

    public static IntSummaryStatistics exercise10(List<Data.Adult> dataset) {
        // TODO: implement
        return null;
    }

    public static List<Data.Adult> exercise11(List<Data.Adult> dataset) {
        // TODO: implement
        return null;
    }

    public static List<Data.Child> exercise12(List<Data.Adult> dataset) {
        // TODO: implement
        return null;
    }

    public static List<String> exercise13(List<Data.Adult> dataset) {
        // TODO: implement
        return null;
    }

    public static OptionalDouble exercise14(List<Data.Adult> dataset) {
        // TODO: implement
        return null;
    }

    public static List<Data.Person> exercise15(List<Data.Adult> dataset) {
        // TODO: implement
        return null;
    }

    public static OptionalDouble exercise16(List<Data.Adult> dataset) {
        // TODO: implement
        return null;
    }

    public static long exercise17(List<Data.Adult> dataset) {
        // TODO: implement
        return 0;
    }

    public static Map<String, Long> exercise18(List<Data.Adult> dataset) {
        // TODO: implement
        return null;
    }

    public static List<String> exercise19(List<Data.Adult> dataset) {
        // TODO: implement
        return null;
    }

    public static Optional<Data.Adult> exercise20(List<Data.Adult> dataset) {
        // TODO: implement
        return null;
    }

    public static Map<Data.Adult, Integer> exercise21(List<Data.Adult> dataset) {
        // TODO: implement
        return null;
    }

    public static Map<String, Long> exercise22(List<Data.Adult> dataset) {
        // TODO: implement
        return null;
    }

    public static List<String> exercise23(List<Data.Adult> dataset) {
        // TODO: implement
        return null;
    }

    public static List<Data.Adult> exercise24(List<Data.Adult> dataset) {
        // TODO: implement
        return null;
    }

    public record AvgAgeZip(String zipCode, double averageAge) {}

    public static List<AvgAgeZip> exercise25(List<Data.Adult> dataset) {
        // TODO: implement
        return null;
    }

    public static <K, V, R> Map<K, R> mapAllValues(Map<K, V> map, Function<V, R> function) {
        // TODO: think of generic bounds (PECS)
        // TODO: implement with streams
        return Map.of();
    }

    // hulpmethode om de methode met de gegeven naam uit te voeren
    // en het resultaat uit te printen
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