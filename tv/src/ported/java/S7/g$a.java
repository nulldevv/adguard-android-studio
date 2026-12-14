package S7;

/** SmartSet.kt */
public final class g$a implements java.util.Iterator, C6.a {
    public final java.util.Iterator e;

    public g$a(Object[] array) {
        kotlin.jvm.internal.p.f((Object) array, "array");
        java.util.Iterator iterator = kotlin.jvm.internal.c.a(array);
        this.e = iterator;
    }

    public Void a() {
        UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException();
        throw unsupportedOperationException;
    }

    public boolean hasNext() {
        java.util.Iterator iterator = this.e;
        return iterator.hasNext();
    }

    public Object next() {
        java.util.Iterator iterator = this.e;
        return iterator.next();
    }

    public void remove() {
        this.a();
    }
}
