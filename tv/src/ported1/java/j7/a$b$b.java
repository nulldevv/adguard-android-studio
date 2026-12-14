package j7;

/** AbstractBinaryClassAnnotationAndConstantLoader.kt */
public class a$b$b implements j7.t$c {
    public final j7.w a;
    public final java.util.ArrayList b;
    public final j7.a$b c;

    public a$b$b(j7.a$b item, j7.w signature) {
        kotlin.jvm.internal.p.f((Object) signature, "signature");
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
        j7.a$b item = this.c;
        java.util.HashMap hashMap = item.b;
        j7.w item2 = this.a;
        java.util.ArrayList arrayList2 = this.b;
        ((java.util.Map) hashMap).put((Object) item2, (Object) arrayList2);
    }

    public j7.t$a c(q7.b classId, R6.b0 source) {
        kotlin.jvm.internal.p.f((Object) classId, "classId");
        kotlin.jvm.internal.p.f((Object) source, "source");
        j7.a$b item = this.c;
        j7.a item2 = item.a;
        java.util.ArrayList arrayList = this.b;
        return ((j7.b) item2).y(classId, source, (java.util.List) arrayList);
    }

    public final j7.w d() {
        return this.a;
    }
}
