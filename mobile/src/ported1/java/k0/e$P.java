package k0;

/** TimelineTerminal_N87.kt */
public final class e$P extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public final k0.e$b e;

    public e$P(k0.e$b item) {
        super(2);
        this.e = item;
    }

    public final void a(L1.C item, Boolean item2) {
        kotlin.jvm.internal.p.g((Object) item, "$this$null");
        k0.e$b item3 = this.e;
        k0.e$b$a item4 = k0.e$b$a.a;
        boolean flag = kotlin.jvm.internal.p.b((Object) item3, (Object) item4);
        if (!flag) {
            k0.e$b$b item5 = k0.e$b$b.a;
            boolean flag2 = kotlin.jvm.internal.p.b((Object) item3, (Object) item5);
            if (!flag2) {
                k0.e$b$c item6 = k0.e$b$c.a;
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
        L1.C item = (L1.C) object;
        Boolean item2 = (Boolean) object2;
        this.a(item, item2);
        e7.E item3 = e7.E.a;
        return item3;
    }
}
