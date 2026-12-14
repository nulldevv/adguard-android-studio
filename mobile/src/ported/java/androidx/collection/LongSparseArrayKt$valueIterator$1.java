package androidx.collection;

/** LongSparseArray.kt */
public final class LongSparseArrayKt$valueIterator$1 implements java.util.Iterator, u7.a {
    final androidx.collection.LongSparseArray $this_valueIterator;
    private int index;

    public LongSparseArrayKt$valueIterator$1(androidx.collection.LongSparseArray longSparseArray) {
        this.$this_valueIterator = longSparseArray;
    }

    public final int getIndex() {
        return this.index;
    }

    public boolean hasNext() {
        int value = this.index;
        androidx.collection.LongSparseArray longSparseArray = this.$this_valueIterator;
        int value2 = longSparseArray.size();
        if (value >= value2) {
            return false;
        }
        return true;
    }

    public Object next() {
        androidx.collection.LongSparseArray longSparseArray = this.$this_valueIterator;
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
