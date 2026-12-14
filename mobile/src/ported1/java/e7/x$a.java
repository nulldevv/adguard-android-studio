package e7;

/** UIntArray.kt */
public final class x$a implements java.util.Iterator, u7.a {
    public final int[] e;
    public int i;

    public x$a(int[] array) {
        kotlin.jvm.internal.p.g((Object) array, "array");
        this.e = array;
    }

    public int a() {
        int value = this.i;
        int[] array = this.e;
        int length = array.length;
        if (value >= length) {
            int value2 = this.i;
            String text = String.valueOf(value2);
            java.util.NoSuchElementException noSuchElementException = new java.util.NoSuchElementException(text);
            throw noSuchElementException;
        }
        int value3 = (value + 1);
        this.i = value3;
        int value4 = array[value];
        return e7.w.d(value4);
    }

    public boolean hasNext() {
        int value = this.i;
        int[] array = this.e;
        int length = array.length;
        if (value >= length) {
            return false;
        }
        return true;
    }

    public Object next() {
        int value = this.a();
        e7.w item = e7.w.c(value);
        return item;
    }

    public void remove() {
        UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Operation is not supported for read-only collection");
        throw unsupportedOperationException;
    }
}
