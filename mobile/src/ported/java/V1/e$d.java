package V1;

/** BasePaywallFragment.kt */
public final class e$d extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final V1.e e;

    public e$d(V1.e item) {
        super(1);
        this.e = item;
    }

    public final void a(C5.b it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        V1.e item = this.e;
        Object object = it.a();
        I2.T$c item2 = (I2.T$c) object;
        V1.e.r(item, item2);
        V1.e item3 = this.e;
        V1.e.o(item3);
        V1.e item4 = this.e;
        Object object2 = it.a();
        I2.T$c item5 = (I2.T$c) object2;
        item4.B(item5);
    }

    public Object invoke(Object object) {
        C5.b item = (C5.b) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
