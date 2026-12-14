package androidx.core.util;

/** LongSparseArray.kt */
public final class LongSparseArrayKt$valueIterator$1 implements java.util.Iterator, C6.a {
    final android.util.LongSparseArray $this_valueIterator;
    private int index;

    public LongSparseArrayKt$valueIterator$1(android.util.LongSparseArray longSparseArray) {
        this.$this_valueIterator = longSparseArray;
    }

    public final int getIndex() {
        return this.index;
    }

    public boolean hasNext() {
        int value = this.index;
        android.util.LongSparseArray longSparseArray = this.$this_valueIterator;
        int value2 = longSparseArray.size();
        if (value >= value2) {
            return false;
        }
        return true;
    }

    public Object next() {
        android.util.LongSparseArray longSparseArray = this.$this_valueIterator;
        int value = this.index;
        int value2 = (value + 1);
        this.index = value2;
        return longSparseArray.valueAt(value);
    }

    public void remove() {
        UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Operation is not supported for read-only collection");
        throw unsupportedOperationException;
    }

    public final void setIndex(int value) {
        this.index = value;
    }
}
