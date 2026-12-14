package j3;

/** UserFileSystemAdapterBootstrapDecoratorAndroidImpl.kt */
public final class b$g extends kotlin.jvm.internal.r implements B6.a {
    public final j3.b e;
    public final android.net.Uri i;

    public b$g(j3.b item, android.net.Uri uri) {
        super(0);
        this.e = item;
        this.i = uri;
    }

    public final java.io.OutputStream a() {
        j3.b item = this.e;
        t3.a item2 = ((j3.c) item).x();
        android.net.Uri uri = this.i;
        return ((o3.a) item2).s(uri);
    }

    public Object invoke() {
        java.io.OutputStream outputStream = this.a();
        return outputStream;
    }
}
