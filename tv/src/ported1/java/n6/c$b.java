package n6;

/** AbstractList.kt */
public class c$b implements java.util.Iterator, C6.a {
    public int e;
    public final n6.c i;

    public c$b(n6.c item) {
        this.i = item;
    }

    public final int a() {
        return this.e;
    }

    public final void b(int value) {
        this.e = value;
    }

    public boolean hasNext() {
        int value = this.e;
        n6.c item = this.i;
        int value2 = ((n6.a) item).size();
        if (value >= value2) {
            return false;
        }
        return true;
    }

    public Object next() {
        boolean flag = this.hasNext();
        if (!flag) {
            java.util.NoSuchElementException noSuchElementException = new java.util.NoSuchElementException();
            throw noSuchElementException;
        }
        n6.c item = this.i;
        int value = this.e;
        int value2 = (value + 1);
        this.e = value2;
        return item.get(value);
    }

    public void remove() {
        UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Operation is not supported for read-only collection");
        throw unsupportedOperationException;
    }
}
