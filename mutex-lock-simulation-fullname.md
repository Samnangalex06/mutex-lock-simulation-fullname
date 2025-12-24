Name: SAM NANGALEX

ID: e20220253

link: https://github.com/Samnangalex06/mutex-lock-simulation-fullname.git

```java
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

```

```java
public class Main {

    public static void main(String[] args) throws InterruptedException {

        Bank bankInstance = new Bank();

        Thread t1 = new Thread(bankInstance, "Thread1");
        Thread t2 = new Thread(bankInstance, "Thread2");
        Thread t3 = new Thread(bankInstance, "Thread3");

        t1.start();
        t2.start();
        t3.start();

        t1.join();
        t2.join();
        t3.join();
    }
}

```

Lock:
![alt text](<Screenshot from 2025-12-24 10-55-29.png>)

not lock:
![alt text](<Screenshot from 2025-12-24 10-55-07.png>)