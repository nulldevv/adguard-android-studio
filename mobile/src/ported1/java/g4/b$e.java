package g4;

/** UserFileSystemAdapterBootstrapDecoratorAndroidImpl.kt */
public final class b$e extends kotlin.jvm.internal.r implements t7.a {
    public final g4.b e;
    public final l4.e i;

    public b$e(g4.b item, l4.e item2) {
        super(0);
        this.e = item;
        this.i = item2;
    }

    public final Long a() {
        g4.b item = this.e;
        q4.a item2 = ((g4.c) item).z();
        l4.e item3 = this.i;
        long value = ((l4.c) item2).q(item3);
        return Long.valueOf(value);
    }

    public Object invoke() {
        Long item = this.a();
        return item;
    }
}
