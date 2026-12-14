package o2;

/** FilteringSettingsCatalog.kt */
public final class s$i extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final o2.s$i e;

    static {
        o2.s$i item = new o2.s$i();
        e = item;
    }

    public s$i() {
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
