package H8;

/** ArrayMap.kt */
public final class o$a implements java.util.Iterator, u7.a {
    public boolean e;
    public final H8.o i;

    public o$a(H8.o item) {
        this.i = item;
        this.e = true;
    }

    public boolean hasNext() {
        return this.e;
    }

    public Object next() {
        boolean flag = this.e;
        if (!flag) {
            java.util.NoSuchElementException noSuchElementException = new java.util.NoSuchElementException();
            throw noSuchElementException;
        }
        this.e = false;
        H8.o item = this.i;
        return item.d();
    }

    public void remove() {
        UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Operation is not supported for read-only collection");
        throw unsupportedOperationException;
    }
}
