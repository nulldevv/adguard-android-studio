package s3;

/** ProcessFileSystemAdapterAndroidImpl.kt */
public final class e extends s3.f {
    public e(o3.a adapter) {
        super(adapter);
        kotlin.jvm.internal.p.f((Object) adapter, "adapter");
    }

    public o3.c a() {
        o3.c item = this.e();
        if (item != null) {
            return item.b("log");
        }
        o3.c item2 = this.b();
        return item2.b("log");
    }

    public o3.c b() {
        o3.a item = this.u();
        return item.b();
    }

    public java.util.List c(o3.c directory) {
        kotlin.jvm.internal.p.f((Object) directory, "directory");
        o3.a item = this.u();
        return item.c(directory);
    }

    public java.io.InputStream d(android.net.Uri uri) {
        kotlin.jvm.internal.p.f((Object) uri, "uri");
        o3.a item = this.u();
        return item.d(uri);
    }

    public o3.c e() {
        o3.a item = this.u();
        return item.e();
    }

    public String f(android.net.Uri uri) {
        kotlin.jvm.internal.p.f((Object) uri, "uri");
        o3.a item = this.u();
        return item.f(uri);
    }

    public java.io.InputStream h(o3.c url) {
        kotlin.jvm.internal.p.f((Object) url, "url");
        o3.a item = this.u();
        return item.h(url);
    }

    public long k(o3.c url) {
        kotlin.jvm.internal.p.f((Object) url, "url");
        o3.a item = this.u();
        return item.k(url);
    }

    public java.io.OutputStream s(android.net.Uri uri) {
        kotlin.jvm.internal.p.f((Object) uri, "uri");
        o3.a item = this.u();
        return item.s(uri);
    }

    public boolean t(o3.c url) {
        kotlin.jvm.internal.p.f((Object) url, "url");
        o3.a item = this.u();
        return item.t(url);
    }
}
