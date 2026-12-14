package j7;

/** JavaClassDataFinder.kt */
public final class k implements E7.h {
    public final j7.r a;
    public final j7.j b;

    public k(j7.r kotlinClassFinder, j7.j deserializedDescriptorResolver) {
        kotlin.jvm.internal.p.f((Object) kotlinClassFinder, "kotlinClassFinder");
        kotlin.jvm.internal.p.f((Object) deserializedDescriptorResolver, "deserializedDescriptorResolver");
        this.a = kotlinClassFinder;
        this.b = deserializedDescriptorResolver;
    }

    public E7.g a(q7.b classId) {
        kotlin.jvm.internal.p.f((Object) classId, "classId");
        j7.r item = this.a;
        j7.j item2 = this.b;
        E7.k item3 = item2.d();
        E7.l item4 = item3.g();
        p7.e item5 = S7.c.a(item4);
        j7.t item6 = j7.s.b(item, classId, item5);
        if (item6 != null) {
            q7.b item7 = item6.j();
            kotlin.jvm.internal.p.a((Object) item7, (Object) classId);
            j7.j item8 = this.b;
            return item8.j(item6);
        }
        return null;
    }
}
