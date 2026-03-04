final class FinalClass {
    final int x = 10;
    final void show() {
        System.out.println(x);
    }
}

public class FinalKeywordProgram {
    public static void main(String[] args) {
        FinalClass obj = new FinalClass();
        obj.show();
    }
}