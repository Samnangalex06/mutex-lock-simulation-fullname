import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class Bank implements Runnable {

    static int balance = 0;
    static Lock lock = new ReentrantLock();   // 🔐 lock

    public void deposit() {
        balance += 100;
    }

    public void withdraw() {
        balance -= 100;
    }

    public int getValue() {
        return balance;
    }

    @Override
    public void run() {
        lock.lock();   // 🔒 lock (like `with Bank.lock:` in Python)
        try {
            deposit();
            System.out.println(
                "Value for Thread after deposit " +
                Thread.currentThread().getName() +
                " " + getValue()
            );

            withdraw();
            System.out.println(
                "Value for Thread after withdraw " +
                Thread.currentThread().getName() +
                " " + getValue()
            );
        } finally {
            lock.unlock();   // 🔓 unlock
        }
    }
}
