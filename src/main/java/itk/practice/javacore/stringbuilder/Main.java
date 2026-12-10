package itk.practice.javacore.stringbuilder;

public class Main {
    public static void main(String[] args) {
        MyStringBuilder builder = new MyStringBuilder();

        builder.append("Hello");
        check("Test 1", "Hello".equals(builder.toString()));

        builder.append(" World");
        check("Test 2", "Hello World".equals(builder.toString()));

        builder.append('!');
        check("Test 3", "Hello World!".equals(builder.toString()));

        builder.undo();
        check("Test 4", "Hello World".equals(builder.toString()));

        builder.undo();
        check("Test 5", "Hello".equals(builder.toString()));

        builder.undo();
        check("Test 6", builder.toString().isBlank());

        builder.undo();
        check("Test 7", builder.toString().isBlank());
    }

    public static void check(String name, boolean condition) {
        System.out.println((condition ? "PASSED: " : "FAILED: ") + name);
    }
}