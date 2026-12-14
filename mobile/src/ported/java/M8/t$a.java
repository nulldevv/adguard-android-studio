package M8;

/** Sequences.kt */
public final class t$a implements java.util.Iterator, u7.a {
    public final java.util.Iterator e;
    public final M8.t i;

    public t$a(M8.t item) {
        this.i = item;
        M8.h item2 = M8.t.c(item);
        java.util.Iterator iterator = item2.iterator();
        this.e = iterator;
    }

    public boolean hasNext() {
        java.util.Iterator iterator = this.e;
        return iterator.hasNext();
    }

    public Object next() {
        M8.t item = this.i;
        kotlin.jvm.functions.Function1 function1 = M8.t.d(item);
        java.util.Iterator iterator = this.e;
        Object object = iterator.next();
        return function1.invoke(object);
    }

    public void remove() {
        UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Operation is not supported for read-only collection");
        throw unsupportedOperationException;
    }
}
