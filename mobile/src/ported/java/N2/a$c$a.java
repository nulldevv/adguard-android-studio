package N2;

/** ExportViewModel.kt */
public final class a$c$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final j0.c e;

    public a$c$a(j0.c item) {
        super(1);
        this.e = item;
    }

    public final O2.e a(O2.e state) {
        kotlin.jvm.internal.p.g((Object) state, "state");
        j0.c item = this.e;
        j0.c$a item2 = j0.c$a.b;
        boolean flag = kotlin.jvm.internal.p.b((Object) item, (Object) item2);
        if (!flag) {
            boolean flag2 = item instanceof j0.c$b;
            if (!flag2) {
                j0.c$c item3 = j0.c$c.b;
                boolean flag3 = kotlin.jvm.internal.p.b((Object) item, (Object) item3);
                if (!flag3) {
                    e7.l item4 = new e7.l();
                    throw item4;
                }
                O2.f$b item5 = O2.f$b.a;
                return O2.e.b(state, (O2.b) null, (O2.f) item5, 1, (Object) null);
            }
            O2.g item6 = O2.g.a;
            return O2.e.b(state, (O2.b) null, (O2.f) item6, 1, (Object) null);
        }
        O2.h item7 = O2.h.a;
        return O2.e.b(state, (O2.b) null, (O2.f) item7, 1, (Object) null);
    }

    public Object invoke(Object object) {
        O2.e item = (O2.e) object;
        O2.e item2 = this.a(item);
        return item2;
    }
}
