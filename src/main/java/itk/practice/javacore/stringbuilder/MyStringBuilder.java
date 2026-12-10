package itk.practice.javacore.stringbuilder;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

public class MyStringBuilder {

    private final Deque<Snapshot> history = new ArrayDeque<>();

    private char[] value;
    private int count;

    public MyStringBuilder() {
        this.value = new char[16];
        this.count = 0;
    }

    private void saveSnapshot() {
        history.push(new Snapshot(value, count));
    }

    private void recalculateCapacity(int reqCapacity) {
        if (reqCapacity < value.length) return;
        int newCapacity = Math.max(value.length * 2 + 2, reqCapacity);
        value = Arrays.copyOf(value, newCapacity);
    }

    public MyStringBuilder append(String str) {
        saveSnapshot();
        recalculateCapacity(count + str.length());
        for (int i = 0; i < str.length(); i++) {
            value[count++] = str.charAt(i);
        }
        return this;
    }

    public MyStringBuilder append(char ch) {
        saveSnapshot();
        recalculateCapacity(count + 1);
        value[count++] = ch;
        return this;
    }

    public MyStringBuilder undo() {
        if (history.isEmpty()) return this;
        var snapshot = history.pop();
        value = snapshot.value();
        count = snapshot.count();
        return this;
    }

    @Override
    public String toString() {
        return new String(value, 0, count);
    }

    private record Snapshot(
            char[] value,
            int count
    ) {
        public Snapshot(char[] value, int count) {
            this.value = Arrays.copyOf(value, value.length);
            this.count = count;
        }

        @Override
        public char[] value() {
            return Arrays.copyOf(value, value.length);
        }
    }
}
