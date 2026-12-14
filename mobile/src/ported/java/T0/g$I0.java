package T0;

/** ProtectionManager.kt */
public final class g$I0 extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final T0.g e;

    public g$I0(T0.g item) {
        super(1);
        this.e = item;
    }

    public final void a(o3.i it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        T0.g item = this.e;
        T0.a item2 = T0.g.o(item);
        if (item2 == null) {
            return;
        }
        T0.g item3 = this.e;
        T0.g.l(item3, item2);
    }

    public Object invoke(Object object) {
        o3.i item = (o3.i) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
