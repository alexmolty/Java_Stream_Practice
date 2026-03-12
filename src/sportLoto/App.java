package sportLoto;

import java.util.Random;

public class App {
    public static void main(String[] args) {
        sportLoto(1,10,5);
    }
    static void sportLoto(int min, int max, int numberDigits){
        if (numberDigits > (max - min + 1)) {
            throw new IllegalArgumentException("Too many digits requested for this range");
        }
        new Random().ints(min, max+1).distinct().limit(numberDigits).forEach(System.out::println);
    }
}
