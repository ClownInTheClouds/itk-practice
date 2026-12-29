package itk.practice.algorithm;

// Ограничения:
// - Элементы должны добавляться поочерёдно: 1 элемент из первого списка, затем 1 элемент из второго.
// - Необходимо корректно обработать ситуацию, когда списки имеют разную длину.
// - Метод должен вернуть новый результирующий список.
// Примеры:
//
// input:
// first = [1, 2, 3]
// second = [4, 5, 6]
// output:
// [1, 4, 2, 5, 3, 6]
//
// input:
// first = [1, 2, 3, 4]
// second = [5, 6]
// output:
// [1, 5, 2, 6, 3, 4]
//
// input:
// first = [1]
// second = [2, 3, 4]
// output:
// [1, 2, 3, 4]

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println(mergeSnake(List.of(1, 2, 3), List.of(4, 5, 6)));     // expected [1, 4, 2, 5, 3, 6]
        System.out.println(mergeSnake(List.of(1, 2, 3, 4), List.of(5, 6)));     // expected [1, 5, 2, 6, 3, 4]
        System.out.println(mergeSnake(List.of(1), List.of(2, 3, 4)));       // expected [1, 2, 3, 4]

        System.out.println("======================");

        System.out.println(mergeSnake2(List.of(1, 2, 3), List.of(4, 5, 6)));     // expected [1, 4, 2, 5, 3, 6]
        System.out.println(mergeSnake2(List.of(1, 2, 3, 4), List.of(5, 6)));     // expected [1, 5, 2, 6, 3, 4]
        System.out.println(mergeSnake2(List.of(1), List.of(2, 3, 4)));       // expected [1, 2, 3, 4]
    }

    public static List<Integer> mergeSnake(List<Integer> first, List<Integer> second) {
        if (first == null || second == null) {
            return new ArrayList<>();
        }
        int maxLength = Math.max(first.size(), second.size());
        var result = new ArrayList<Integer>(first.size() + second.size());
        for (int i = 0; i < maxLength; i++) {
            if (i + 1 <= first.size()) {
                result.add(first.get(i));
            }
            if (i + 1 <= second.size()) {
                result.add(second.get(i));
            }
        }
        return result;
    }

    public static List<Integer> mergeSnake2(List<Integer> first, List<Integer> second) {
        if (first == null || second == null) {
            return new ArrayList<>();
        }
        int i = 0, j = 0;
        boolean firstCond, secondCond;
        var result = new ArrayList<Integer>(first.size() + second.size());
        while (true) {
            firstCond = i + 1 <= first.size();
            secondCond = j + 1 <= second.size();
            if (!firstCond && !secondCond) break;
            if (firstCond) {
                result.add(first.get(i++));
            }
            if (secondCond) {
                result.add(second.get(j++));
            }
        }
        return result;
    }
}
