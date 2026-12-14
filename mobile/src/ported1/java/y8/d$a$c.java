package y8;

/** DeserializedClassDescriptor.kt */
public final class d$a$c extends m8.j {
    public final java.util.List a;

    public d$a$c(java.util.List list) {
        super();
        this.a = list;
    }

    public void a(J7.b fakeOverride) {
        kotlin.jvm.internal.p.g((Object) fakeOverride, "fakeOverride");
        m8.l.K(fakeOverride, (kotlin.jvm.functions.Function1) null);
        java.util.List list = this.a;
        list.add((Object) fakeOverride);
    }

    public void e(J7.b fromSuper, J7.b fromCurrent) {
        kotlin.jvm.internal.p.g((Object) fromSuper, "fromSuper");
        kotlin.jvm.internal.p.g((Object) fromCurrent, "fromCurrent");
        boolean flag = fromCurrent instanceof M7.p;
        if (!flag) {
            return;
        }
        M7.p item = (M7.p) fromCurrent;
        J7.v item2 = J7.v.a;
        item.R0((J7.a$a) item2, (Object) fromSuper);
    }
}
