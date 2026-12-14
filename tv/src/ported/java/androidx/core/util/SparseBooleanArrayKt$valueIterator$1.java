package androidx.core.util;

/** SparseBooleanArray.kt */
public final class SparseBooleanArrayKt$valueIterator$1 extends n6.o {
    final android.util.SparseBooleanArray $this_valueIterator;
    private int index;

    public SparseBooleanArrayKt$valueIterator$1(android.util.SparseBooleanArray sparseBooleanArray) {
        super();
        this.$this_valueIterator = sparseBooleanArray;
    }

    public final int getIndex() {
        return this.index;
    }

    public boolean hasNext() {
        int value = this.index;
        android.util.SparseBooleanArray sparseBooleanArray = this.$this_valueIterator;
        int value2 = sparseBooleanArray.size();
        if (value >= value2) {
            return false;
        }
        return true;
    }

    public boolean nextBoolean() {
        android.util.SparseBooleanArray sparseBooleanArray = this.$this_valueIterator;
        int value = this.index;
        int value2 = (value + 1);
        this.index = value2;
        return sparseBooleanArray.valueAt(value);
    }

    public final void setIndex(int value) {
        this.index = value;
    }
}
