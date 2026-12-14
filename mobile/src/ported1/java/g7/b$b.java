package g7;

/** ListBuilder.kt */
public final class b$b implements java.util.ListIterator, u7.a {
    public final g7.b e;
    public int i;
    public int j;
    public int k;

    public b$b(g7.b list, int value) {
        kotlin.jvm.internal.p.g((Object) list, "list");
        this.e = list;
        this.i = value;
        this.j = -1;
        int value2 = g7.b.e(list);
        this.k = value2;
    }

    public final void a() {
        g7.b item = this.e;
        int value = g7.b.e(item);
        int value2 = this.k;
        if (value != value2) {
            java.util.ConcurrentModificationException concurrentModificationException = new java.util.ConcurrentModificationException();
            throw concurrentModificationException;
        }
    }

    public void add(Object object) {
        this.a();
        g7.b item = this.e;
        int value = this.i;
        int value2 = (value + 1);
        this.i = value2;
        item.add(value, object);
        this.j = -1;
        g7.b item2 = this.e;
        int value3 = g7.b.e(item2);
        this.k = value3;
    }

    public boolean hasNext() {
        int value = this.i;
        g7.b item = this.e;
        int value2 = g7.b.d(item);
        if (value >= value2) {
            return false;
        }
        return true;
    }

    public boolean hasPrevious() {
        int value = this.i;
        if (value <= 0) {
            return false;
        }
        return true;
    }

    public Object next() {
        this.a();
        int value = this.i;
        g7.b item = this.e;
        int value2 = g7.b.d(item);
        if (value >= value2) {
            java.util.NoSuchElementException noSuchElementException = new java.util.NoSuchElementException();
            throw noSuchElementException;
        }
        int value3 = this.i;
        int value4 = (value3 + 1);
        this.i = value4;
        this.j = value3;
        g7.b item2 = this.e;
        Object[] array = g7.b.c(item2);
        g7.b item3 = this.e;
        int value5 = g7.b.g(item3);
        int value6 = this.j;
        int value7 = (value5 + value6);
        return array[value7];
    }

    public int nextIndex() {
        return this.i;
    }

    public Object previous() {
        this.a();
        int value = this.i;
        if (value <= 0) {
            java.util.NoSuchElementException noSuchElementException = new java.util.NoSuchElementException();
            throw noSuchElementException;
        }
        int value2 = (value + -1);
        this.i = value2;
        this.j = value2;
        g7.b item = this.e;
        Object[] array = g7.b.c(item);
        g7.b item2 = this.e;
        int value3 = g7.b.g(item2);
        int value4 = this.j;
        int value5 = (value3 + value4);
        return array[value5];
    }

    public int previousIndex() {
        int value = this.i;
        return (value + -1);
    }

    public void remove() {
        this.a();
        int value = this.j;
        if (value == -1) {
            String text = "Call next() or previous() before removing element from the iterator.".toString();
            IllegalStateException illegalStateException = new IllegalStateException(text);
            throw illegalStateException;
        }
        g7.b item = this.e;
        ((f7.e) item).remove(value);
        int value2 = this.j;
        this.i = value2;
        this.j = -1;
        g7.b item2 = this.e;
        int value3 = g7.b.e(item2);
        this.k = value3;
    }

    public void set(Object object) {
        this.a();
        int value = this.j;
        if (value == -1) {
            String text = "Call next() or previous() before replacing element from the iterator.".toString();
            IllegalStateException illegalStateException = new IllegalStateException(text);
            throw illegalStateException;
        }
        g7.b item = this.e;
        item.set(value, object);
    }
}
