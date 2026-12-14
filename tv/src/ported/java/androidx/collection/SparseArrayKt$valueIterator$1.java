package androidx.collection;

/** SparseArray.kt */
public final class SparseArrayKt$valueIterator$1 implements java.util.Iterator, C6.a {
    final androidx.collection.SparseArrayCompat $this_valueIterator;
    private int index;

    public SparseArrayKt$valueIterator$1(androidx.collection.SparseArrayCompat sparseArrayCompat) {
        this.$this_valueIterator = sparseArrayCompat;
    }

    public final int getIndex() {
        return this.index;
    }

    public boolean hasNext() {
        int value = this.index;
        androidx.collection.SparseArrayCompat sparseArrayCompat = this.$this_valueIterator;
        int value2 = sparseArrayCompat.size();
        if (value >= value2) {
            return false;
        }
        return true;
    }

    public Object next() {
        androidx.collection.SparseArrayCompat sparseArrayCompat = this.$this_valueIterator;
        int value = this.index;
        int value2 = (value + 1);
        this.index = value2;
        return sparseArrayCompat.valueAt(value);
    }

    public void remove() {
        UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Operation is not supported for read-only collection");
        throw unsupportedOperationException;
    }

    public final void setIndex(int value) {
        this.index = value;
    }
}
