package U7;

/** Sequences.kt */
public final class g$a implements java.util.Iterator, C6.a {
    public Object e;
    public int i;
    public final U7.g j;

    public g$a(U7.g item) {
        this.j = item;
        this.i = -2;
    }

    private final void a() {
        int value = this.i;
        if (value != -2) {
            U7.g item = this.j;
            kotlin.jvm.functions.Function1 function1 = U7.g.c(item);
            Object object = this.e;
            kotlin.jvm.internal.p.c(object);
            Object object2 = function1.invoke(object);
            this.e = object2;
            if (object2 != null) {
                this.i = 1;
                return;
            }
            this.i = 0;
            return;
        }
        U7.g item2 = this.j;
        B6.a item3 = U7.g.b(item2);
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
            kotlin.jvm.internal.p.d(object, "null cannot be cast to non-null type T of kotlin.sequences.GeneratorSequence");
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
        kotlin.jvm.internal.p.d(object2, "null cannot be cast to non-null type T of kotlin.sequences.GeneratorSequence");
        this.i = -1;
        return object2;
    }

    public void remove() {
        UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Operation is not supported for read-only collection");
        throw unsupportedOperationException;
    }
}
