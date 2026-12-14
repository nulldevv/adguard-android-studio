package s3;

/** ProcessFileSystemAdapterCommonImpl.kt */
public abstract class f implements s3.d {
    public final o3.a a;

    public f(o3.a adapter) {
        kotlin.jvm.internal.p.f((Object) adapter, "adapter");
        this.a = adapter;
    }

    public String g(o3.c url) {
        kotlin.jvm.internal.p.f((Object) url, "url");
        o3.a item = this.a;
        return item.g(url);
    }

    public o3.c i(o3.c url) {
        kotlin.jvm.internal.p.f((Object) url, "url");
        o3.a item = this.a;
        return item.i(url);
    }

    public o3.c j(String absolutePath) {
        kotlin.jvm.internal.p.f((Object) absolutePath, "absolutePath");
        o3.a item = this.a;
        return item.j(absolutePath);
    }

    public boolean l(o3.c url, String content) {
        kotlin.jvm.internal.p.f((Object) url, "url");
        kotlin.jvm.internal.p.f((Object) content, "content");
        o3.a item = this.a;
        return item.l(url, content);
    }

    public boolean m(o3.c url) {
        kotlin.jvm.internal.p.f((Object) url, "url");
        o3.a item = this.a;
        return item.m(url);
    }

    public o3.c n(o3.c url) {
        kotlin.jvm.internal.p.f((Object) url, "url");
        o3.a item = this.a;
        return item.n(url);
    }

    public boolean o(o3.c url, byte[] content) {
        kotlin.jvm.internal.p.f((Object) url, "url");
        kotlin.jvm.internal.p.f((Object) content, "content");
        o3.a item = this.a;
        return item.o(url, content);
    }

    public java.util.List p(o3.c url) {
        kotlin.jvm.internal.p.f((Object) url, "url");
        o3.a item = this.a;
        return item.p(url);
    }

    public o3.c q() {
        o3.a item = this.a;
        return item.q();
    }

    public boolean r(o3.c url) {
        kotlin.jvm.internal.p.f((Object) url, "url");
        o3.a item = this.a;
        return item.r(url);
    }

    public final o3.a u() {
        return this.a;
    }
}
