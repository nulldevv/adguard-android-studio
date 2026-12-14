package C8;

/** ErrorModuleDescriptor.kt */
public final class d implements J7.H {
    public static final C8.d e;
    public static final i8.f i;
    public static final java.util.List j;
    public static final java.util.List k;
    public static final java.util.Set l;
    public static final e7.g m;

    static {
        C8.d item = new C8.d();
        e = item;
        C8.b item2 = C8.b.ERROR_MODULE;
        String text = item2.getDebugText();
        i8.f item3 = i8.f.m(text);
        kotlin.jvm.internal.p.f((Object) item3, "special(...)");
        i = item3;
        java.util.List list = f7.q.m();
        j = list;
        java.util.List list2 = f7.q.m();
        k = list2;
        java.util.Set set = f7.V.d();
        l = set;
        C8.d$a item4 = C8.d$a.e;
        e7.g item5 = e7.h.b((t7.a) item4);
        m = item5;
    }

    public d() {}

    public Object A(J7.G capability) {
        kotlin.jvm.internal.p.g((Object) capability, "capability");
        return null;
    }

    public i8.f G() {
        return C8.d.i;
    }

    public J7.m a() {
        return this;
    }

    public J7.m b() {
        return null;
    }

    public K7.g getAnnotations() {
        K7.g$a item = K7.g.a;
        return item.b();
    }

    public i8.f getName() {
        return this.G();
    }

    public java.util.Collection l(i8.c fqName, kotlin.jvm.functions.Function1 nameFilter) {
        kotlin.jvm.internal.p.g((Object) fqName, "fqName");
        kotlin.jvm.internal.p.g((Object) nameFilter, "nameFilter");
        java.util.List list = f7.q.m();
        return list;
    }

    public java.util.List l0() {
        return C8.d.k;
    }

    public J7.Q n0(i8.c fqName) {
        kotlin.jvm.internal.p.g((Object) fqName, "fqName");
        IllegalStateException illegalStateException = new IllegalStateException("Should not be called!");
        throw illegalStateException;
    }

    public G7.h o() {
        e7.g item = C8.d.m;
        Object object = item.getValue();
        return (G7.h) object;
    }

    public Object p0(J7.o visitor, Object object) {
        kotlin.jvm.internal.p.g((Object) visitor, "visitor");
        return null;
    }

    public boolean z0(J7.H targetModule) {
        kotlin.jvm.internal.p.g((Object) targetModule, "targetModule");
        return false;
    }
}
