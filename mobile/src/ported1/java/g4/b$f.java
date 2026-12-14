package g4;

/** UserFileSystemAdapterBootstrapDecoratorAndroidImpl.kt */
public final class b$f extends kotlin.jvm.internal.r implements t7.a {
    public final g4.b e;
    public final android.net.Uri i;

    public b$f(g4.b item, android.net.Uri uri) {
        super(0);
        this.e = item;
        this.i = uri;
    }

    public final java.io.InputStream a() {
        g4.b item = this.e;
        q4.a item2 = ((g4.c) item).z();
        android.net.Uri uri = this.i;
        return ((l4.c) item2).c(uri);
    }

    public Object invoke() {
        java.io.InputStream inputStream = this.a();
        return inputStream;
    }
}
