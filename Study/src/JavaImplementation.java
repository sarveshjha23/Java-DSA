import java.util.*;
import java.util.stream.*;

public class JavaImplementation {
    public static void arrayToStreamExample() {
        int[] arr = {1, 2, 3, 4};
        IntStream arrStream = Arrays.stream(arr);
        arrStream.forEach(System.out::println);
    }

    public static void listToStreamExample() {
        List<String> list = Arrays.asList("a", "b", "c");
        Stream<String> listStream = list.stream();
        listStream.forEach(System.out::println);
    }

    public static void mapToStreamExample() {
        Map<Integer, String> map = new HashMap<>();
        map.put(1, "one");
        map.put(2, "two");
        map.put(3, "three");
        Stream<Map.Entry<Integer, String>> mapStream = map.entrySet().stream();
        mapStream.forEach(e -> System.out.println(e.getKey() + ": " + e.getValue()));
    }

    public static void setToStreamExample() {
        Set<Double> set = new HashSet<>(Arrays.asList(1.1, 2.2, 3.3));
        Stream<Double> setStream = set.stream();
        setStream.forEach(System.out::println);
    }

    public static void streamToArrayExample() {
        List<String> list = Arrays.asList("a", "b", "c");
        String[] arrFromStream = list.stream().toArray(String[]::new);
        System.out.println(Arrays.toString(arrFromStream));
    }

    public static void streamToListExample() {
        int[] arr = {1, 2, 3, 4};
        List<Integer> listFromStream = Arrays.stream(arr).boxed().collect(Collectors.toList());
        System.out.println(listFromStream);
    }

    public static void streamToSetExample() {
        List<String> list = Arrays.asList("a", "b", "c");
        Set<String> setFromStream = list.stream().collect(Collectors.toSet());
        System.out.println(setFromStream);
    }

    public static void streamToMapExample() {
        List<String> list = Arrays.asList("a", "b", "c");
        Map<String, Integer> mapFromStream = list.stream().collect(Collectors.toMap(s -> s, String::length));
        System.out.println(mapFromStream);
    }

    public static void charsToStreamExample() {
        String str = "hello";
        IntStream charStream = str.chars();
        charStream.forEach(c -> System.out.println((char) c));
    }

    public static void stringArrayToStreamExample() {
        String[] arr = {"apple", "banana", "cherry"};
        Stream<String> stringStream = Arrays.stream(arr);
        stringStream.forEach(System.out::println);
    }

    public static void arrayOfSentencesToStreamExample() {
        String[] sentences = {"Java is fun", "Streams are powerful", "Practice makes perfect"};
        Stream<String> sentenceStream = Arrays.stream(sentences);
        sentenceStream.forEach(System.out::println);
    }

    public static void collectorsExamples() {
        List<String> words = Arrays.asList("apple", "banana", "cherry", "apple", "banana");
        List<String> list = words.stream().collect(Collectors.toList());
        System.out.println("Collectors.toList(): " + list);

        Set<String> set = words.stream().collect(Collectors.toSet());
        System.out.println("Collectors.toSet(): " + set);

        Map<String, Integer> map = words.stream().collect(Collectors.toMap(w -> w, String::length, (v1, v2) -> v1));
        System.out.println("Collectors.toMap(): " + map);

        String joined = words.stream().collect(Collectors.joining(", "));
        System.out.println("Collectors.joining(): " + joined);

        long count = words.stream().collect(Collectors.counting());
        System.out.println("Collectors.counting(): " + count);

        Map<Integer, List<String>> groupedByLength = words.stream().collect(Collectors.groupingBy(String::length));
        System.out.println("Collectors.groupingBy(): " + groupedByLength);

        Map<Integer, Set<String>> groupedSet = words.stream().collect(Collectors.groupingBy(String::length, Collectors.toSet()));
        System.out.println("Collectors.groupingBy() with toSet(): " + groupedSet);

        Map<Boolean, List<String>> partitioned = words.stream().collect(Collectors.partitioningBy(w -> w.length() > 5));
        System.out.println("Collectors.partitioningBy(): " + partitioned);

        Optional<String> max = words.stream().collect(Collectors.maxBy(Comparator.comparingInt(String::length)));
        System.out.println("Collectors.maxBy(): " + max.orElse("none"));

        Optional<String> min = words.stream().collect(Collectors.minBy(Comparator.comparingInt(String::length)));
        System.out.println("Collectors.minBy(): " + min.orElse("none"));

        int sum = words.stream().collect(Collectors.summingInt(String::length));
        System.out.println("Collectors.summingInt(): " + sum);

        double avg = words.stream().collect(Collectors.averagingInt(String::length));
        System.out.println("Collectors.averagingInt(): " + avg);

        IntSummaryStatistics stats = words.stream().collect(Collectors.summarizingInt(String::length));
        System.out.println("Collectors.summarizingInt(): " + stats);
    }

    public static void main(String[] args) {
        arrayToStreamExample();
        listToStreamExample();
        mapToStreamExample();
        setToStreamExample();
        streamToArrayExample();
        streamToListExample();
        streamToSetExample();
        streamToMapExample();
        charsToStreamExample();
        stringArrayToStreamExample();
        arrayOfSentencesToStreamExample();
        collectorsExamples();
    }
}
