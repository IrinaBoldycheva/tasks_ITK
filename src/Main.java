import java.util.Arrays;


public class Main {
    public static void main(String[] args) {
        // для проверки работоспособности
        String[] words = {"hello", "world"};
        String[] upper = ArrayMapper.arrayMapping(words, s -> s.toUpperCase());

        System.out.println(Arrays.toString(upper));

        Integer[] numbers = {1, 2, 3};
        Integer[] doubled = ArrayMapper.arrayMapping(numbers, n -> n * 5);

        System.out.println(Arrays.toString(doubled));
    }
}
