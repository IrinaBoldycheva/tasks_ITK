import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

public class ConcurrentBank {
    private final List<BankAccount> accounts = new ArrayList<>();
    private final AtomicLong accountNumberGenerator = new AtomicLong(1);

    public BankAccount createAccount(long initialBalance) {
        if (initialBalance < 0) {
            throw new IllegalArgumentException("Начальный баланс не может быть отрицательным");
        }

        String accountNumber = String.format("%08d", accountNumberGenerator.getAndIncrement());
        BankAccount account = new BankAccount(accountNumber, initialBalance);

        synchronized (accounts) {
            accounts.add(account);
        }

        System.out.println("Создан счет " + accountNumber + " с балансом " + initialBalance);
        return account;
    }

    public boolean transfer(BankAccount from, BankAccount to, long amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Перевод должен быть положительным");
        }

        if (from == to) {
            throw new IllegalArgumentException("Невозможно перевести на тот же самый счет");
        }

        // для избежания deadlock
        BankAccount firstLock = from.getAccountNumber().compareTo(to.getAccountNumber()) < 0 ? from : to;
        BankAccount secondLock = from.getAccountNumber().compareTo(to.getAccountNumber()) < 0 ? to : from;

        firstLock.getLock().lock();
        secondLock.getLock().lock();

        try {
            if (from.getBalance() < amount) {
                System.out.println(Thread.currentThread().getName() +
                        " перевод " + amount + " от " + from.getAccountNumber() +
                        " к " + to.getAccountNumber() + " ОТМЕНЕН: недостаточно средств");
                return false;
            }

            from.withdraw(amount);
            to.deposit(amount);

            System.out.println(Thread.currentThread().getName() +
                    " перевод " + amount + " от " + from.getAccountNumber() +
                    " к " + to.getAccountNumber() + " УСПЕШНО ВЫПОЛНЕН");
            return true;

        } finally {
            secondLock.getLock().unlock();
            firstLock.getLock().unlock();
        }
    }

    public long getTotalBalance() {
        long total = 0;

        synchronized (accounts) {
            for (BankAccount account : accounts) {
                total += account.getBalance();
            }
        }

        return total;
    }
}
