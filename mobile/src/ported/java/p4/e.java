package p4;

/** ProcessFileSystemAdapterAndroidImpl.kt */
public final class e extends p4.f {
    public e(l4.c adapter) {
        super(adapter);
        kotlin.jvm.internal.p.g((Object) adapter, "adapter");
    }

    public l4.e a() {
        l4.e item = this.d();
        if (item != null) {
            return item.b("log");
        }
        l4.e item2 = this.b();
        return item2.b("log");
    }

    public l4.e b() {
        l4.c item = this.w();
        return item.b();
    }

    public java.io.InputStream c(android.net.Uri uri) {
        kotlin.jvm.internal.p.g((Object) uri, "uri");
        l4.c item = this.w();
        return item.c(uri);
    }

    public l4.e d() {
        l4.c item = this.w();
        return item.d();
    }

    public String e(android.net.Uri uri) {
        kotlin.jvm.internal.p.g((Object) uri, "uri");
        l4.c item = this.w();
        return item.e(uri);
    }

    public boolean i(l4.e url) {
        kotlin.jvm.internal.p.g((Object) url, "url");
        l4.c item = this.w();
        return item.i(url);
    }

    public boolean l(android.net.Uri uri) {
        kotlin.jvm.internal.p.g((Object) uri, "uri");
        l4.c item = this.w();
        return item.l(uri);
    }

    public java.io.InputStream n(l4.e url) {
        kotlin.jvm.internal.p.g((Object) url, "url");
        l4.c item = this.w();
        return item.n(url);
    }

    public long q(l4.e url) {
        kotlin.jvm.internal.p.g((Object) url, "url");
        l4.c item = this.w();
        return item.q(url);
    }

    public java.util.List r(l4.e directory) {
        kotlin.jvm.internal.p.g((Object) directory, "directory");
        l4.c item = this.w();
        return item.r(directory);
    }

    public java.io.OutputStream u(android.net.Uri uri) {
        kotlin.jvm.internal.p.g((Object) uri, "uri");
        l4.c item = this.w();
        return item.u(uri);
    }

    public l4.a v(String path) {
        kotlin.jvm.internal.p.g((Object) path, "path");
        l4.c item = this.w();
        return item.v(path);
    }
}
