public class StringDemo {
    public static void main(String[] args) {
        String s = "Hello";
        s = s + " World";
        System.out.println(s);

        StringBuilder sb = new StringBuilder("Hello");
        sb.append(" World");
        System.out.println(sb);

        StringBuffer sbf = new StringBuffer("Hello");
        sbf.append(" World");
        System.out.println(sbf);
    }
}