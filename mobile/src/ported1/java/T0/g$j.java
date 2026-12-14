package T0;

/** ProtectionManager.kt */
public final class g$j extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final T0.g e;

    public g$j(T0.g item) {
        super(1);
        this.e = item;
    }

    public final Boolean a(o3.i it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        T0.g item = this.e;
        boolean flag = T0.g.h(item);
        if (flag) {
            return Boolean.valueOf(flag);
        }
        C3.a item2 = T0.g.v();
        item2.info("The protection restart is not needed");
        return Boolean.valueOf(flag);
    }

    public Object invoke(Object object) {
        o3.i item = (o3.i) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
