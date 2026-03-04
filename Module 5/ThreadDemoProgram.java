class MyThread extends Thread {
    public void run() {
        System.out.println("Thread class running");
    }
}

class MyRunnable implements Runnable {
    public void run() {
        System.out.println("Runnable interface running");
    }
}

public class ThreadDemoProgram {
    public static void main(String[] args) {
        MyThread t1 = new MyThread();
        Thread t2 = new Thread(new MyRunnable());
        t1.start();
        t2.start();
    }
}