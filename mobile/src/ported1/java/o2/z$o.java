package o2;

/** GeneralSettingsCatalog.kt */
public final class z$o extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final o2.z$o e;

    static {
        o2.z$o item = new o2.z$o();
        e = item;
    }

    public z$o() {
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
