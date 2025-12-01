package Week_09;

import java.util.concurrent.locks.ReentrantLock;

public class Library {
    private ReentrantLock lock = new ReentrantLock();

    public void borrowBooks (String student, int book){
        lock.lock();
        try {
            System.out.println(student + "borrow book 1 ");
            System.out.println(student + "borrow book 2 ");
        }
        finally {
            lock.unlock();
        }
    }
}
