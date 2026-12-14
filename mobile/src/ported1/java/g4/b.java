package g4;

/** UserFileSystemAdapterBootstrapDecoratorAndroidImpl.kt */
public final class b extends g4.c {
    public b(q4.a adapter, f4.a bootstrapper, m3.N threading) {
        super(adapter, bootstrapper, threading);
        kotlin.jvm.internal.p.g((Object) adapter, "adapter");
        kotlin.jvm.internal.p.g((Object) bootstrapper, "bootstrapper");
        kotlin.jvm.internal.p.g((Object) threading, "threading");
    }

    public l4.e b() {
        g4.b$a item = new g4.b$a(this);
        Object object = this.y((t7.a) item);
        return (l4.e) object;
    }

    public java.io.InputStream c(android.net.Uri uri) {
        kotlin.jvm.internal.p.g((Object) uri, "uri");
        g4.b$f item = new g4.b$f(this, uri);
        Object object = this.y((t7.a) item);
        return (java.io.InputStream) object;
    }

    public l4.e d() {
        g4.b$b item = new g4.b$b(this);
        Object object = this.y((t7.a) item);
        return (l4.e) object;
    }

    public String e(android.net.Uri uri) {
        kotlin.jvm.internal.p.g((Object) uri, "uri");
        g4.b$d item = new g4.b$d(this, uri);
        Object object = this.y((t7.a) item);
        return (String) object;
    }

    public boolean i(l4.e url) {
        kotlin.jvm.internal.p.g((Object) url, "url");
        g4.b$i item = new g4.b$i(this, url);
        Object object = this.y((t7.a) item);
        Boolean item2 = (Boolean) object;
        return item2.booleanValue();
    }

    public boolean l(android.net.Uri uri) {
        kotlin.jvm.internal.p.g((Object) uri, "uri");
        g4.b$k item = new g4.b$k(this, uri);
        Object object = this.y((t7.a) item);
        Boolean item2 = (Boolean) object;
        return item2.booleanValue();
    }

    public java.io.InputStream n(l4.e url) {
        kotlin.jvm.internal.p.g((Object) url, "url");
        g4.b$g item = new g4.b$g(this, url);
        Object object = this.y((t7.a) item);
        return (java.io.InputStream) object;
    }

    public long q(l4.e url) {
        kotlin.jvm.internal.p.g((Object) url, "url");
        g4.b$e item = new g4.b$e(this, url);
        Object object = this.y((t7.a) item);
        Number number = (Number) object;
        return number.longValue();
    }

    public java.util.List r(l4.e directory) {
        kotlin.jvm.internal.p.g((Object) directory, "directory");
        g4.b$j item = new g4.b$j(this, directory);
        Object object = this.y((t7.a) item);
        return (java.util.List) object;
    }

    public java.io.OutputStream u(android.net.Uri uri) {
        kotlin.jvm.internal.p.g((Object) uri, "uri");
        g4.b$h item = new g4.b$h(this, uri);
        Object object = this.y((t7.a) item);
        return (java.io.OutputStream) object;
    }

    public l4.a v(String path) {
        kotlin.jvm.internal.p.g((Object) path, "path");
        g4.b$c item = new g4.b$c(this, path);
        Object object = this.y((t7.a) item);
        return (l4.a) object;
    }
}
