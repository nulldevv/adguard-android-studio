package g4;

/** UserFileSystemAdapterBootstrapDecoratorAndroidImpl.kt */
public final class b$k extends kotlin.jvm.internal.r implements t7.a {
    public final g4.b e;
    public final android.net.Uri i;

    public b$k(g4.b item, android.net.Uri uri) {
        super(0);
        this.e = item;
        this.i = uri;
    }

    public final Boolean invokeTyped() {
        g4.b item = this.e;
        q4.a item2 = ((g4.c) item).z();
        android.net.Uri uri = this.i;
        boolean flag = ((l4.c) item2).l(uri);
        return Boolean.valueOf(flag);
    }

    public Object invoke() {
        Boolean item = this.invokeTyped();
        return item;
    }
}
