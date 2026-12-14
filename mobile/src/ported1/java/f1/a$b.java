package f1;

/** ReduceAssistant.kt */
public final class a$b extends kotlin.jvm.internal.r implements t7.a {
    public final T0.i e;
    public final f1.a i;

    public a$b(T0.i item, f1.a item2) {
        super(0);
        this.e = item;
        this.i = item2;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        T0.i item = this.e;
        T0.i$d item2 = item.f();
        T0.i$d item3 = T0.i$d.Stopped;
        if (item2 != item3) {
            return;
        }
        f1.a item4 = this.i;
        java.util.Map map = f1.a.a(item4);
        f1.b item5 = f1.b.CurrentProtectionSession;
        Object object = map.get((Object) item5);
        g1.b item6 = (g1.b) object;
        if (item6 == null) {
            return;
        }
        item6.a();
    }
}
