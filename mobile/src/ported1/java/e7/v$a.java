package e7;

/** UByteArray.kt */
public final class v$a implements java.util.Iterator, u7.a {
    public final byte[] e;
    public int i;

    public v$a(byte[] array) {
        kotlin.jvm.internal.p.g((Object) array, "array");
        this.e = array;
    }

    public byte a() {
        int value = this.i;
        byte[] array = this.e;
        int length = array.length;
        if (value >= length) {
            int value2 = this.i;
            String text = String.valueOf(value2);
            java.util.NoSuchElementException noSuchElementException = new java.util.NoSuchElementException(text);
            throw noSuchElementException;
        }
        int value3 = (value + 1);
        this.i = value3;
        byte value4 = array[value];
        return e7.u.d(value4);
    }

    public boolean hasNext() {
        int value = this.i;
        byte[] array = this.e;
        int length = array.length;
        if (value >= length) {
            return false;
        }
        return true;
    }

    public Object next() {
        byte value = this.a();
        e7.u item = e7.u.c(value);
        return item;
    }

    public void remove() {
        UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Operation is not supported for read-only collection");
        throw unsupportedOperationException;
    }
}
