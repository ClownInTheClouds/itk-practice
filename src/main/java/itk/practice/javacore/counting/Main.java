package itk.practice.javacore.counting;

import java.util.HashMap;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        Main main = new Main();

        Map<Object, Integer> result1 = main.counting(new Object[]{"a", "b", "a", "c", "b", "a"});
        check("Test 1", result1.size() == 3
                && result1.get("a") == 3
                && result1.get("b") == 2
                && result1.get("c") == 1);

        Map<Object, Integer> result2 = main.counting(new Object[]{});
        check("Test 2", result2.isEmpty());

        Map<Object, Integer> result3 = main.counting(new Object[]{null, 1, 2, 1, null, 1});
        check("Test 3", result3.size() == 3
                && result3.get(null) == 2
                && result3.get(1) == 3
                && result3.get(2) == 1);

        Map<Object, Integer> result4 = main.counting(new Object[]{"x", "y", "z"});
        check("Test 4", result4.size() == 3
                && result4.get("x") == 1
                && result4.get("y") == 1
                && result4.get("z") == 1);

        Map<Object, Integer> result5 = main.counting(new Object[]{5, 5, 5, 5, 5});
        check("Test 5", result5.size() == 1 && result5.get(5) == 5);
    }

    private Map<Object, Integer> counting(Object[] objects) {
        Map<Object, Integer> result = new HashMap<>();
        for (Object object : objects) {
            result.merge(object, 1, Integer::sum);
        }
        return result;
    }

    public static void check(String name, boolean condition) {
        System.out.println((condition ? "PASSED: " : "FAILED: ") + name);
    }
}