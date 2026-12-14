package b8;

/** JavaClassDataFinder.kt */
public final class k implements w8.h {
    public final b8.r a;
    public final b8.j b;

    public k(b8.r kotlinClassFinder, b8.j deserializedDescriptorResolver) {
        kotlin.jvm.internal.p.g((Object) kotlinClassFinder, "kotlinClassFinder");
        kotlin.jvm.internal.p.g((Object) deserializedDescriptorResolver, "deserializedDescriptorResolver");
        this.a = kotlinClassFinder;
        this.b = deserializedDescriptorResolver;
    }

    public w8.g a(i8.b classId) {
        kotlin.jvm.internal.p.g((Object) classId, "classId");
        b8.r item = this.a;
        b8.j item2 = this.b;
        w8.k item3 = item2.d();
        w8.l item4 = item3.g();
        h8.e item5 = K8.c.a(item4);
        b8.t item6 = b8.s.b(item, classId, item5);
        if (item6 != null) {
            i8.b item7 = item6.j();
            kotlin.jvm.internal.p.b((Object) item7, (Object) classId);
            b8.j item8 = this.b;
            return item8.j(item6);
        }
        return null;
    }
}
