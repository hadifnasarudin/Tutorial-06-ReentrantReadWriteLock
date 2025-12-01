package Week_08;

public class Main {
    public static void main(String[] args) {

        BankAccountWithLock account = new BankAccountWithLock(1000);

        // Thread untuk baca balance
        Thread reader = new Thread(() -> {
            for (int i = 0; i < 3; i++) {
                account.getBalance();
                try { Thread.sleep(200); } catch (InterruptedException e) {}
            }
        }, "Reader-Thread ");

        // Thread untuk withdraw 1
        Thread t1 = new Thread(() -> {
            account.withdraw(300);
            account.getBalance();
        }, "Withdraw-1 ");

        // Thread untuk withdraw 2
        Thread t2 = new Thread(() -> {
            account.withdraw(500);
            account.getBalance();
        }, "Withdraw-2 ");

        reader.start();
        t1.start();
        t2.start();

        // Tunggu semua thread habis
        try {
            reader.join();
            t1.join();
            t2.join();
        } catch (InterruptedException e) { }
    }
}
