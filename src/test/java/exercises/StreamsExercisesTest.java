package exercises;

import org.assertj.core.data.Offset;
import org.junit.jupiter.api.Test;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

import static org.assertj.core.api.Assertions.assertThat;
import static exercises.Data.*;
import static exercises.Main.*;

public class StreamsExercisesTest {

    private final List<Adult> dataset = Data.DATASET;

    @Test
    void exercise01_printAdultNames() {
        var result = exercise01(dataset);
        assertThat(result)
                .hasSize(dataset.size())
                .contains("John Doe");
    }

    @Test
    void exercise02_allAdultsOlderThan18() {
        assertThat(exercise02(dataset))
                .isTrue();
    }

    @Test
    void exercise03_containsJoseph() {
        assertThat(exercise03(dataset))
                .isTrue();
    }

    @Test
    void exercise04_statsForAdultsAtLeast30() {
        var stats = exercise04(dataset);
        assertThat(stats.getCount()).isEqualTo(29);
        assertThat(stats.getMin()).isEqualTo(30);
        assertThat(stats.getMax()).isEqualTo(60);
    }

    @Test
    void exercise05_longestLastName() {
        var result = exercise05(dataset);
        assertThat(result)
                .isPresent();
        assertThat(result.orElseThrow().lastName().length())
                .isEqualTo("Martinez".length());
    }

    @Test
    void exercise06_groupByZip() {
        var result = exercise06(dataset);
        assertThat(result.values().stream().flatMap(List::stream).toList())
                .containsExactlyInAnyOrderElementsOf(dataset);
        assertThat(result.entrySet().stream().allMatch(e -> e.getValue().stream().allMatch(a -> a.zipCode().equals(e.getKey()))));
    }

    @Test
    void exercise07_top5OldestFormatted() {
        var result = exercise07(dataset);
        assertThat(result.lines().count()).isEqualTo(5);
        assertThat(result).isEqualTo("""
          Ella Collins 55
          Mary Walker 60
          Noah Phillips 52
          Richard Robinson 58
          William Clark 51""");
    }

    @Test
    void exercise08_totalChildren() {
        var result = exercise08(dataset);
        assertThat(result).isEqualTo(42);
    }

    @Test
    void exercise09_countAdultsWithChildren() {
        var result = exercise09(dataset);
        assertThat(result).isEqualTo(26);
    }

    @Test
    void exercise10_minMaxChildrenPerAdult() {
        var stats = exercise10(dataset);
        assertThat(stats.getMin()).isEqualTo(0);
        assertThat(stats.getMax()).isEqualTo(3);
    }

    @Test
    void exercise11_adultsSixTimesOlderThanChild() {
        var result = exercise11(dataset);
        assertThat(result).hasSize(3);
        assertThat(result.stream().allMatch(a -> a.children().stream().anyMatch(c -> a.age() == 6 * c.age()))).isTrue();
    }

    @Test
    void exercise12_allChildrenList() {
        var result = exercise12(dataset);
        assertThat(result).hasSize(42);

    }

    @Test
    void exercise13_uniqueSortedChildFirstNames() {
        var result = exercise13(dataset);
        assertThat(result)
                .hasSize(36)
                .doesNotHaveDuplicates()
                .isSorted();
    }

    @Test
    void exercise14_avgAgeChildrenOfParentsOlderThan40() {
        var result = exercise14(dataset);
        assertThat(result.isPresent()).isTrue();
        assertThat(result.orElseThrow()).isCloseTo(10.666, Offset.offset(0.001));
    }

    @Test
    void exercise15_allPersonsSorted() {
        var result = exercise15(dataset);
        assertThat(result)
                .hasSize(82)
                .isSortedAccordingTo(Comparator
                    .comparing(Person::firstName)
                    .thenComparing(Person::lastName));
    }

    @Test
    void exercise16_avgAgeAllPersons() {
        var result = exercise16(dataset);
        assertThat(result.isPresent()).isTrue();
        assertThat(result.orElseThrow()).isCloseTo(22.073, Offset.offset(0.001));
    }

    @Test
    void exercise17_uniqueZipCount() {
        var result = exercise17(dataset);
        assertThat(result).isEqualTo(22);
    }

    @Test
    void exercise18_zipToAdultCount() {
        var result = exercise18(dataset);
        assertThat(result.values().stream().mapToLong(Long::longValue).sum()).isEqualTo(dataset.size());
        assertThat(result.get("90123")).isEqualTo(2);
    }

    @Test
    void exercise19_lastNamesAppearingTwiceOrMore() {
        var result = exercise19(dataset);
        assertThat(result).isSorted();
        assertThat(result).containsExactly("Adams", "Parker");
    }

    @Test
    void exercise20_youngestAdultWithoutChildren() {
        var result = exercise20(dataset);
        assertThat(result.orElseThrow().lastName()).isEqualTo("Young");
        assertThat(result.orElseThrow().firstName()).isEqualTo("Paul");
    }

    @Test
    void exercise21_mapAdultToNbChildren() {
        var result = exercise21(dataset);
        assertThat(result).hasSize(dataset.size());
        assertThat(result.entrySet().stream().allMatch(e -> e.getValue() == e.getKey().children().size())).isTrue();
    }

    @Test
    void exercise22_childFirstNameFrequencyCaseInsensitive() {
        var result = exercise22(dataset);
        long expectedTotal = dataset.stream().mapToLong(a -> a.children().size()).sum();
        assertThat(result.keySet().stream().allMatch(k -> k.equals(k.toLowerCase()))).isTrue();
        assertThat(result.values().stream().mapToLong(Long::longValue).sum()).isEqualTo(expectedTotal);
    }

    @Test
    void exercise23_top2ZipCodesByTotalChildren() {
        var result = exercise23(dataset);
        assertThat(result).hasSize(2);
        assertThat(result).containsExactly("23456", "97531");
    }

    @Test
    void exercise24_familiesWithSameAgeChildren() {
        var result = exercise24(dataset);
        /*
          [Adult[firstName=Olivia, lastName=Adams, age=41, zipCode=13579, children=[Child[firstName=Noah, lastName=Adams, age=12, zipCode=13579], Child[firstName=Nina, lastName=Adams, age=12, zipCode=13579]]],
           Adult[firstName=Mia, lastName=Campbell, age=31, zipCode=97531, children=[Child[firstName=Liam, lastName=Campbell, age=6, zipCode=97531], Child[firstName=Lena, lastName=Campbell, age=6, zipCode=97531]]]]
        */
        assertThat(result).hasSize(2);
        assertThat(result.stream().map(a -> a.firstName() + " " + a.lastName())).containsExactlyInAnyOrder(
                "Olivia Adams", "Mia Campbell"
        );
    }

    @Test
    void exercise25_zipToAverageChildAgeStrings() {
        var result = exercise25(dataset);
        assertThat(result).isSortedAccordingTo(Comparator.comparing(AvgAgeZip::zipCode));
        assertThat(result.get(0).zipCode()).isEqualTo("01234");
        assertThat(result.get(0).averageAge()).isCloseTo(9.00, Offset.offset(0.001));

        assertThat(result.get(2).zipCode()).isEqualTo("12345");
        assertThat(result.get(2).averageAge()).isCloseTo(8.666, Offset.offset(0.001));
    }

    @Test
    void exercise26_mapAllValuesWithPecs() {
        Map<String, String> input = Map.of("first", "333", "second", "55555");
        Map<String, Integer> result = mapAllValues(input, String::length);
        assertThat(result).containsEntry("first", 3).containsEntry("second", 5);

        // TODO: uncomment to test generic parameter bounds
        /*
        Function<Object, Integer> fn = x -> x.toString().length();
        Map<Object, Integer> result2 = mapAllValues(input, fn);
        assertThat(result2).containsEntry("first", 3).containsEntry("second", 5);
        */
    }
}