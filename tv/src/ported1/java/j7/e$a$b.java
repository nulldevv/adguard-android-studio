package j7;

/** BinaryClassAnnotationAndConstantLoaderImpl.kt */
public final class e$a$b implements j7.t$b {
    public final java.util.ArrayList a;
    public final j7.e b;
    public final q7.f c;
    public final j7.e$a d;

    public e$a$b(j7.e item, q7.f item2, j7.e$a item3) {
        this.b = item;
        this.c = item2;
        this.d = item3;
        java.util.ArrayList arrayList = new java.util.ArrayList();
        this.a = arrayList;
    }

    public static final java.util.ArrayList f(j7.e$a$b item) {
        return item.a;
    }

    public void a() {
        j7.e$a item = this.d;
        q7.f item2 = this.c;
        java.util.ArrayList arrayList = this.a;
        item.g(item2, arrayList);
    }

    public void b(Object object) {
        java.util.ArrayList arrayList = this.a;
        j7.e item = this.b;
        q7.f item2 = this.c;
        w7.g item3 = j7.e.I(item, item2, object);
        arrayList.add((Object) item3);
    }

    public void c(q7.b enumClassId, q7.f enumEntryName) {
        kotlin.jvm.internal.p.f((Object) enumClassId, "enumClassId");
        kotlin.jvm.internal.p.f((Object) enumEntryName, "enumEntryName");
        java.util.ArrayList arrayList = this.a;
        w7.j item = new w7.j(enumClassId, enumEntryName);
        arrayList.add((Object) item);
    }

    public j7.t$a d(q7.b classId) {
        kotlin.jvm.internal.p.f((Object) classId, "classId");
        java.util.ArrayList arrayList = new java.util.ArrayList();
        j7.e item = this.b;
        R6.b0 item2 = R6.b0.a;
        kotlin.jvm.internal.p.e((Object) item2, "NO_SOURCE");
        j7.t$a item3 = item.w(classId, item2, (java.util.List) arrayList);
        kotlin.jvm.internal.p.c((Object) item3);
        j7.e$a$b$a item4 = new j7.e$a$b$a(item3, this, arrayList);
        return item4;
    }

    public void e(w7.f value) {
        kotlin.jvm.internal.p.f((Object) value, "value");
        java.util.ArrayList arrayList = this.a;
        w7.q item = new w7.q(value);
        arrayList.add((Object) item);
    }
}
