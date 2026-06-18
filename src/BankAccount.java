import java.util.concurrent.locks.ReentrantLock;

public class BankAccount {
    private final String accountNumber;
    private long balance;
    private final ReentrantLock lock = new ReentrantLock();

    public BankAccount(String accountNumber, long initialBalance) {
        this.accountNumber = accountNumber;
        this.balance = initialBalance;
    }


    public void deposit(long amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Сумма должна быть положительная");
        }

        lock.lock();
        try {
            balance += amount;
            System.out.println(Thread.currentThread().getName() +
                    " пополнил счет " + accountNumber + " на " + amount +
                    ". Новый баланс: " + balance);
        } finally {
            lock.unlock();
        }
    }


    public boolean withdraw(long amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Сумма должна быть положительная");
        }

        lock.lock();
        try {
            if (balance < amount) {
                System.out.println(Thread.currentThread().getName() +
                        " недостаточно средств на счете " + accountNumber +
                        ". Баланс: " + balance + ", запрошено: " + amount);
                return false;
            }

            balance -= amount;
            System.out.println(Thread.currentThread().getName() +
                    " снял со счета " + accountNumber + " " + amount +
                    ". Новый баланс: " + balance);
            return true;
        } finally {
            lock.unlock();
        }
    }

    public long getBalance() {
        lock.lock();
        try {
            return balance;
        } finally {
            lock.unlock();
        }
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public ReentrantLock getLock() {
        return lock;
    }
}
