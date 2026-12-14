package j7;

/** BinaryClassAnnotationAndConstantLoaderImpl.kt */
public final class e$a$b$a implements j7.t$a {
    public final j7.t$a a;
    public final j7.t$a b;
    public final j7.e$a$b c;
    public final java.util.ArrayList d;

    public e$a$b$a(j7.t$a item, j7.e$a$b item2, java.util.ArrayList arrayList) {
        this.b = item;
        this.c = item2;
        this.d = arrayList;
        this.a = item;
    }

    public void a() {
        j7.t$a item = this.b;
        item.a();
        j7.e$a$b item2 = this.c;
        java.util.ArrayList arrayList = j7.e$a$b.f(item2);
        java.util.ArrayList arrayList2 = this.d;
        Object object = n6.q.M0((java.util.List) arrayList2);
        S6.c item3 = (S6.c) object;
        w7.a item4 = new w7.a(item3);
        arrayList.add((Object) item4);
    }

    public j7.t$b b(q7.f item) {
        j7.t$a item2 = this.a;
        return item2.b(item);
    }

    public void c(q7.f item, Object object) {
        j7.t$a item2 = this.a;
        item2.c(item, object);
    }

    public j7.t$a d(q7.f item, q7.b classId) {
        kotlin.jvm.internal.p.f((Object) classId, "classId");
        j7.t$a item2 = this.a;
        return item2.d(item, classId);
    }

    public void e(q7.f item, q7.b enumClassId, q7.f enumEntryName) {
        kotlin.jvm.internal.p.f((Object) enumClassId, "enumClassId");
        kotlin.jvm.internal.p.f((Object) enumEntryName, "enumEntryName");
        j7.t$a item2 = this.a;
        item2.e(item, enumClassId, enumEntryName);
    }

    public void f(q7.f item, w7.f value) {
        kotlin.jvm.internal.p.f((Object) value, "value");
        j7.t$a item2 = this.a;
        item2.f(item, value);
    }
}
