package S7;

/** SmartSet.kt */
public final class g$c implements java.util.Iterator, C6.a {
    public final Object e;
    public boolean i;

    public g$c(Object object) {
        this.e = object;
        this.i = true;
    }

    public Void a() {
        UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException();
        throw unsupportedOperationException;
    }

    public boolean hasNext() {
        return this.i;
    }

    public Object next() {
        boolean flag = this.i;
        if (!flag) {
            java.util.NoSuchElementException noSuchElementException = new java.util.NoSuchElementException();
            throw noSuchElementException;
        }
        this.i = false;
        return this.e;
    }

    public void remove() {
        this.a();
    }
}
