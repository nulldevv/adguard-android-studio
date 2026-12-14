package j7;

/** BinaryClassAnnotationAndConstantLoaderImpl.kt */
public abstract class e$a implements j7.t$a {
    public final j7.e a;

    public e$a(j7.e item) {
        this.a = item;
    }

    public j7.t$b b(q7.f item) {
        j7.e item2 = this.a;
        j7.e$a$b item3 = new j7.e$a$b(item2, item, this);
        return item3;
    }

    public void c(q7.f item, Object object) {
        j7.e item2 = this.a;
        w7.g item3 = j7.e.I(item2, item, object);
        this.h(item, item3);
    }

    public j7.t$a d(q7.f item, q7.b classId) {
        kotlin.jvm.internal.p.f((Object) classId, "classId");
        java.util.ArrayList arrayList = new java.util.ArrayList();
        j7.e item2 = this.a;
        R6.b0 item3 = R6.b0.a;
        kotlin.jvm.internal.p.e((Object) item3, "NO_SOURCE");
        j7.t$a item4 = item2.w(classId, item3, (java.util.List) arrayList);
        kotlin.jvm.internal.p.c((Object) item4);
        j7.e$a$a item5 = new j7.e$a$a(item4, this, item, arrayList);
        return item5;
    }

    public void e(q7.f item, q7.b enumClassId, q7.f enumEntryName) {
        kotlin.jvm.internal.p.f((Object) enumClassId, "enumClassId");
        kotlin.jvm.internal.p.f((Object) enumEntryName, "enumEntryName");
        w7.j item2 = new w7.j(enumClassId, enumEntryName);
        this.h(item, (w7.g) item2);
    }

    public void f(q7.f item, w7.f value) {
        kotlin.jvm.internal.p.f((Object) value, "value");
        w7.q item2 = new w7.q(value);
        this.h(item, (w7.g) item2);
    }

    public abstract void g(q7.f item, java.util.ArrayList arrayList);

    public abstract void h(q7.f item, w7.g item2);
}
