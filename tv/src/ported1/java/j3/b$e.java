package j3;

/** UserFileSystemAdapterBootstrapDecoratorAndroidImpl.kt */
public final class b$e extends kotlin.jvm.internal.r implements B6.a {
    public final j3.b e;
    public final android.net.Uri i;

    public b$e(j3.b item, android.net.Uri uri) {
        super(0);
        this.e = item;
        this.i = uri;
    }

    public final java.io.InputStream a() {
        j3.b item = this.e;
        t3.a item2 = ((j3.c) item).x();
        android.net.Uri uri = this.i;
        return ((o3.a) item2).d(uri);
    }

    public Object invoke() {
        java.io.InputStream inputStream = this.a();
        return inputStream;
    }
}
