package b8;

/** BinaryClassAnnotationAndConstantLoaderImpl.kt */
public abstract class e$a implements b8.t$a {
    public final b8.e a;

    public e$a(b8.e item) {
        this.a = item;
    }

    public void b(i8.f item, i8.b enumClassId, i8.f enumEntryName) {
        kotlin.jvm.internal.p.g((Object) enumClassId, "enumClassId");
        kotlin.jvm.internal.p.g((Object) enumEntryName, "enumEntryName");
        o8.j item2 = new o8.j(enumClassId, enumEntryName);
        this.h(item, (o8.g) item2);
    }

    public b8.t$a c(i8.f item, i8.b classId) {
        kotlin.jvm.internal.p.g((Object) classId, "classId");
        java.util.ArrayList arrayList = new java.util.ArrayList();
        b8.e item2 = this.a;
        J7.b0 item3 = J7.b0.a;
        kotlin.jvm.internal.p.f((Object) item3, "NO_SOURCE");
        b8.t$a item4 = item2.w(classId, item3, (java.util.List) arrayList);
        kotlin.jvm.internal.p.d((Object) item4);
        b8.e$a$a item5 = new b8.e$a$a(item4, this, item, arrayList);
        return item5;
    }

    public void d(i8.f item, o8.f value) {
        kotlin.jvm.internal.p.g((Object) value, "value");
        o8.q item2 = new o8.q(value);
        this.h(item, (o8.g) item2);
    }

    public b8.t$b e(i8.f item) {
        b8.e item2 = this.a;
        b8.e$a$b item3 = new b8.e$a$b(item2, item, this);
        return item3;
    }

    public void f(i8.f item, Object object) {
        b8.e item2 = this.a;
        o8.g item3 = b8.e.I(item2, item, object);
        this.h(item, item3);
    }

    public abstract void g(i8.f item, java.util.ArrayList arrayList);

    public abstract void h(i8.f item, o8.g item2);
}
