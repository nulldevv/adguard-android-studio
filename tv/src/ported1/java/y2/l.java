package y2;

/** DIScope.kt */
public final class l {
    public final String a;
    public final java.util.HashMap b;
    public java.util.HashMap c;
    public java.util.HashMap d;

    public l(String name, java.util.HashMap dependencyProviders) {
        kotlin.jvm.internal.p.f((Object) name, "name");
        kotlin.jvm.internal.p.f((Object) dependencyProviders, "dependencyProviders");
        this.a = name;
        this.b = dependencyProviders;
        java.util.HashMap hashMap = new java.util.HashMap();
        this.c = hashMap;
        java.util.HashMap hashMap2 = new java.util.HashMap();
        this.d = hashMap2;
    }

    public static final java.util.HashMap a(y2.l item) {
        return item.d;
    }

    public static final java.util.HashMap b(y2.l item) {
        return item.b;
    }

    public static final java.util.HashMap c(y2.l item) {
        return item.c;
    }

    public final Object d(Object type) {
        kotlin.jvm.internal.p.f(type, "type");
        y2.d item = y2.d.a;
        y2.h item2 = item.d();
        y2.l$a item3 = new y2.l$a(type, this);
        return y2.j.a(item2, (Object) this, (B6.a) item3);
    }

    public final Object e(Object type) {
        kotlin.jvm.internal.p.f(type, "type");
        y2.d item = y2.d.a;
        y2.h item2 = item.d();
        y2.l$b item3 = new y2.l$b(type, this);
        return y2.j.a(item2, (Object) this, (B6.a) item3);
    }

    public final String f() {
        return this.a;
    }

    public final Object g(Object type) {
        kotlin.jvm.internal.p.f(type, "type");
        y2.d item = y2.d.a;
        y2.h item2 = item.d();
        y2.l$c item3 = new y2.l$c(type, this);
        return y2.j.a(item2, (Object) this, (B6.a) item3);
    }

    public final void h(java.util.HashMap providers, boolean flag) {
        kotlin.jvm.internal.p.f((Object) providers, "providers");
        y2.d item = y2.d.a;
        y2.h item2 = item.d();
        y2.l$d item3 = new y2.l$d(flag, this, providers);
        y2.j.a(item2, (Object) this, (B6.a) item3);
    }
}
