package Week_01;

public class MainThread {
    public static void main(String[] args) {

        System.out.println(Thread.currentThread().getName());
        System.out.println(Thread.currentThread().getId());


        //Buat thread baru

        Thread t1 = new Thread(() -> {
            System.out.println("New thread name: " + Thread.currentThread().getName());
            System.out.println("New thread id: " + Thread.currentThread().getId());
        });
        t1.start();
    }
}