package src.basics;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class UsingString {

    public static void main(String[] args){
        List<String> names = Arrays.asList(
                "Ankit", "Ravi", "Amit", "John",
                "Ajay", "Ravi", "Ankit", "Alexander"
        );
        solutions(names);
    }

    public static void solutions(List<String> names){
        List<String> startWith = names.stream()
                .filter(n -> n.startsWith("A"))
                .toList();

        boolean startWith1 = names.stream()
                .anyMatch(n -> n.startsWith("A"));

        List<String> upperCase = names.stream()
                .map(n -> n.toUpperCase())
                .toList();

        List<String> length = names.stream()
                .filter(n -> n.length()>4)
                .toList();

        Optional<String> longest = names.stream()
                .max(Comparator.comparingInt(String::length));

        List<String> sortByLeng = names.stream()
                .sorted(Comparator.comparing(String::length))  // .sorted(Comparator.comparing(String::length).reversed)
                .toList();

        List<String> desc = names.stream().sorted(Comparator.reverseOrder()).toList();

        List<String> descByLeng = names.stream().sorted(Comparator.comparingInt(String::length).reversed()).toList();

        List<String> sortedNames = names.stream()
                .sorted(Comparator.comparing(String::length)
                        .thenComparing(Comparator.naturalOrder()))
                .toList();

        Map<String, Long> counts = names.stream()
                .collect(Collectors.groupingBy(n->n, Collectors.counting()));

        List<String> exactlyOne = names.stream()
                .collect(Collectors.groupingBy(n->n, Collectors.counting()))
                .entrySet()
                .stream()
                .filter(n->n.getValue() == 1)
                .map(Map.Entry::getKey)
                .toList();

        List<String> withoutVowels = names.stream()
                .filter(n -> n.toLowerCase()
                        .chars()
                        .noneMatch(c -> "aeiou".indexOf(c) >= 0))
                .toList();

        List<String> hasVowlesAndCons = names.stream()
                .filter(n -> {
                    String s = n.toLowerCase();
                    boolean hasVowel = s.chars().anyMatch(c -> "aeiou".indexOf(c) >=0); // returns its index value if present else -1
                    boolean hasCons = s.chars().anyMatch(c -> "aeiou".indexOf(c)== -1 &&
                            c >= 'a' && c <= 'z');
                    return hasVowel && hasCons;
                }).toList();

        long count = names.stream()
                .filter(n -> n.startsWith("A"))
                .count();

        String join = names.stream()
                .collect(Collectors.joining(",", "[", "]"));

        // isEmpty()	Checks whether length is 0
        List<String> result = names.stream()
                .filter(n -> n != null && !n.isBlank()) // Checks empty or whitespace-only strings
                .toList();

        List<String> stAndEndSame = names.stream()
                .filter(n -> !n.toLowerCase().isEmpty())
                .filter(n -> n.toLowerCase().charAt(0) ==  n.toLowerCase().charAt(n.length()-1))
                .toList();

        String s = "swiss";
        Character firstNonRepChar = s.chars()
                .mapToObj(c -> (char)c)
                .collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()))
                .entrySet()
                .stream()
                .filter(entry -> entry.getValue() ==1)
                .map(entry -> entry.getKey())
                .findFirst()
                .orElse(null);

        Set<Character> seen = new HashSet<>();
        Character firstRepChar = s.chars()
                .mapToObj(c-> (char)c)
                .filter(ch -> !seen.add(ch))
                .findFirst()
                .orElse(null);

    }
}
