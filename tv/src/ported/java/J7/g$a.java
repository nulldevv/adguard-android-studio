package J7;

/** KotlinTypeRefiner.kt */
public final class g$a extends J7.g {
    public static final J7.g$a a;

    static {
        J7.g$a item = new J7.g$a();
        a = item;
    }

    public g$a() {
        super();
    }

    public M7.i a(M7.i item) {
        I7.G item2 = this.h(item);
        return item2;
    }

    public R6.e b(q7.b classId) {
        kotlin.jvm.internal.p.f((Object) classId, "classId");
        return null;
    }

    public B7.h c(R6.e classDescriptor, B6.a compute) {
        kotlin.jvm.internal.p.f((Object) classDescriptor, "classDescriptor");
        kotlin.jvm.internal.p.f((Object) compute, "compute");
        Object object = compute.invoke();
        return (B7.h) object;
    }

    public boolean d(R6.H moduleDescriptor) {
        kotlin.jvm.internal.p.f((Object) moduleDescriptor, "moduleDescriptor");
        return false;
    }

    public boolean e(I7.h0 typeConstructor) {
        kotlin.jvm.internal.p.f((Object) typeConstructor, "typeConstructor");
        return false;
    }

    public R6.h f(R6.m item) {
        R6.e item2 = this.i(item);
        return item2;
    }

    public java.util.Collection g(R6.e classDescriptor) {
        kotlin.jvm.internal.p.f((Object) classDescriptor, "classDescriptor");
        I7.h0 item = ((R6.h) classDescriptor).h();
        java.util.Collection collection = item.o();
        kotlin.jvm.internal.p.e((Object) collection, "getSupertypes(...)");
        return collection;
    }

    public I7.G h(M7.i type) {
        kotlin.jvm.internal.p.f((Object) type, "type");
        return (I7.G) type;
    }

    public R6.e i(R6.m descriptor) {
        kotlin.jvm.internal.p.f((Object) descriptor, "descriptor");
        return null;
    }
}
