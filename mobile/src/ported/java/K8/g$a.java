package K8;

/** SmartSet.kt */
public final class g$a implements java.util.Iterator, u7.a {
    public final java.util.Iterator e;

    public g$a(Object[] array) {
        kotlin.jvm.internal.p.g((Object) array, "array");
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
