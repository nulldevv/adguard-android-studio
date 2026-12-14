package androidx.core.util;

/** SparseArray.kt */
public final class SparseArrayKt$valueIterator$1 implements java.util.Iterator, u7.a {
    final android.util.SparseArray $this_valueIterator;
    private int index;

    public SparseArrayKt$valueIterator$1(android.util.SparseArray sparseArray) {
        this.$this_valueIterator = sparseArray;
    }

    public final int getIndex() {
        return this.index;
    }

    public boolean hasNext() {
        int value = this.index;
        android.util.SparseArray sparseArray = this.$this_valueIterator;
        int value2 = sparseArray.size();
        if (value >= value2) {
            return false;
        }
        return true;
    }

    public Object next() {
        android.util.SparseArray sparseArray = this.$this_valueIterator;
        int value = this.index;
        int value2 = (value + 1);
        this.index = value2;
        return sparseArray.valueAt(value);
    }

    public void remove() {
        UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Operation is not supported for read-only collection");
        throw unsupportedOperationException;
    }

    public final void setIndex(int value) {
        this.index = value;
    }
}
