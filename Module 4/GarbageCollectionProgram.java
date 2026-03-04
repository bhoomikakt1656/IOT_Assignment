public class GarbageCollectionProgram {
    public static void main(String[] args) {
        GarbageCollectionProgram obj = new GarbageCollectionProgram();
        obj = null;
        System.gc();
        System.out.println("Garbage Collection requested");
    }
}