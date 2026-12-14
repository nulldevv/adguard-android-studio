package f7;

/** Iterators.kt */
public final class H implements java.util.Iterator, u7.a {
    public final java.util.Iterator e;
    public int i;

    public H(java.util.Iterator iterator) {
        kotlin.jvm.internal.p.g((Object) iterator, "iterator");
        this.e = iterator;
    }

    public final f7.F a() {
        int value = this.i;
        int value2 = (value + 1);
        this.i = value2;
        if (value >= 0) {
            java.util.Iterator iterator = this.e;
            Object object = iterator.next();
            return new f7.F(value, object);
        }
        f7.q.w();
        java.util.Iterator iterator2 = this.e;
        Object object2 = iterator2.next();
        return new f7.F(value, object2);
    }

    public final boolean hasNext() {
        java.util.Iterator iterator = this.e;
        return iterator.hasNext();
    }

    public Object next() {
        f7.F item = this.a();
        return item;
    }

    public void remove() {
        UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Operation is not supported for read-only collection");
        throw unsupportedOperationException;
    }
}
