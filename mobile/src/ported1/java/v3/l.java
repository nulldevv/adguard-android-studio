package v3;

/** DIScope.kt */
public final class l {
    public final String a;
    public final java.util.HashMap b;
    public java.util.HashMap c;
    public java.util.HashMap d;

    public l(String name, java.util.HashMap dependencyProviders) {
        kotlin.jvm.internal.p.g((Object) name, "name");
        kotlin.jvm.internal.p.g((Object) dependencyProviders, "dependencyProviders");
        this.a = name;
        this.b = dependencyProviders;
        java.util.HashMap hashMap = new java.util.HashMap();
        this.c = hashMap;
        java.util.HashMap hashMap2 = new java.util.HashMap();
        this.d = hashMap2;
    }

    public static final java.util.HashMap a(v3.l item) {
        return item.d;
    }

    public static final java.util.HashMap b(v3.l item) {
        return item.b;
    }

    public static final java.util.HashMap c(v3.l item) {
        return item.c;
    }

    public final Object d(Object type) {
        kotlin.jvm.internal.p.g(type, "type");
        v3.d item = v3.d.a;
        v3.h item2 = item.d();
        v3.l$a item3 = new v3.l$a(type, this);
        return v3.j.a(item2, (Object) this, (t7.a) item3);
    }

    public final Object e(Object type) {
        kotlin.jvm.internal.p.g(type, "type");
        v3.d item = v3.d.a;
        v3.h item2 = item.d();
        v3.l$b item3 = new v3.l$b(type, this);
        return v3.j.a(item2, (Object) this, (t7.a) item3);
    }

    public final String f() {
        return this.a;
    }

    public final Object g(Object type) {
        kotlin.jvm.internal.p.g(type, "type");
        v3.d item = v3.d.a;
        v3.h item2 = item.d();
        v3.l$c item3 = new v3.l$c(type, this);
        return v3.j.a(item2, (Object) this, (t7.a) item3);
    }

    public final void h(java.util.HashMap providers, boolean flag) {
        kotlin.jvm.internal.p.g((Object) providers, "providers");
        v3.d item = v3.d.a;
        v3.h item2 = item.d();
        v3.l$d item3 = new v3.l$d(flag, this, providers);
        v3.j.a(item2, (Object) this, (t7.a) item3);
    }
}
