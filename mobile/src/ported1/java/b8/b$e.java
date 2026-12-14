package b8;

/** AbstractBinaryClassAnnotationLoader.kt */
public final class b$e implements b8.t$c {
    public final b8.b a;
    public final java.util.ArrayList b;

    public b$e(b8.b item, java.util.ArrayList arrayList) {
        this.a = item;
        this.b = arrayList;
    }

    public void a() {

    }

    public b8.t$a c(i8.b classId, J7.b0 source) {
        kotlin.jvm.internal.p.g((Object) classId, "classId");
        kotlin.jvm.internal.p.g((Object) source, "source");
        b8.b item = this.a;
        java.util.ArrayList arrayList = this.b;
        return item.y(classId, source, (java.util.List) arrayList);
    }
}
