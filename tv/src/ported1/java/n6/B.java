package n6;

/** Collections.kt */
public final class B implements java.util.ListIterator, C6.a {
    public static final n6.B e;

    static {
        n6.B item = new n6.B();
        e = item;
    }

    public B() {}

    public Void a() {
        java.util.NoSuchElementException noSuchElementException = new java.util.NoSuchElementException();
        throw noSuchElementException;
    }

    public void add(Object object) {
        UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Operation is not supported for read-only collection");
        throw unsupportedOperationException;
    }

    public Void b() {
        java.util.NoSuchElementException noSuchElementException = new java.util.NoSuchElementException();
        throw noSuchElementException;
    }

    public boolean hasNext() {
        return false;
    }

    public boolean hasPrevious() {
        return false;
    }

    public Object next() {
        Void item = this.a();
        return item;
    }

    public int nextIndex() {
        return 0;
    }

    public Object previous() {
        Void item = this.b();
        return item;
    }

    public int previousIndex() {
        return -1;
    }

    public void remove() {
        UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Operation is not supported for read-only collection");
        throw unsupportedOperationException;
    }

    public void set(Object object) {
        UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Operation is not supported for read-only collection");
        throw unsupportedOperationException;
    }
}
