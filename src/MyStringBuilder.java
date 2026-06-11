public class MyStringBuilder {
    private char[] value;
    private int count;
    private Snapshot lastSnapshot;

    private static final int DEFAULT_CAPACITY = 20;

    public MyStringBuilder() {
        value = new char[DEFAULT_CAPACITY];
        count = 0;
        saveSnapshot();
    }
    public MyStringBuilder(String str) {
        value = new char[str.length() + DEFAULT_CAPACITY];
        count = str.length();
        str.getChars(0, count, value, 0);
        saveSnapshot();
    }

    private static class Snapshot {
        private final char[] valueCopy;
        private final int count;

        public Snapshot(char[] value, int count) {
            this.valueCopy = value.clone();
            this.count = count;
        }

        public char[] getValueCopy() {
            return valueCopy.clone();  // возвращаем копию
        }

        public int getCount() {
            return count;
        }
    }

    private void saveSnapshot() {
        lastSnapshot = new Snapshot(value, count);
    }

    private void restoreFromSnapshot(Snapshot snapshot) {
        this.value = snapshot.getValueCopy();
        this.count = snapshot.getCount();
    }


    private void ensureCapacity(int minCapacity) {
        if (minCapacity > value.length) {
            int newCapacity = value.length * 2 + 2;
            if (newCapacity < minCapacity) {
                newCapacity = minCapacity;
            }
            char[] newValue = new char[newCapacity];
            System.arraycopy(value, 0, newValue, 0, count);
            value = newValue;
        }
    }

    public MyStringBuilder append(String str) {
        saveSnapshot();

        if (str == null) {
            str = "null";
        }
        int newCount = count + str.length();
        ensureCapacity(newCount);
        str.getChars(0, str.length(), value, count);
        count = newCount;
        return this;
    }

    public MyStringBuilder delete(int start, int end) {
        saveSnapshot();

        if (start < 0 || start > end || end > count) {
            throw new IndexOutOfBoundsException();
        }
        int length = end - start;
        System.arraycopy(value, end, value, start, count - end);
        count -= length;
        return this;
    }

    public MyStringBuilder insert(int offset, String str) {
        saveSnapshot();

        if (offset < 0 || offset > count) {
            throw new IndexOutOfBoundsException();
        }
        if (str == null) {
            str = "null";
        }
        int newCount = count + str.length();
        ensureCapacity(newCount);
        System.arraycopy(value, offset, value, offset + str.length(), count - offset);
        str.getChars(0, str.length(), value, offset);
        count = newCount;
        return this;
    }

    public void undo() {
        if (lastSnapshot == null) {
            System.out.println("Нечего отменять!");
            return;
        }
        restoreFromSnapshot(lastSnapshot);
        System.out.println("Операция отменена!");
    }

    @Override
    public String toString() {
        return new String(value, 0, count);
    }
}
