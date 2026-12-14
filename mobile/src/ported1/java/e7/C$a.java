package e7;

/** UShortArray.kt */
public final class C$a implements java.util.Iterator, u7.a {
    public final short[] e;
    public int i;

    public C$a(short[] array) {
        kotlin.jvm.internal.p.g((Object) array, "array");
        this.e = array;
    }

    public short a() {
        int value = this.i;
        short[] array = this.e;
        int length = array.length;
        if (value >= length) {
            int value2 = this.i;
            String text = String.valueOf(value2);
            java.util.NoSuchElementException noSuchElementException = new java.util.NoSuchElementException(text);
            throw noSuchElementException;
        }
        int value3 = (value + 1);
        this.i = value3;
        short value4 = array[value];
        return e7.B.d(value4);
    }

    public boolean hasNext() {
        int value = this.i;
        short[] array = this.e;
        int length = array.length;
        if (value >= length) {
            return false;
        }
        return true;
    }

    public Object next() {
        short value = this.a();
        e7.B item = e7.B.c(value);
        return item;
    }

    public void remove() {
        UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Operation is not supported for read-only collection");
        throw unsupportedOperationException;
    }
}
