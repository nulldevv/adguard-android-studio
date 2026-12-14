package H8;

/** ArrayMap.kt */
public final class i extends H8.c {
    public static final H8.i e;

    static {
        H8.i item = new H8.i();
        e = item;
    }

    public i() {
        super((kotlin.jvm.internal.h) null);
    }

    public int a() {
        return 0;
    }

    public void b(int value, Object object) {
        Void item = (Void) object;
        this.d(value, item);
    }

    public Void c(int value) {
        return null;
    }

    public void d(int value, Void value2) {
        kotlin.jvm.internal.p.g((Object) value2, "value");
        IllegalStateException illegalStateException = new IllegalStateException();
        throw illegalStateException;
    }

    public Object get(int value) {
        Void item = this.c(value);
        return item;
    }

    public java.util.Iterator iterator() {
        H8.i$a item = new H8.i$a();
        return item;
    }
}
