package U7;

/** Sequences.kt */
public final class q$a implements java.util.Iterator, C6.a {
    public final java.util.Iterator e;
    public int i;
    public Object j;
    public final U7.q k;

    public q$a(U7.q item) {
        this.k = item;
        U7.h item2 = U7.q.c(item);
        java.util.Iterator iterator = item2.iterator();
        this.e = iterator;
        this.i = -1;
    }

    private final void a() {
        java.util.Iterator iterator = this.e;
        boolean flag = iterator.hasNext();
        if (!flag) {
            this.i = 0;
            return;
        }
        java.util.Iterator iterator2 = this.e;
        Object object = iterator2.next();
        U7.q item = this.k;
        kotlin.jvm.functions.Function1 function1 = U7.q.b(item);
        Object object2 = function1.invoke(object);
        Boolean item2 = (Boolean) object2;
        boolean flag2 = item2.booleanValue();
        if (!flag2) {
            this.i = 0;
            return;
        }
        this.i = 1;
        this.j = object;
    }

    public boolean hasNext() {
        int value = this.i;
        if (value != -1) {
            int value2 = this.i;
            if (value2 != 1) {
                return false;
            }
            return true;
        }
        this.a();
        int value3 = this.i;
        if (value3 != 1) {
            return false;
        }
        return true;
    }

    public Object next() {
        int value = this.i;
        if (value != -1) {
            int value2 = this.i;
            if (value2 == 0) {
                java.util.NoSuchElementException noSuchElementException = new java.util.NoSuchElementException();
                throw noSuchElementException;
            }
            Object object = this.j;
            this.j = null;
            this.i = -1;
            return object;
        }
        this.a();
        int value3 = this.i;
        if (value3 == 0) {
            java.util.NoSuchElementException noSuchElementException2 = new java.util.NoSuchElementException();
            throw noSuchElementException2;
        }
        Object object2 = this.j;
        this.j = null;
        this.i = -1;
        return object2;
    }

    public void remove() {
        UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Operation is not supported for read-only collection");
        throw unsupportedOperationException;
    }
}
