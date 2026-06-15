import java.util.Arrays;
import java.util.function.Function;

public class ArrayMapper {

    public static <T> T[] arrayMapping(T[] array, Function<T, T> function) {
        if (array == null) return null;

        T[] result = Arrays.copyOf(array, array.length);

        for (int i = 0; i < result.length; i++) {
            result[i] = function.apply(result[i]);
        }

        return result;
    }
}
