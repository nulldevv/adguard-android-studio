package f7;

/** ReversedViews.kt */
public final class T$a implements java.util.ListIterator, u7.a {
    public final java.util.ListIterator e;
    public final f7.T i;

    public T$a(f7.T item, int value) {
        this.i = item;
        java.util.List list = f7.T.b(item);
        int value2 = f7.y.R((java.util.List) item, value);
        java.util.ListIterator listIterator = list.listIterator(value2);
        this.e = listIterator;
    }

    public void add(Object object) {
        UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Operation is not supported for read-only collection");
        throw unsupportedOperationException;
    }

    public boolean hasNext() {
        java.util.ListIterator listIterator = this.e;
        return listIterator.hasPrevious();
    }

    public boolean hasPrevious() {
        java.util.ListIterator listIterator = this.e;
        return listIterator.hasNext();
    }

    public Object next() {
        java.util.ListIterator listIterator = this.e;
        return listIterator.previous();
    }

    public int nextIndex() {
        f7.T item = this.i;
        java.util.ListIterator listIterator = this.e;
        int value = listIterator.previousIndex();
        return f7.y.Q((java.util.List) item, value);
    }

    public Object previous() {
        java.util.ListIterator listIterator = this.e;
        return listIterator.next();
    }

    public int previousIndex() {
        f7.T item = this.i;
        java.util.ListIterator listIterator = this.e;
        int value = listIterator.nextIndex();
        return f7.y.Q((java.util.List) item, value);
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
