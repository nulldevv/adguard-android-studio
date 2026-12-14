package n6;

/** AbstractIterator.kt */
public abstract class b implements java.util.Iterator, C6.a {
    public n6.a0 e;
    public Object i;

    public b() {
        n6.a0 item = n6.a0.NotReady;
        this.e = item;
    }

    public abstract void a();

    public final void b() {
        n6.a0 item = n6.a0.Done;
        this.e = item;
    }

    public final void c(Object object) {
        this.i = object;
        n6.a0 item = n6.a0.Ready;
        this.e = item;
    }

    public final boolean d() {
        n6.a0 item = n6.a0.Failed;
        this.e = item;
        this.a();
        n6.a0 item2 = this.e;
        n6.a0 item3 = n6.a0.Ready;
        if (item2 != item3) {
            return false;
        }
        return true;
    }

    public boolean hasNext() {
        n6.a0 item = this.e;
        n6.a0 item2 = n6.a0.Failed;
        if (item == item2) {
            String text = "Failed requirement.".toString();
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException(text);
            throw illegalArgumentException;
        }
        int[] array = n6.b$a.a;
        int value = ((Enum) item).ordinal();
        int value2 = array[value];
        if (value2 == 1) {
            return false;
        }
        if (value2 == 2) {
            return true;
        }
        boolean flag = this.d();
        return flag;
    }

    public Object next() {
        boolean flag = this.hasNext();
        if (!flag) {
            java.util.NoSuchElementException noSuchElementException = new java.util.NoSuchElementException();
            throw noSuchElementException;
        }
        n6.a0 item = n6.a0.NotReady;
        this.e = item;
        return this.i;
    }

    public void remove() {
        UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Operation is not supported for read-only collection");
        throw unsupportedOperationException;
    }
}
