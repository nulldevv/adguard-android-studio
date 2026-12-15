package androidx.collection;

/** Resizable deque backed by a power-of-two circular buffer. */
public final class CircularArray<E> {
    private int mCapacityBitmask;
    private E[] mElements;
    private int mHead;
    private int mTail;

    public CircularArray() {
        this(8);
    }

    @SuppressWarnings("unchecked")
    public CircularArray(int capacity) {
        if (capacity < 1) throw new IllegalArgumentException("capacity must be >= 1");
        if (capacity > 1 << 30) throw new IllegalArgumentException("capacity must be <= 2^30");
        int length = capacity == 1 ? 1 : Integer.highestOneBit(capacity - 1) << 1;
        mCapacityBitmask = length - 1;
        mElements = (E[]) new Object[length];
    }

    @SuppressWarnings("unchecked")
    private void doubleCapacity() {
        int length = mElements.length;
        int newLength = length << 1;
        if (newLength < 0) throw new RuntimeException("Max array capacity exceeded");

        // A full buffer wraps once at the physical end of the array.
        E[] expanded = (E[]) new Object[newLength];
        int firstRun = length - mHead;
        System.arraycopy(mElements, mHead, expanded, 0, firstRun);
        System.arraycopy(mElements, 0, expanded, firstRun, mHead);
        mElements = expanded;
        mHead = 0;
        mTail = length;
        mCapacityBitmask = newLength - 1;
    }

    public void addFirst(E element) {
        mHead = (mHead - 1) & mCapacityBitmask;
        mElements[mHead] = element;
        if (mHead == mTail) doubleCapacity();
    }

    public void addLast(E element) {
        mElements[mTail] = element;
        mTail = (mTail + 1) & mCapacityBitmask;
        if (mHead == mTail) doubleCapacity();
    }

    public void clear() {
        removeFromStart(size());
    }

    public E get(int index) {
        if (index < 0 || index >= size()) throw new ArrayIndexOutOfBoundsException();
        return mElements[(mHead + index) & mCapacityBitmask];
    }

    public E getFirst() {
        if (isEmpty()) throw new ArrayIndexOutOfBoundsException();
        return mElements[mHead];
    }

    public E getLast() {
        if (isEmpty()) throw new ArrayIndexOutOfBoundsException();
        return mElements[(mTail - 1) & mCapacityBitmask];
    }

    public boolean isEmpty() {
        return mHead == mTail;
    }

    public E popFirst() {
        E result = getFirst();
        mElements[mHead] = null;
        mHead = (mHead + 1) & mCapacityBitmask;
        return result;
    }

    public E popLast() {
        E result = getLast();
        mTail = (mTail - 1) & mCapacityBitmask;
        mElements[mTail] = null;
        return result;
    }

    public void removeFromEnd(int count) {
        if (count > size()) throw new ArrayIndexOutOfBoundsException();
        for (int removed = 0; removed < count; removed++) {
            mTail = (mTail - 1) & mCapacityBitmask;
            mElements[mTail] = null;
        }
    }

    public void removeFromStart(int count) {
        if (count > size()) throw new ArrayIndexOutOfBoundsException();
        for (int removed = 0; removed < count; removed++) {
            mElements[mHead] = null;
            mHead = (mHead + 1) & mCapacityBitmask;
        }
    }

    public int size() {
        return (mTail - mHead) & mCapacityBitmask;
    }
}
