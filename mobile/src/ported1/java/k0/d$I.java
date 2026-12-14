package k0;

/** TimelineTerminal_N86.kt */
public final class d$I extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public final k0.d$b e;

    public d$I(k0.d$b item) {
        super(2);
        this.e = item;
    }

    public final void a(H1.s item, Boolean item2) {
        kotlin.jvm.internal.p.g((Object) item, "$this$null");
        k0.d$b item3 = this.e;
        k0.d$b$a item4 = k0.d$b$a.a;
        boolean flag = kotlin.jvm.internal.p.b((Object) item3, (Object) item4);
        if (!flag) {
            k0.d$b$b item5 = k0.d$b$b.a;
            boolean flag2 = kotlin.jvm.internal.p.b((Object) item3, (Object) item5);
            if (!flag2) {
                k0.d$b$c item6 = k0.d$b$c.a;
                boolean flag3 = kotlin.jvm.internal.p.b((Object) item3, (Object) item6);
                if (!flag3) {
                    return;
                }
                item.f(item2);
                return;
            }
            item.e(item2);
            return;
        }
        item.d(item2);
    }

    public Object invoke(Object object, Object object2) {
        H1.s item = (H1.s) object;
        Boolean item2 = (Boolean) object2;
        this.a(item, item2);
        e7.E item3 = e7.E.a;
        return item3;
    }
}
