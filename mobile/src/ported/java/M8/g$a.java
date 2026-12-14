package M8;

/** Sequences.kt */
public final class g$a implements java.util.Iterator, u7.a {
    public Object e;
    public int i;
    public final M8.g j;

    public g$a(M8.g item) {
        this.j = item;
        this.i = -2;
    }

    private final void a() {
        int value = this.i;
        if (value != -2) {
            M8.g item = this.j;
            kotlin.jvm.functions.Function1 function1 = M8.g.d(item);
            Object object = this.e;
            kotlin.jvm.internal.p.d(object);
            Object object2 = function1.invoke(object);
            this.e = object2;
            if (object2 != null) {
                this.i = 1;
                return;
            }
            this.i = 0;
            return;
        }
        M8.g item2 = this.j;
        t7.a item3 = M8.g.c(item2);
        Object object3 = item3.invoke();
        this.e = object3;
        if (object3 != null) {
            this.i = 1;
            return;
        }
        this.i = 0;
    }

    public boolean hasNext() {
        int value = this.i;
        if (value >= 0) {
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
        if (value >= 0) {
            int value2 = this.i;
            if (value2 == 0) {
                java.util.NoSuchElementException noSuchElementException = new java.util.NoSuchElementException();
                throw noSuchElementException;
            }
            Object object = this.e;
            kotlin.jvm.internal.p.e(object, "null cannot be cast to non-null type T of kotlin.sequences.GeneratorSequence");
            this.i = -1;
            return object;
        }
        this.a();
        int value3 = this.i;
        if (value3 == 0) {
            java.util.NoSuchElementException noSuchElementException2 = new java.util.NoSuchElementException();
            throw noSuchElementException2;
        }
        Object object2 = this.e;
        kotlin.jvm.internal.p.e(object2, "null cannot be cast to non-null type T of kotlin.sequences.GeneratorSequence");
        this.i = -1;
        return object2;
    }

    public void remove() {
        UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Operation is not supported for read-only collection");
        throw unsupportedOperationException;
    }
}
