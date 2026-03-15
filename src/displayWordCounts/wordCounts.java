package displayWordCounts;

import java.util.Arrays;
import java.util.stream.Collectors;

public class wordCounts {
    public static void main(String[] args) {
        String text = "lmn, vf ab a lmn: ab lmn";
        displayWordCounts(text);
    }

    public static void displayWordCounts(String text) {
        text = text.trim().toLowerCase().replaceAll("[^a-z ]", "");
        String[] words = text.split(" ");
        Arrays.stream(words)
                .filter(word -> !word.isEmpty())
                .collect(Collectors.toMap(w -> w, w -> 1, Integer::sum))
                .entrySet().stream()
                .sorted((e1, e2) -> {
                    int res = e2.getValue().compareTo(e1.getValue());
                    return res == 0 ? e1.getKey().compareTo(e2.getKey()) : res;
                })
                .forEach(s -> System.out.println(s.getKey() + " -> " + s.getValue())
                );
    }
}

