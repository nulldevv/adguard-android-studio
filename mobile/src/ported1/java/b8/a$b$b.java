package b8;

/** AbstractBinaryClassAnnotationAndConstantLoader.kt */
public class a$b$b implements b8.t$c {
    public final b8.w a;
    public final java.util.ArrayList b;
    public final b8.a$b c;

    public a$b$b(b8.a$b item, b8.w signature) {
        kotlin.jvm.internal.p.g((Object) signature, "signature");
        this.c = item;
        this.a = signature;
        java.util.ArrayList arrayList = new java.util.ArrayList();
        this.b = arrayList;
    }

    public void a() {
        java.util.ArrayList arrayList = this.b;
        boolean flag = ((java.util.Collection) arrayList).isEmpty();
        boolean flag2 = (flag ^ true);
        if (!flag2) {
            return;
        }
        b8.a$b item = this.c;
        java.util.HashMap hashMap = item.b;
        b8.w item2 = this.a;
        java.util.ArrayList arrayList2 = this.b;
        ((java.util.Map) hashMap).put((Object) item2, (Object) arrayList2);
    }

    public b8.t$a c(i8.b classId, J7.b0 source) {
        kotlin.jvm.internal.p.g((Object) classId, "classId");
        kotlin.jvm.internal.p.g((Object) source, "source");
        b8.a$b item = this.c;
        b8.a item2 = item.a;
        java.util.ArrayList arrayList = this.b;
        return ((b8.b) item2).y(classId, source, (java.util.List) arrayList);
    }

    public final b8.w d() {
        return this.a;
    }
}
