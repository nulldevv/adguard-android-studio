package p4;

/** ProcessFileSystemAdapterCommonImpl.kt */
public abstract class f implements p4.d {
    public final l4.c a;

    public f(l4.c adapter) {
        kotlin.jvm.internal.p.g((Object) adapter, "adapter");
        this.a = adapter;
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

    public boolean m(l4.e url) {
        kotlin.jvm.internal.p.g((Object) url, "url");
        l4.c item = this.a;
        return item.m(url);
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

    public l4.e s() {
        l4.c item = this.a;
        return item.s();
    }

    public java.util.List t(l4.e url) {
        kotlin.jvm.internal.p.g((Object) url, "url");
        l4.c item = this.a;
        return item.t(url);
    }

    public final l4.c w() {
        return this.a;
    }
}
