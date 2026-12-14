package k0;

/** TimelineTerminal_N85.kt */
public final class c$I extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public final k0.c$b e;

    public c$I(k0.c$b item) {
        super(2);
        this.e = item;
    }

    public final void a(G1.t item, Boolean item2) {
        kotlin.jvm.internal.p.g((Object) item, "$this$null");
        k0.c$b item3 = this.e;
        k0.c$b$a item4 = k0.c$b$a.a;
        boolean flag = kotlin.jvm.internal.p.b((Object) item3, (Object) item4);
        if (!flag) {
            k0.c$b$b item5 = k0.c$b$b.a;
            boolean flag2 = kotlin.jvm.internal.p.b((Object) item3, (Object) item5);
            if (!flag2) {
                k0.c$b$c item6 = k0.c$b$c.a;
                boolean flag3 = kotlin.jvm.internal.p.b((Object) item3, (Object) item6);
                if (!flag3) {
                    return;
                }
                item.d(item2);
                return;
            }
            item.c(item2);
            return;
        }
        item.b(item2);
    }

    public Object invoke(Object object, Object object2) {
        G1.t item = (G1.t) object;
        Boolean item2 = (Boolean) object2;
        this.a(item, item2);
        e7.E item3 = e7.E.a;
        return item3;
    }
}
