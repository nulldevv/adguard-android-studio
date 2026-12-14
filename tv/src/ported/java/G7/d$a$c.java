package G7;

/** DeserializedClassDescriptor.kt */
public final class d$a$c extends u7.j {
    public final java.util.List a;

    public d$a$c(java.util.List list) {
        super();
        this.a = list;
    }

    public void a(R6.b fakeOverride) {
        kotlin.jvm.internal.p.f((Object) fakeOverride, "fakeOverride");
        u7.l.K(fakeOverride, (kotlin.jvm.functions.Function1) null);
        java.util.List list = this.a;
        list.add((Object) fakeOverride);
    }

    public void e(R6.b fromSuper, R6.b fromCurrent) {
        kotlin.jvm.internal.p.f((Object) fromSuper, "fromSuper");
        kotlin.jvm.internal.p.f((Object) fromCurrent, "fromCurrent");
        boolean flag = fromCurrent instanceof U6.p;
        if (!flag) {
            return;
        }
        U6.p item = (U6.p) fromCurrent;
        R6.v item2 = R6.v.a;
        item.R0((R6.a$a) item2, (Object) fromSuper);
    }
}
