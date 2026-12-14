package m6;

/** UByteArray.kt */
public final class v$a implements java.util.Iterator, C6.a {
    public final byte[] e;
    public int i;

    public v$a(byte[] array) {
        kotlin.jvm.internal.p.f((Object) array, "array");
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
        return m6.u.e(value4);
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
        m6.u item = m6.u.d(value);
        return item;
    }

    public void remove() {
        UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Operation is not supported for read-only collection");
        throw unsupportedOperationException;
    }
}
