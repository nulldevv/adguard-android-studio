package T0;

/** ProtectionManager.kt */
public final class g$e0 extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final T0.g e;
    public final T0.i$b i;

    public g$e0(T0.g item, T0.i$b item2) {
        super(1);
        this.e = item;
        this.i = item2;
    }

    public final void a(o3.i it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        T0.g item = this.e;
        T0.g.a0(item);
        T0.g item2 = this.e;
        T0.i$d item3 = T0.i$d.Paused;
        T0.i item4 = new T0.i(item3);
        T0.i$b item5 = this.i;
        T0.i item6 = item4.h(item5);
        T0.i$c$c item7 = T0.i$c$c.a;
        T0.i item8 = item6.i((T0.i$c) item7);
        T0.g.X(item2, item8);
        T0.g item9 = this.e;
        n0.b item10 = T0.g.u(item9);
        item10.u8();
    }

    public Object invoke(Object object) {
        o3.i item = (o3.i) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
