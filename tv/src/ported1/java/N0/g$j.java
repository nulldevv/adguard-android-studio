package N0;

/** ProtectionManager.kt */
public final class g$j extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final N0.g e;

    public g$j(N0.g item) {
        super(1);
        this.e = item;
    }

    public final Boolean a(r2.i it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        N0.g item = this.e;
        boolean flag = N0.g.h(item);
        if (flag) {
            return Boolean.valueOf(flag);
        }
        F2.a item2 = N0.g.v();
        item2.info("The protection restart is not needed");
        return Boolean.valueOf(flag);
    }

    public Object invoke(Object object) {
        r2.i item = (r2.i) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
