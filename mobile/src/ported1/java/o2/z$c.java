package o2;

/** GeneralSettingsCatalog.kt */
public final class z$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final o2.z e;

    public z$c(o2.z item) {
        super(1);
        this.e = item;
    }

    public final void a(boolean flag) {
        o2.z item = this.e;
        a1.a item2 = o2.z.g(item);
        item2.p6(flag);
        if (!flag) {
            return;
        }
        o2.z item3 = this.e;
        J3.t item4 = o2.z.e(item3);
        item4.a();
    }

    public Object invoke(Object object) {
        Boolean item = (Boolean) object;
        boolean flag = item.booleanValue();
        this.a(flag);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
