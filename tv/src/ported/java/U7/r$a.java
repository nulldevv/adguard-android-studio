package U7;

/** Sequences.kt */
public final class r$a implements java.util.Iterator, C6.a {
    public final java.util.Iterator e;
    public final U7.r i;

    public r$a(U7.r item) {
        this.i = item;
        U7.h item2 = U7.r.b(item);
        java.util.Iterator iterator = item2.iterator();
        this.e = iterator;
    }

    public boolean hasNext() {
        java.util.Iterator iterator = this.e;
        return iterator.hasNext();
    }

    public Object next() {
        U7.r item = this.i;
        kotlin.jvm.functions.Function1 function1 = U7.r.c(item);
        java.util.Iterator iterator = this.e;
        Object object = iterator.next();
        return function1.invoke(object);
    }

    public void remove() {
        UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Operation is not supported for read-only collection");
        throw unsupportedOperationException;
    }
}
