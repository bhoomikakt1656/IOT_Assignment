class StaticTest {
    static int count = 0;
    StaticTest() { count++; }
    static void show() {
        System.out.println(count);
    }
}

public class StaticDemoProgram {
    public static void main(String[] args) {
        new StaticTest();
        new StaticTest();
        StaticTest.show();
    }
}