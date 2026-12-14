package P;

/** TempFileSystemAdapter.kt */
public final class c implements l4.c {
    public final l4.c a;
    public final l4.e b;

    public c(l4.c fsAdapter, l4.e virtualRootDir) {
        kotlin.jvm.internal.p.g((Object) fsAdapter, "fsAdapter");
        kotlin.jvm.internal.p.g((Object) virtualRootDir, "virtualRootDir");
        this.a = fsAdapter;
        this.b = virtualRootDir;
        fsAdapter.f(virtualRootDir);
    }

    public l4.e b() {
        l4.e item = this.b;
        return item.b("cache");
    }

    public java.io.InputStream c(android.net.Uri uri) {
        kotlin.jvm.internal.p.g((Object) uri, "uri");
        l4.c item = this.a;
        return item.c(uri);
    }

    public l4.e d() {
        l4.e item = this.b;
        return item.b("external_cache");
    }

    public String e(android.net.Uri uri) {
        kotlin.jvm.internal.p.g((Object) uri, "uri");
        l4.c item = this.a;
        return item.e(uri);
    }

    public l4.e f(l4.e url) {
        kotlin.jvm.internal.p.g((Object) url, "url");
        l4.c item = this.a;
        return item.f(url);
    }

    public l4.e g(l4.e url) {
        kotlin.jvm.internal.p.g((Object) url, "url");
        l4.c item = this.a;
        return item.g(url);
    }

    public boolean h(l4.e url, byte[] content) {
        kotlin.jvm.internal.p.g((Object) url, "url");
        kotlin.jvm.internal.p.g((Object) content, "content");
        l4.c item = this.a;
        return item.h(url, content);
    }

    public boolean i(l4.e url) {
        kotlin.jvm.internal.p.g((Object) url, "url");
        l4.c item = this.a;
        return item.i(url);
    }

    public boolean j(l4.e url, String content) {
        kotlin.jvm.internal.p.g((Object) url, "url");
        kotlin.jvm.internal.p.g((Object) content, "content");
        l4.c item = this.a;
        return item.j(url, content);
    }

    public l4.e k(String absolutePath) {
        kotlin.jvm.internal.p.g((Object) absolutePath, "absolutePath");
        l4.c item = this.a;
        return item.k(absolutePath);
    }

    public boolean l(android.net.Uri uri) {
        kotlin.jvm.internal.p.g((Object) uri, "uri");
        l4.c item = this.a;
        return item.l(uri);
    }

    public boolean m(l4.e url) {
        kotlin.jvm.internal.p.g((Object) url, "url");
        l4.c item = this.a;
        return item.m(url);
    }

    public java.io.InputStream n(l4.e url) {
        kotlin.jvm.internal.p.g((Object) url, "url");
        l4.c item = this.a;
        return item.n(url);
    }

    public boolean o(l4.e url) {
        kotlin.jvm.internal.p.g((Object) url, "url");
        l4.c item = this.a;
        return item.o(url);
    }

    public String p(l4.e url) {
        kotlin.jvm.internal.p.g((Object) url, "url");
        l4.c item = this.a;
        return item.p(url);
    }

    public long q(l4.e url) {
        kotlin.jvm.internal.p.g((Object) url, "url");
        l4.c item = this.a;
        return item.q(url);
    }

    public java.util.List r(l4.e directory) {
        kotlin.jvm.internal.p.g((Object) directory, "directory");
        l4.c item = this.a;
        return item.r(directory);
    }

    public l4.e s() {
        return this.b;
    }

    public java.util.List t(l4.e url) {
        kotlin.jvm.internal.p.g((Object) url, "url");
        l4.c item = this.a;
        return item.t(url);
    }

    public java.io.OutputStream u(android.net.Uri uri) {
        kotlin.jvm.internal.p.g((Object) uri, "uri");
        l4.c item = this.a;
        return item.u(uri);
    }

    public l4.a v(String path) {
        kotlin.jvm.internal.p.g((Object) path, "path");
        l4.c item = this.a;
        return item.v(path);
    }
}
