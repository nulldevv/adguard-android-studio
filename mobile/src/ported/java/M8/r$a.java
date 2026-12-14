package M8;

/** Sequences.kt */
public final class r$a implements java.util.Iterator, u7.a {
    public int e;
    public final java.util.Iterator i;

    public r$a(M8.r item) {
        int value = M8.r.c(item);
        this.e = value;
        M8.h item2 = M8.r.d(item);
        java.util.Iterator iterator = item2.iterator();
        this.i = iterator;
    }

    public boolean hasNext() {
        int value = this.e;
        if (value <= 0) {
            return false;
        }
        java.util.Iterator iterator = this.i;
        boolean flag = iterator.hasNext();
        if (!flag) {
            return false;
        }
        return true;
    }

    public Object next() {
        int value = this.e;
        if (value == 0) {
            java.util.NoSuchElementException noSuchElementException = new java.util.NoSuchElementException();
            throw noSuchElementException;
        }
        int value2 = (value + -1);
        this.e = value2;
        java.util.Iterator iterator = this.i;
        return iterator.next();
    }

    public void remove() {
        UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Operation is not supported for read-only collection");
        throw unsupportedOperationException;
    }
}
