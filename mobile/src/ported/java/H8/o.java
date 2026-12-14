package H8;

/** ArrayMap.kt */
public final class o extends H8.c {
    public final Object e;
    public final int i;

    public o(Object value, int value2) {
        super((kotlin.jvm.internal.h) null);
        kotlin.jvm.internal.p.g(value, "value");
        this.e = value;
        this.i = value2;
    }

    public int a() {
        return 1;
    }

    public void b(int value, Object value2) {
        kotlin.jvm.internal.p.g(value2, "value");
        IllegalStateException illegalStateException = new IllegalStateException();
        throw illegalStateException;
    }

    public final int c() {
        return this.i;
    }

    public final Object d() {
        return this.e;
    }

    public Object get(int value) {
        int value2 = this.i;
        if (value != value2) {
            return null;
        }
        Object object = this.e;
        return object;
    }

    public java.util.Iterator iterator() {
        H8.o$a item = new H8.o$a(this);
        return item;
    }
}
