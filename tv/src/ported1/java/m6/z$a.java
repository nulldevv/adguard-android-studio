package m6;

/** ULongArray.kt */
public final class z$a implements java.util.Iterator, C6.a {
    public final long[] e;
    public int i;

    public z$a(long[] array) {
        kotlin.jvm.internal.p.f((Object) array, "array");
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
        return m6.y.e(value4);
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
        m6.y item = m6.y.d(value);
        return item;
    }

    public void remove() {
        UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Operation is not supported for read-only collection");
        throw unsupportedOperationException;
    }
}
