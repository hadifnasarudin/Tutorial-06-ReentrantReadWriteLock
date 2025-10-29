public class MultiThreadExample {
    public static void main(String[]args) {
        for (int i = 0; i<=5; i++) {
            Thread t =new Thread(new NumberPrinter(i), "Thread" + i );
            t.start();
        }
    }
}

//Runnable Class
class NumberPrinter implements Runnable {
    private int threadNumber;

    public NumberPrinter(int threadNumber) {
        this.threadNumber = threadNumber;
    }

    @Override
    public void run() {
//        Setiap thread print no 0 - 5
        for (int i = 0; i <= 5; i++) {
            System.out.println("Thread " + threadNumber + " is printing number : " + i + " from the list");
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
