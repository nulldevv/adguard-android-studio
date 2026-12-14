package P7;

/** ArrayMap.kt */
public final class o$a implements java.util.Iterator, C6.a {
    public boolean e;
    public final P7.o i;

    public o$a(P7.o item) {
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
        P7.o item = this.i;
        return item.d();
    }

    public void remove() {
        UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Operation is not supported for read-only collection");
        throw unsupportedOperationException;
    }
}
