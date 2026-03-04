public class DeadlockProgram {
    public static void main(String[] args) {
        final Object o1 = new Object();
        final Object o2 = new Object();

        Thread t1 = new Thread(() -> {
            synchronized (o1) {
                System.out.println("Thread 1 locked o1");
                synchronized (o2) {
                    System.out.println("Thread 1 locked o2");
                }
            }
        });

        Thread t2 = new Thread(() -> {
            synchronized (o2) {
                System.out.println("Thread 2 locked o2");
                synchronized (o1) {
                    System.out.println("Thread 2 locked o1");
                }
            }
        });

        t1.start();
        t2.start();
    }
}