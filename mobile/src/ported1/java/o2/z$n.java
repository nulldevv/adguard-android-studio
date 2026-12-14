package o2;

/** GeneralSettingsCatalog.kt */
public final class z$n extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public final o2.z e;

    public z$n(o2.z item) {
        super(2);
        this.e = item;
    }

    public final o2.N0 a(boolean flag, o2.z0 host) {
        kotlin.jvm.internal.p.g((Object) host, "host");
        o2.z item = this.e;
        o2.z$n$a item2 = new o2.z$n$a(item, flag, host);
        return o2.c0.d((t7.a) item2);
    }

    public Object invoke(Object object, Object object2) {
        Boolean item = (Boolean) object;
        boolean flag = item.booleanValue();
        o2.z0 item2 = (o2.z0) object2;
        o2.N0 item3 = this.a(flag, item2);
        return item3;
    }
}
