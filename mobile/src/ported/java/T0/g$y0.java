package T0;

/** ProtectionManager.kt */
public final class g$y0 extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final T0.g e;

    public g$y0(T0.g item) {
        super(1);
        this.e = item;
    }

    public final void a(o3.i it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        C3.a item = T0.g.v();
        item.info("Pause timer expired, auto-resuming protection");
        T0.g item2 = this.e;
        T0.h$a.a((T0.h) item2, (C5.c) null, 1, (Object) null);
    }

    public Object invoke(Object object) {
        o3.i item = (o3.i) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
