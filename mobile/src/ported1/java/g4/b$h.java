package g4;

/** UserFileSystemAdapterBootstrapDecoratorAndroidImpl.kt */
public final class b$h extends kotlin.jvm.internal.r implements t7.a {
    public final g4.b e;
    public final android.net.Uri i;

    public b$h(g4.b item, android.net.Uri uri) {
        super(0);
        this.e = item;
        this.i = uri;
    }

    public final java.io.OutputStream a() {
        g4.b item = this.e;
        q4.a item2 = ((g4.c) item).z();
        android.net.Uri uri = this.i;
        return ((l4.c) item2).u(uri);
    }

    public Object invoke() {
        java.io.OutputStream outputStream = this.a();
        return outputStream;
    }
}
