package H8;

/** ArrayMap.kt */
public final class i$a implements java.util.Iterator, u7.a {
    public i$a() {}

    public Void a() {
        java.util.NoSuchElementException noSuchElementException = new java.util.NoSuchElementException();
        throw noSuchElementException;
    }

    public boolean hasNext() {
        return false;
    }

    public Object next() {
        Void item = this.a();
        return item;
    }

    public void remove() {
        UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Operation is not supported for read-only collection");
        throw unsupportedOperationException;
    }
}
