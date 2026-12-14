package androidx.collection;

/** CircularIntArray.java */
public final class CircularIntArray {
    private int mCapacityBitmask;
    private int[] mElements;
    private int mHead;
    private int mTail;

    public CircularIntArray() {
        this(8);
    }

    public CircularIntArray(int value) {
        if (value < 1) {
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException("capacity must be >= 1");
            throw illegalArgumentException;
        }
        if (value > 0x40000000) {
            IllegalArgumentException illegalArgumentException2 = new IllegalArgumentException("capacity must be <= 2^30");
            throw illegalArgumentException2;
        }
        int value2 = Integer.bitCount(value);
        if (value2 == 1) {
            int value3 = (value + -1);
            this.mCapacityBitmask = value3;
            int[] array = new int[value];
            this.mElements = array;
            return;
        }
        int value4 = (value + -1);
        int value5 = Integer.highestOneBit(value4);
        int value6 = (value5 << 1);
        int value7 = (value6 + -1);
        this.mCapacityBitmask = value7;
        int[] array2 = new int[value6];
        this.mElements = array2;
    }

    private void doubleCapacity() {
        int[] array = this.mElements;
        int length = array.length;
        int value = this.mHead;
        int value2 = (length - value);
        int value3 = (length << 1);
        if (value3 < 0) {
            RuntimeException runtimeException = new RuntimeException("Max array capacity exceeded");
            throw runtimeException;
        }
        int[] array2 = new int[value3];
        System.arraycopy((Object) array, value, (Object) array2, 0, value2);
        int[] array3 = this.mElements;
        int value4 = this.mHead;
        System.arraycopy((Object) array3, 0, (Object) array2, value2, value4);
        this.mElements = array2;
        this.mHead = 0;
        this.mTail = length;
        int value5 = (value3 + -1);
        this.mCapacityBitmask = value5;
    }

    public void addFirst(int value) {
        int value2 = this.mHead;
        int value3 = (value2 + -1);
        int value4 = this.mCapacityBitmask;
        int value5 = (value3 & value4);
        this.mHead = value5;
        int[] array = this.mElements;
        array[value5] = value;
        int value6 = this.mTail;
        if (value5 != value6) {
            return;
        }
        this.doubleCapacity();
    }

    public void addLast(int value) {
        int[] array = this.mElements;
        int value2 = this.mTail;
        array[value2] = value;
        int value3 = (value2 + 1);
        int value4 = this.mCapacityBitmask;
        int value5 = (value4 & value3);
        this.mTail = value5;
        int value6 = this.mHead;
        if (value5 != value6) {
            return;
        }
        this.doubleCapacity();
    }

    public void clear() {
        int value = this.mHead;
        this.mTail = value;
    }

    public int get(int value) {
        if (value < 0) {
            ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException = new ArrayIndexOutOfBoundsException();
            throw arrayIndexOutOfBoundsException;
        }
        int value2 = this.size();
        if (value >= value2) {
            ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException2 = new ArrayIndexOutOfBoundsException();
            throw arrayIndexOutOfBoundsException2;
        }
        int[] array = this.mElements;
        int value3 = this.mHead;
        int value4 = (value3 + value);
        int value5 = this.mCapacityBitmask;
        int value6 = (value5 & value4);
        return array[value6];
    }

    public int getFirst() {
        int value = this.mHead;
        int value2 = this.mTail;
        if (value == value2) {
            ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException = new ArrayIndexOutOfBoundsException();
            throw arrayIndexOutOfBoundsException;
        }
        int[] array = this.mElements;
        return array[value];
    }

    public int getLast() {
        int value = this.mHead;
        int value2 = this.mTail;
        if (value == value2) {
            ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException = new ArrayIndexOutOfBoundsException();
            throw arrayIndexOutOfBoundsException;
        }
        int[] array = this.mElements;
        int value3 = (value2 + -1);
        int value4 = this.mCapacityBitmask;
        int value5 = (value3 & value4);
        return array[value5];
    }

    public boolean isEmpty() {
        int value = this.mHead;
        int value2 = this.mTail;
        if (value != value2) {
            return false;
        }
        return true;
    }

    public int popFirst() {
        int value = this.mHead;
        int value2 = this.mTail;
        if (value == value2) {
            ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException = new ArrayIndexOutOfBoundsException();
            throw arrayIndexOutOfBoundsException;
        }
        int[] array = this.mElements;
        int value3 = array[value];
        int value4 = (value + 1);
        int value5 = this.mCapacityBitmask;
        int value6 = (value4 & value5);
        this.mHead = value6;
        return value3;
    }

    public int popLast() {
        int value = this.mHead;
        int value2 = this.mTail;
        if (value == value2) {
            ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException = new ArrayIndexOutOfBoundsException();
            throw arrayIndexOutOfBoundsException;
        }
        int value3 = (value2 + -1);
        int value4 = this.mCapacityBitmask;
        int value5 = (value4 & value3);
        int[] array = this.mElements;
        int value6 = array[value5];
        this.mTail = value5;
        return value6;
    }

    public void removeFromEnd(int value) {
        if (value > 0) {
            int value2 = this.size();
            if (value > value2) {
                ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException = new ArrayIndexOutOfBoundsException();
                throw arrayIndexOutOfBoundsException;
            }
            int value3 = this.mTail;
            int value4 = (value3 - value);
            int value5 = this.mCapacityBitmask;
            int value6 = (value5 & value4);
            this.mTail = value6;
            return;
        }
    }

    public void removeFromStart(int value) {
        if (value > 0) {
            int value2 = this.size();
            if (value > value2) {
                ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException = new ArrayIndexOutOfBoundsException();
                throw arrayIndexOutOfBoundsException;
            }
            int value3 = this.mHead;
            int value4 = (value3 + value);
            int value5 = this.mCapacityBitmask;
            int value6 = (value5 & value4);
            this.mHead = value6;
            return;
        }
    }

    public int size() {
        int value = this.mTail;
        int value2 = this.mHead;
        int value3 = (value - value2);
        int value4 = this.mCapacityBitmask;
        return (value3 & value4);
    }
}
