package P7;

/** ArrayMap.kt */
public final class i extends P7.c {
    public static final P7.i e;

    static {
        P7.i item = new P7.i();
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
        kotlin.jvm.internal.p.f((Object) value2, "value");
        IllegalStateException illegalStateException = new IllegalStateException();
        throw illegalStateException;
    }

    public Object get(int value) {
        Void item = this.c(value);
        return item;
    }

    public java.util.Iterator iterator() {
        P7.i$a item = new P7.i$a();
        return item;
    }
}
