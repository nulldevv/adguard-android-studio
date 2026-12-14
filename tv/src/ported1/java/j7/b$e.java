package j7;

/** AbstractBinaryClassAnnotationLoader.kt */
public final class b$e implements j7.t$c {
    public final j7.b a;
    public final java.util.ArrayList b;

    public b$e(j7.b item, java.util.ArrayList arrayList) {
        this.a = item;
        this.b = arrayList;
    }

    public void a() {

    }

    public j7.t$a c(q7.b classId, R6.b0 source) {
        kotlin.jvm.internal.p.f((Object) classId, "classId");
        kotlin.jvm.internal.p.f((Object) source, "source");
        j7.b item = this.a;
        java.util.ArrayList arrayList = this.b;
        return item.y(classId, source, (java.util.List) arrayList);
    }
}
