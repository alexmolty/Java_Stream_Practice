package shuffle;

import java.util.*;
import java.util.stream.Collectors;

public class App {
    public static void main(String[] args) {
        int[] ar = {5, 6, 7, 8, 9};
        displayShuffledArray(ar);
        System.out.println("========");
        displayShuffledArray2(ar);
    }

    static void displayShuffledArray(int[] arr) {
        Arrays.stream(arr).boxed().collect(Collectors.collectingAndThen(Collectors.toList(), list -> {
            Collections.shuffle(list);
            return list;
        })).forEach(System.out::println);
    }

    static void displayShuffledArray2(int[] arr) {
        new Random().ints(0, arr.length).distinct().limit(arr.length).forEach(i -> System.out.println(arr[i]));
    }
}
