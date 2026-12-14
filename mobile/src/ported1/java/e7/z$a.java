package e7;

/** ULongArray.kt */
public final class z$a implements java.util.Iterator, u7.a {
    public final long[] e;
    public int i;

    public z$a(long[] array) {
        kotlin.jvm.internal.p.g((Object) array, "array");
        this.e = array;
    }

    public long a() {
        int value = this.i;
        long[] array = this.e;
        int length = array.length;
        if (value >= length) {
            int value2 = this.i;
            String text = String.valueOf(value2);
            java.util.NoSuchElementException noSuchElementException = new java.util.NoSuchElementException(text);
            throw noSuchElementException;
        }
        int value3 = (value + 1);
        this.i = value3;
        long value4 = array[value];
        return e7.y.d(value4);
    }

    public boolean hasNext() {
        int value = this.i;
        long[] array = this.e;
        int length = array.length;
        if (value >= length) {
            return false;
        }
        return true;
    }

    public Object next() {
        long value = this.a();
        e7.y item = e7.y.c(value);
        return item;
    }

    public void remove() {
        UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Operation is not supported for read-only collection");
        throw unsupportedOperationException;
    }
}
