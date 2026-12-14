package o2;

/** GeneralSettingsCatalog.kt */
public final class z$f extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final o2.z e;

    public z$f(o2.z item) {
        super(1);
        this.e = item;
    }

    public final void a(boolean flag) {
        o2.z item = this.e;
        a1.a item2 = o2.z.g(item);
        item2.h7(flag);
    }

    public Object invoke(Object object) {
        Boolean item = (Boolean) object;
        boolean flag = item.booleanValue();
        this.a(flag);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
