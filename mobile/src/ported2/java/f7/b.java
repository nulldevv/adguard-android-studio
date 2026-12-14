package f7;

/** AbstractIterator.kt */
public abstract class b implements java.util.Iterator, u7.a {
    public f7.a0 e;
    public Object i;

    public b() {
        f7.a0 item = f7.a0.NotReady;
        this.e = item;
    }

    public abstract void a();

    public final void b() {
        f7.a0 item = f7.a0.Done;
        this.e = item;
    }

    public final void c(Object object) {
        this.i = object;
        f7.a0 item = f7.a0.Ready;
        this.e = item;
    }

    public final boolean d() {
        f7.a0 item = f7.a0.Failed;
        this.e = item;
        this.a();
        f7.a0 item2 = this.e;
        f7.a0 item3 = f7.a0.Ready;
        if (item2 != item3) {
            return false;
        }
        return true;
    }

    public boolean hasNext() {
        f7.a0 item = this.e;
        f7.a0 item2 = f7.a0.Failed;
        if (item == item2) {
            String text = "Failed requirement.".toString();
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException(text);
            throw illegalArgumentException;
        }
        int[] array = f7.b$a.a;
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
        f7.a0 item = f7.a0.NotReady;
        this.e = item;
        return this.i;
    }

    public void remove() {
        UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Operation is not supported for read-only collection");
        throw unsupportedOperationException;
    }
}
