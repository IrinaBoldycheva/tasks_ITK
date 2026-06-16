import java.util.HashMap;
import java.util.Map;

public class CounterElements {
    public static <T> Map<T, Integer> countElements(T[] array) {
        if (array == null) {
            return new HashMap<>();
        }

        Map<T, Integer> result = new HashMap<>();

        for (T element : array) {
            if (result.containsKey(element)) {
                result.put(element, result.get(element) + 1);
            } else {
                result.put(element, 1);
            }
        }
        return result;
    }
}
