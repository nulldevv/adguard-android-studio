package g4;

/** UserFileSystemAdapterBootstrapDecoratorAndroidImpl.kt */
public final class b$g extends kotlin.jvm.internal.r implements t7.a {
    public final g4.b e;
    public final l4.e i;

    public b$g(g4.b item, l4.e item2) {
        super(0);
        this.e = item;
        this.i = item2;
    }

    public final java.io.InputStream a() {
        g4.b item = this.e;
        q4.a item2 = ((g4.c) item).z();
        l4.e item3 = this.i;
        return ((l4.c) item2).n(item3);
    }

    public Object invoke() {
        java.io.InputStream inputStream = this.a();
        return inputStream;
    }
}
