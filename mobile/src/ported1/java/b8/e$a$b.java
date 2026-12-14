package b8;

/** BinaryClassAnnotationAndConstantLoaderImpl.kt */
public final class e$a$b implements b8.t$b {
    public final java.util.ArrayList a;
    public final b8.e b;
    public final i8.f c;
    public final b8.e$a d;

    public e$a$b(b8.e item, i8.f item2, b8.e$a item3) {
        this.b = item;
        this.c = item2;
        this.d = item3;
        java.util.ArrayList arrayList = new java.util.ArrayList();
        this.a = arrayList;
    }

    public static final java.util.ArrayList f(b8.e$a$b item) {
        return item.a;
    }

    public void a() {
        b8.e$a item = this.d;
        i8.f item2 = this.c;
        java.util.ArrayList arrayList = this.a;
        item.g(item2, arrayList);
    }

    public void b(Object object) {
        java.util.ArrayList arrayList = this.a;
        b8.e item = this.b;
        i8.f item2 = this.c;
        o8.g item3 = b8.e.I(item, item2, object);
        arrayList.add((Object) item3);
    }

    public void c(o8.f value) {
        kotlin.jvm.internal.p.g((Object) value, "value");
        java.util.ArrayList arrayList = this.a;
        o8.q item = new o8.q(value);
        arrayList.add((Object) item);
    }

    public b8.t$a d(i8.b classId) {
        kotlin.jvm.internal.p.g((Object) classId, "classId");
        java.util.ArrayList arrayList = new java.util.ArrayList();
        b8.e item = this.b;
        J7.b0 item2 = J7.b0.a;
        kotlin.jvm.internal.p.f((Object) item2, "NO_SOURCE");
        b8.t$a item3 = item.w(classId, item2, (java.util.List) arrayList);
        kotlin.jvm.internal.p.d((Object) item3);
        b8.e$a$b$a item4 = new b8.e$a$b$a(item3, this, arrayList);
        return item4;
    }

    public void e(i8.b enumClassId, i8.f enumEntryName) {
        kotlin.jvm.internal.p.g((Object) enumClassId, "enumClassId");
        kotlin.jvm.internal.p.g((Object) enumEntryName, "enumEntryName");
        java.util.ArrayList arrayList = this.a;
        o8.j item = new o8.j(enumClassId, enumEntryName);
        arrayList.add((Object) item);
    }
}
