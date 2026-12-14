package j3;

/** UserFileSystemAdapterBootstrapDecoratorAndroidImpl.kt */
public final class b extends j3.c {
    public b(t3.a adapter, i3.a bootstrapper, p2.M threading) {
        super(adapter, bootstrapper, threading);
        kotlin.jvm.internal.p.f((Object) adapter, "adapter");
        kotlin.jvm.internal.p.f((Object) bootstrapper, "bootstrapper");
        kotlin.jvm.internal.p.f((Object) threading, "threading");
    }

    public o3.c b() {
        j3.b$a item = new j3.b$a(this);
        Object object = this.w((B6.a) item);
        return (o3.c) object;
    }

    public java.util.List c(o3.c directory) {
        kotlin.jvm.internal.p.f((Object) directory, "directory");
        j3.b$i item = new j3.b$i(this, directory);
        Object object = this.w((B6.a) item);
        return (java.util.List) object;
    }

    public java.io.InputStream d(android.net.Uri uri) {
        kotlin.jvm.internal.p.f((Object) uri, "uri");
        j3.b$e item = new j3.b$e(this, uri);
        Object object = this.w((B6.a) item);
        return (java.io.InputStream) object;
    }

    public o3.c e() {
        j3.b$b item = new j3.b$b(this);
        Object object = this.w((B6.a) item);
        return (o3.c) object;
    }

    public String f(android.net.Uri uri) {
        kotlin.jvm.internal.p.f((Object) uri, "uri");
        j3.b$c item = new j3.b$c(this, uri);
        Object object = this.w((B6.a) item);
        return (String) object;
    }

    public java.io.InputStream h(o3.c url) {
        kotlin.jvm.internal.p.f((Object) url, "url");
        j3.b$f item = new j3.b$f(this, url);
        Object object = this.w((B6.a) item);
        return (java.io.InputStream) object;
    }

    public long k(o3.c url) {
        kotlin.jvm.internal.p.f((Object) url, "url");
        j3.b$d item = new j3.b$d(this, url);
        Object object = this.w((B6.a) item);
        Number number = (Number) object;
        return number.longValue();
    }

    public java.io.OutputStream s(android.net.Uri uri) {
        kotlin.jvm.internal.p.f((Object) uri, "uri");
        j3.b$g item = new j3.b$g(this, uri);
        Object object = this.w((B6.a) item);
        return (java.io.OutputStream) object;
    }

    public boolean t(o3.c url) {
        kotlin.jvm.internal.p.f((Object) url, "url");
        j3.b$h item = new j3.b$h(this, url);
        Object object = this.w((B6.a) item);
        Boolean item2 = (Boolean) object;
        return item2.booleanValue();
    }
}
