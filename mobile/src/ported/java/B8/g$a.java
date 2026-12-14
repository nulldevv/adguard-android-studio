package B8;

/** KotlinTypeRefiner.kt */
public final class g$a extends B8.g {
    public static final B8.g$a a;

    static {
        B8.g$a item = new B8.g$a();
        a = item;
    }

    public g$a() {
        super();
    }

    public E8.i a(E8.i item) {
        A8.G item2 = this.h(item);
        return item2;
    }

    public J7.e b(i8.b classId) {
        kotlin.jvm.internal.p.g((Object) classId, "classId");
        return null;
    }

    public t8.h c(J7.e classDescriptor, t7.a compute) {
        kotlin.jvm.internal.p.g((Object) classDescriptor, "classDescriptor");
        kotlin.jvm.internal.p.g((Object) compute, "compute");
        Object object = compute.invoke();
        return (t8.h) object;
    }

    public boolean d(J7.H moduleDescriptor) {
        kotlin.jvm.internal.p.g((Object) moduleDescriptor, "moduleDescriptor");
        return false;
    }

    public boolean e(A8.h0 typeConstructor) {
        kotlin.jvm.internal.p.g((Object) typeConstructor, "typeConstructor");
        return false;
    }

    public J7.h f(J7.m item) {
        J7.e item2 = this.i(item);
        return item2;
    }

    public java.util.Collection g(J7.e classDescriptor) {
        kotlin.jvm.internal.p.g((Object) classDescriptor, "classDescriptor");
        A8.h0 item = ((J7.h) classDescriptor).h();
        java.util.Collection collection = item.p();
        kotlin.jvm.internal.p.f((Object) collection, "getSupertypes(...)");
        return collection;
    }

    public A8.G h(E8.i type) {
        kotlin.jvm.internal.p.g((Object) type, "type");
        return (A8.G) type;
    }

    public J7.e i(J7.m descriptor) {
        kotlin.jvm.internal.p.g((Object) descriptor, "descriptor");
        return null;
    }
}
