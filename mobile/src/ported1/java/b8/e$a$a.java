package b8;

/** BinaryClassAnnotationAndConstantLoaderImpl.kt */
public final class e$a$a implements b8.t$a {
    public final b8.t$a a;
    public final b8.t$a b;
    public final b8.e$a c;
    public final i8.f d;
    public final java.util.ArrayList e;

    public e$a$a(b8.t$a item, b8.e$a item2, i8.f item3, java.util.ArrayList arrayList) {
        this.b = item;
        this.c = item2;
        this.d = item3;
        this.e = arrayList;
        this.a = item;
    }

    public void a() {
        b8.t$a item = this.b;
        item.a();
        b8.e$a item2 = this.c;
        i8.f item3 = this.d;
        java.util.ArrayList arrayList = this.e;
        Object object = f7.q.M0((java.util.List) arrayList);
        K7.c item4 = (K7.c) object;
        o8.a item5 = new o8.a(item4);
        item2.h(item3, (o8.g) item5);
    }

    public void b(i8.f item, i8.b enumClassId, i8.f enumEntryName) {
        kotlin.jvm.internal.p.g((Object) enumClassId, "enumClassId");
        kotlin.jvm.internal.p.g((Object) enumEntryName, "enumEntryName");
        b8.t$a item2 = this.a;
        item2.b(item, enumClassId, enumEntryName);
    }

    public b8.t$a c(i8.f item, i8.b classId) {
        kotlin.jvm.internal.p.g((Object) classId, "classId");
        b8.t$a item2 = this.a;
        return item2.c(item, classId);
    }

    public void d(i8.f item, o8.f value) {
        kotlin.jvm.internal.p.g((Object) value, "value");
        b8.t$a item2 = this.a;
        item2.d(item, value);
    }

    public b8.t$b e(i8.f item) {
        b8.t$a item2 = this.a;
        return item2.e(item);
    }

    public void f(i8.f item, Object object) {
        b8.t$a item2 = this.a;
        item2.f(item, object);
    }
}
