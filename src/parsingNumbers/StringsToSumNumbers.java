package parsingNumbers;

import java.util.List;

public class StringsToSumNumbers {
    public static void main(String[] args) {
        List<String> xs = List.of("10", " -3 ", "x", "42");
        System.out.println(parseNumbersFromStringsSum(xs));
    }

    private static int parseNumbersFromStringsSum(List<String> xs) {
        return xs.stream()
                .map(String::trim)
                .filter(x -> x.matches("-?\\d+"))
                .mapToInt(Integer::parseInt)
                .sum();
    }
}
