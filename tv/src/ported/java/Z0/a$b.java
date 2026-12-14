package Z0;

/** ReduceAssistant.kt */
public final class a$b extends kotlin.jvm.internal.r implements B6.a {
    public final N0.i e;
    public final Z0.a i;

    public a$b(N0.i item, Z0.a item2) {
        super(0);
        this.e = item;
        this.i = item2;
    }

    public Object invoke() {
        this.invokeTyped();
        m6.E item = m6.E.a;
        return item;
    }

    public final void invokeTyped() {
        N0.i item = this.e;
        N0.i$d item2 = item.f();
        N0.i$d item3 = N0.i$d.Stopped;
        if (item2 != item3) {
            return;
        }
        Z0.a item4 = this.i;
        java.util.Map map = Z0.a.a(item4);
        Z0.b item5 = Z0.b.CurrentProtectionSession;
        Object object = map.get((Object) item5);
        a1.b item6 = (a1.b) object;
        if (item6 == null) {
            return;
        }
        item6.a();
    }
}
