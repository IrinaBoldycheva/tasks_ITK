import java.util.LinkedList;
import java.util.Queue;

public class BlockingQueue<T> {
    private final Queue<T> queue;
    private final int maxSize;
    private final Object lock = new Object();


    public BlockingQueue(int maxSize) {
        if (maxSize <= 0) {
            throw new IllegalArgumentException("Max size должен быть больше 0");
        }
        this.queue = new LinkedList<>();
        this.maxSize = maxSize;
    }

    public void enqueue(T element) throws InterruptedException {
        synchronized (lock) {
            while (queue.size() == maxSize) {
                System.out.println(Thread.currentThread().getName() +
                        " ждет: очередь переполнена (" + maxSize + ")");
                lock.wait();
            }

            queue.offer(element);
            System.out.println(Thread.currentThread().getName() +
                    " добавил: " + element + ", размер: " + queue.size());
            lock.notify();
        }
    }

    public T dequeue() throws InterruptedException {
        synchronized (lock) {
            while (queue.isEmpty()) {
                System.out.println(Thread.currentThread().getName() +
                        " ждет: очередь пустая");
                lock.wait();
            }

            T element = queue.poll();
            System.out.println(Thread.currentThread().getName() +
                    " извлек: " + element + ", размер: " + queue.size());

            lock.notify();

            return element;
        }
    }
}