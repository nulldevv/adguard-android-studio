package o2;

/** GeneralSettingsCatalog.kt */
public final class z$g extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final o2.z$g e;

    static {
        o2.z$g item = new o2.z$g();
        e = item;
    }

    public z$g() {
        super(1);
    }

    public final X4.a a(boolean flag) {
        return X4.b.j(flag);
    }

    public Object invoke(Object object) {
        Boolean item = (Boolean) object;
        boolean flag = item.booleanValue();
        X4.a item2 = this.a(flag);
        return item2;
    }
}
