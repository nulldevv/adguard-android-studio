package K7;

/** ErrorModuleDescriptor.kt */
public final class d implements R6.H {
    public static final K7.d e;
    public static final q7.f i;
    public static final java.util.List j;
    public static final java.util.List k;
    public static final java.util.Set l;
    public static final m6.g m;

    static {
        K7.d item = new K7.d();
        e = item;
        K7.b item2 = K7.b.ERROR_MODULE;
        String text = item2.getDebugText();
        q7.f item3 = q7.f.m(text);
        kotlin.jvm.internal.p.e((Object) item3, "special(...)");
        i = item3;
        java.util.List list = n6.q.m();
        j = list;
        java.util.List list2 = n6.q.m();
        k = list2;
        java.util.Set set = n6.V.d();
        l = set;
        K7.d$a item4 = K7.d$a.e;
        m6.g item5 = m6.h.a((B6.a) item4);
        m = item5;
    }

    public d() {}

    public q7.f E() {
        return K7.d.i;
    }

    public boolean K(R6.H targetModule) {
        kotlin.jvm.internal.p.f((Object) targetModule, "targetModule");
        return false;
    }

    public Object N(R6.o visitor, Object object) {
        kotlin.jvm.internal.p.f((Object) visitor, "visitor");
        return null;
    }

    public R6.m a() {
        return this;
    }

    public R6.m b() {
        return null;
    }

    public S6.g getAnnotations() {
        S6.g$a item = S6.g.b;
        return item.b();
    }

    public q7.f getName() {
        return this.E();
    }

    public O6.h n() {
        m6.g item = K7.d.m;
        Object object = item.getValue();
        return (O6.h) object;
    }

    public java.util.List p0() {
        return K7.d.k;
    }

    public java.util.Collection q(q7.c fqName, kotlin.jvm.functions.Function1 nameFilter) {
        kotlin.jvm.internal.p.f((Object) fqName, "fqName");
        kotlin.jvm.internal.p.f((Object) nameFilter, "nameFilter");
        java.util.List list = n6.q.m();
        return list;
    }

    public R6.Q r0(q7.c fqName) {
        kotlin.jvm.internal.p.f((Object) fqName, "fqName");
        IllegalStateException illegalStateException = new IllegalStateException("Should not be called!");
        throw illegalStateException;
    }

    public Object w(R6.G capability) {
        kotlin.jvm.internal.p.f((Object) capability, "capability");
        return null;
    }
}
